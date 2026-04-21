package com.transfer.app.ui.transfer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.transfer.app.ui.navigation.TransferConfirmationRoute
import com.transfer.app.ui.components.ConfirmationCard
import com.transfer.app.ui.components.SummarySection
import com.transfer.app.ui.theme.TransferAppTheme

@Composable
fun TransferConfirmationScreen(
    data: TransferConfirmationRoute,
    onBack: () -> Unit
) {
    TransferConfirmationContent(
        data = data,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferConfirmationContent(
    data: TransferConfirmationRoute,
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Konfirmasi Transaksi", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                windowInsets = WindowInsets.statusBars
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Mohon periksa kembali detail transaksi Anda sebelum melanjutkan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                ConfirmationCard {
                    SummarySection(
                        title = "Detail Penerima",
                        items = listOf(
                            "Nama Akun" to data.accountName,
                            "Nomor Rekening" to data.accountNumber,
                            "Bank" to data.bankName,
                            "Tipe Penerima" to data.recipientType
                        )
                    )
                }
            }

            item {
                ConfirmationCard {
                    SummarySection(
                        title = "Informasi Kontak",
                        items = listOf(
                            "Alamat" to data.address,
                            "Negara" to data.country,
                            "Email" to data.email
                        )
                    )
                }
            }

            item {
                ConfirmationCard {
                    SummarySection(
                        title = "Lainnya",
                        items = listOf(
                            "Catatan" to data.notes.ifEmpty { "-" }
                        )
                    )
                }
            }
            
            item {
                Spacer(modifier = Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TransferConfirmationScreenPreview() {
    TransferAppTheme {
        TransferConfirmationContent(
            data = TransferConfirmationRoute(
                recipientType = "Private/Personal",
                accountName = "John Doe",
                bankName = "Busan Bank",
                accountNumber = "001122334455",
                address = "Jalan Thamrin",
                country = "Indonesia",
                email = "johndoe@gmail.com",
                notes = "Bayar Hutang"
            ),
            onBack = {}
        )
    }
}
