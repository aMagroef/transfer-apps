package com.transfer.app.domain.model

data class FormConfig(
    val title: String,
    val account: List<FormField>,
    val address: List<FormField>,
    val additional: List<FormField>
)

data class FormField(
    val key: String,
    val name: String,
    val type: FormFieldType,
    val requiredField: Boolean,
    val example: String?,
    val items: List<FormItem>?,
    val minLength: Int?,
    val maxLength: Int?,
    val regexValidation: String?
)

enum class FormFieldType {
    TEXT, SELECT, UNKNOWN
}

data class FormItem(
    val key: String,
    val name: String
)
