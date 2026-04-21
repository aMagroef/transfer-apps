package com.transfer.app.ui.transfer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.transfer.app.domain.model.FormField
import com.transfer.app.domain.model.FormFieldType
import com.transfer.app.ui.components.FormSection
import com.transfer.app.ui.model.FormFieldState
import com.transfer.app.ui.model.TransferFormUiState
import com.transfer.app.ui.theme.TransferAppTheme

@Composable
fun TransferFormScreen(
    viewModel: TransferFormViewModel,
    onNavigateToConfirmation: (Map<String, String>) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TransferFormContent(
        uiState = uiState,
        onRefresh = { viewModel.loadFormConfig(isRefreshing = true) },
        onFieldValueChange = viewModel::onFieldValueChange,
        onConfirm = { onNavigateToConfirmation(viewModel.getFormData()) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferFormContent(
    uiState: TransferFormUiState,
    defaultExpanded: Boolean = false,
    onRefresh: () -> Unit,
    onFieldValueChange: (String, String) -> Unit,
    onConfirm: () -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (!uiState.isLoading || uiState.isRefreshing) {
                TopAppBar(
                    title = {
                        Text(
                            text = uiState.title.ifEmpty { "Transfer Luar Negri" },
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    },
                    windowInsets = WindowInsets.statusBars
                )
            }
        },
        bottomBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .navigationBarsPadding(),
                tonalElevation = 8.dp,
                shadowElevation = 8.dp
            ) {
                Button(
                    onClick = onConfirm,
                    enabled = uiState.isFormValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Lanjut ke Konfirmasi", modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = uiState.isRefreshing,
            onRefresh = onRefresh,
            modifier = Modifier.padding(paddingValues)
        ) {
            if (!uiState.isLoading || uiState.isRefreshing) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    if (uiState.accountFields.isNotEmpty()) {
                        item {
                            FormSection(
                                title = "Account",
                                defaultExpanded = defaultExpanded,
                                fields = uiState.accountFields,
                                onFieldValueChange = onFieldValueChange
                            )
                        }
                    }
                    if (uiState.addressFields.isNotEmpty()) {
                        item {
                            FormSection(
                                title = "Address",
                                defaultExpanded = defaultExpanded,
                                fields = uiState.addressFields,
                                onFieldValueChange = onFieldValueChange
                            )
                        }
                    }
                    if (uiState.additionalFields.isNotEmpty()) {
                        item {
                            FormSection(
                                title = "Additional",
                                defaultExpanded = defaultExpanded,
                                fields = uiState.additionalFields,
                                onFieldValueChange = onFieldValueChange
                            )
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TransferFormScreenPreview() {
    TransferAppTheme {
        TransferFormContent(
            uiState = TransferFormUiState(
                title = "Transfer Luar Negri",
                accountFields = listOf(
                    FormFieldState(
                        field = FormField(
                            key = "recipientType",
                            name = "Tipe Penerima",
                            type = FormFieldType.SELECT,
                            requiredField = true,
                            example = "",
                            items = null,
                            minLength = null,
                            maxLength = null,
                            regexValidation = null
                        ),
                        value = "Private/Personal"
                    )
                ),
                isLoading = false,
                isFormValid = true
            ),
            defaultExpanded = true,
            onRefresh = {},
            onFieldValueChange = { _, _ -> },
            onConfirm = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TransferFormScreenLoadingPreview() {
    TransferAppTheme {
        TransferFormContent(
            uiState = TransferFormUiState(
                title = "Transfer Luar Negri",
                accountFields = listOf(
                    FormFieldState(
                        field = FormField(
                            key = "recipientType",
                            name = "Tipe Penerima",
                            type = FormFieldType.SELECT,
                            requiredField = true,
                            example = "",
                            items = null,
                            minLength = null,
                            maxLength = null,
                            regexValidation = null
                        ),
                        value = "Private/Personal"
                    )
                ),
                isLoading = true,
                isRefreshing = false,
                isFormValid = false
            ),
            onRefresh = {},
            onFieldValueChange = { _, _ -> },
            onConfirm = {}
        )
    }
}
