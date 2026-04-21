package com.transfer.app.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.transfer.app.domain.model.FormField
import com.transfer.app.domain.model.FormFieldType
import com.transfer.app.ui.theme.TransferAppTheme

@Composable
fun DynamicTextField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val keyboardType = when {
        field.key.lowercase().contains("email") -> KeyboardType.Email
        field.key.lowercase().contains("number") -> KeyboardType.Number
        else -> KeyboardType.Text
    }

    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(field.name) },
            placeholder = {
                field.example?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                }
            },
            isError = error != null,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
        )
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DynamicSelectField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedItem = field.items?.find { it.key == value || it.name == value }

    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedItem?.name ?: value,
                onValueChange = {},
                readOnly = true,
                label = { Text(field.name) },
                placeholder = {
                    field.example?.let {
                        Text(
                            text = it,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                    }
                },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier.menuAnchor().fillMaxWidth(),
                isError = error != null
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                field.items?.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item.name) },
                        onClick = {
                            onValueChange(item.key)
                            expanded = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DynamicTextFieldPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            DynamicTextField(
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
                value = "",
                error = null,
                onValueChange = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DynamicTextFieldErrorPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            DynamicTextField(
                field = FormField(
                    key = "email",
                    name = "Email",
                    type = FormFieldType.TEXT,
                    requiredField = true,
                    example = "example@mail.com",
                    items = null,
                    minLength = null,
                    maxLength = 255,
                    regexValidation = null
                ),
                value = "invalid-email",
                error = "Invalid Email format",
                onValueChange = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DynamicSelectFieldPreview() {
    TransferAppTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            DynamicSelectField(
                field = FormField(
                    key = "bankCode",
                    name = "Nama Bank",
                    type = FormFieldType.SELECT,
                    requiredField = true,
                    example = "Please choose bank",
                    items = listOf(
                        com.transfer.app.domain.model.FormItem("1", "Bank A"),
                        com.transfer.app.domain.model.FormItem("2", "Bank B")
                    ),
                    minLength = null,
                    maxLength = null,
                    regexValidation = null
                ),
                value = "",
                error = null,
                onValueChange = {}
            )
        }
    }
}
