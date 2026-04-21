package com.transfer.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.transfer.app.domain.model.FormField
import com.transfer.app.domain.model.FormFieldType
import com.transfer.app.ui.model.FormFieldState
import com.transfer.app.ui.theme.TransferAppTheme

@Composable
fun FormSection(
    title: String,
    defaultExpanded: Boolean = false,
    fields: List<FormFieldState>,
    onFieldValueChange: (String, String) -> Unit
) {
    var expanded by remember { mutableStateOf(defaultExpanded) }

    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            )
            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = if (expanded) "Collapse" else "Expand"
            )
        }

        if (expanded) {
            fields.forEach { fieldState ->
                when (fieldState.field.type) {
                    FormFieldType.TEXT -> {
                        DynamicTextField(
                            field = fieldState.field,
                            value = fieldState.value,
                            error = fieldState.error,
                            onValueChange = { onFieldValueChange(fieldState.field.key, it) }
                        )
                    }
                    FormFieldType.SELECT -> {
                        DynamicSelectField(
                            field = fieldState.field,
                            value = fieldState.value,
                            error = fieldState.error,
                            onValueChange = { onFieldValueChange(fieldState.field.key, it) }
                        )
                    }
                    else -> { /* Unknown type */ }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormSectionPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            FormSection(
                title = "Account",
                fields = listOf(
                    FormFieldState(
                        field = FormField(
                            key = "recipientType",
                            name = "Tipe Penerima",
                            type = FormFieldType.SELECT,
                            requiredField = true,
                            example = "",
                            items = listOf(com.transfer.app.domain.model.FormItem("private", "Private/Personal")),
                            minLength = null,
                            maxLength = null,
                            regexValidation = null
                        ),
                        value = "Private/Personal"
                    ),
                    FormFieldState(
                        field = FormField(
                            key = "accountName",
                            name = "Nama Lengkap Pemilik Akun",
                            type = FormFieldType.TEXT,
                            requiredField = true,
                            example = "John Doe",
                            items = null,
                            minLength = 5,
                            maxLength = 140,
                            regexValidation = null
                        ),
                        value = ""
                    )
                ),
                onFieldValueChange = { _, _ -> }
            )
        }
    }
}
