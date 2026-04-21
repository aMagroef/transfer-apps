package com.transfer.app.ui.transfer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.transfer.app.ui.components.FormSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferFormScreen(
    viewModel: TransferFormViewModel,
    onNavigateToConfirmation: (Map<String, String>) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val fixedButtonColor = Color(0xFF4F6BED)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = uiState.title.ifEmpty { "Transfer Luar Negri" },
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    ) 
                },
                windowInsets = WindowInsets.statusBars
            )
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
                    onClick = { onNavigateToConfirmation(viewModel.getFormData()) },
                    enabled = uiState.isFormValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = fixedButtonColor,
                        contentColor = Color.White,
                        disabledContainerColor = fixedButtonColor.copy(alpha = 0.5f),
                        disabledContentColor = Color.White.copy(alpha = 0.5f)
                    ),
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
            onRefresh = { viewModel.loadFormConfig(isRefreshing = true) },
            modifier = Modifier.padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                item {
                    FormSection(
                        title = "Account",
                        fields = uiState.accountFields,
                        onFieldValueChange = viewModel::onFieldValueChange
                    )
                }
                item {
                    FormSection(
                        title = "Address",
                        fields = uiState.addressFields,
                        onFieldValueChange = viewModel::onFieldValueChange
                    )
                }
                item {
                    FormSection(
                        title = "Additional",
                        fields = uiState.additionalFields,
                        onFieldValueChange = viewModel::onFieldValueChange
                    )
                }
            }

            if (uiState.isLoading && !uiState.isRefreshing) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}
