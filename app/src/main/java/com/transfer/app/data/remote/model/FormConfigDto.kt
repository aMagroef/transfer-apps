package com.transfer.app.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class FormConfigResponseDto(
    val data: FormConfigDto
)

@Serializable
data class FormConfigDto(
    val title: String,
    val account: List<FormFieldDto>,
    val address: List<FormFieldDto>,
    val additional: List<FormFieldDto>
)

@Serializable
data class FormFieldDto(
    val key: String,
    val name: String,
    val type: String,
    val requiredField: Boolean,
    val example: String? = null,
    val items: List<FormItemDto>? = null,
    val minLength: Int? = null,
    val maxLength: Int? = null,
    val regexValidation: String? = null
)

@Serializable
data class FormItemDto(
    val key: String,
    val name: String
)
