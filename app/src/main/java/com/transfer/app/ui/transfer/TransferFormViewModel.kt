package com.transfer.app.ui.transfer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.transfer.app.domain.model.FormField
import com.transfer.app.domain.usecase.GetFormConfigUseCase
import com.transfer.app.ui.model.FormFieldState
import com.transfer.app.ui.model.TransferFormUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransferFormViewModel @Inject constructor(
    private val getFormConfigUseCase: GetFormConfigUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TransferFormUiState())
    val uiState: StateFlow<TransferFormUiState> = _uiState.asStateFlow()

    init {
        loadFormConfig()
    }

    fun loadFormConfig(isRefreshing: Boolean = false) {
        viewModelScope.launch {
            if (isRefreshing) {
                _uiState.update { it.copy(isRefreshing = true) }
            } else {
                _uiState.update { it.copy(isLoading = true) }
            }

            getFormConfigUseCase().fold(
                onSuccess = { config ->
                    _uiState.update { state ->
                        state.copy(
                            title = config.title,
                            accountFields = config.account.map { FormFieldState(it) },
                            addressFields = config.address.map { FormFieldState(it) },
                            additionalFields = config.additional.map { FormFieldState(it) },
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = null
                        )
                    }
                    validateForm()
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = error.message ?: "Failed to load form configuration"
                        )
                    }
                }
            )
        }
    }

    fun onFieldValueChange(key: String, newValue: String) {
        _uiState.update { state ->
            val updatedAccount = state.accountFields.map {
                if (it.field.key == key) it.copy(value = newValue, error = validateField(it.field, newValue)) else it
            }
            val updatedAddress = state.addressFields.map {
                if (it.field.key == key) it.copy(value = newValue, error = validateField(it.field, newValue)) else it
            }
            val updatedAdditional = state.additionalFields.map {
                if (it.field.key == key) it.copy(value = newValue, error = validateField(it.field, newValue)) else it
            }

            state.copy(
                accountFields = updatedAccount,
                addressFields = updatedAddress,
                additionalFields = updatedAdditional
            )
        }
        validateForm()
    }

    private fun validateField(field: FormField, value: String): String? {
        if (field.requiredField && value.isBlank()) {
            return "${field.name} is required"
        }
        if (value.isNotBlank()) {
            field.regexValidation?.let {
                if (!Regex(it).matches(value)) return "Invalid ${field.name} format"
            }
            field.minLength?.let {
                if (value.length < it) return "${field.name} must be at least $it characters"
            }
            field.maxLength?.let {
                if (value.length > it) return "${field.name} must be at most $it characters"
            }
        }
        return null
    }

    private fun validateForm() {
        val state = _uiState.value
        val allFields = state.accountFields + state.addressFields + state.additionalFields
        val isValid = allFields.all { it.error == null && (!it.field.requiredField || it.value.isNotBlank()) }
        _uiState.update { it.copy(isFormValid = isValid) }
    }

    fun getFormData(): Map<String, String> {
        val state = _uiState.value
        val allFields = state.accountFields + state.addressFields + state.additionalFields
        return allFields.associate { it.field.key to it.value }
    }

    fun getDisplayValue(key: String, value: String): String {
        val state = _uiState.value
        val field = (state.accountFields + state.addressFields + state.additionalFields)
            .find { it.field.key == key }?.field
        return field?.items?.find { it.key == value }?.name ?: value
    }
}
