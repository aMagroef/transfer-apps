package com.transfer.app.ui.model

import com.transfer.app.domain.model.FormField

data class FormFieldState(
    val field: FormField,
    val value: String = "",
    val error: String? = null
)

data class TransferFormUiState(
    val title: String = "",
    val accountFields: List<FormFieldState> = emptyList(),
    val addressFields: List<FormFieldState> = emptyList(),
    val additionalFields: List<FormFieldState> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isFormValid: Boolean = false,
    val errorMessage: String? = null
)
