package com.transfer.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.transfer.app.ui.theme.TransferAppTheme

@Composable
fun ConfirmationCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun SummarySection(
    title: String,
    items: List<Pair<String, String>>
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        items.forEach { (label, value) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConfirmationCardPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            ConfirmationCard {
                Text("Sample Content inside Card")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SummarySectionPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            ConfirmationCard {
                SummarySection(
                    title = "Detail Penerima",
                    items = listOf(
                        "Nama Akun" to "John Doe",
                        "Nomor Rekening" to "1234567890",
                        "Bank" to "Busan Bank"
                    )
                )
            }
        }
    }
}
