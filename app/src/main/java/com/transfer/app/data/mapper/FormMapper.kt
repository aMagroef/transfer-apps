package com.transfer.app.data.mapper

import com.transfer.app.data.remote.model.FormConfigDto
import com.transfer.app.data.remote.model.FormFieldDto
import com.transfer.app.data.remote.model.FormItemDto
import com.transfer.app.domain.model.FormConfig
import com.transfer.app.domain.model.FormField
import com.transfer.app.domain.model.FormFieldType
import com.transfer.app.domain.model.FormItem

fun FormConfigDto.toDomain(): FormConfig {
    return FormConfig(
        title = title,
        account = account.map { it.toDomain() },
        address = address.map { it.toDomain() },
        additional = additional.map { it.toDomain() }
    )
}

fun FormFieldDto.toDomain(): FormField {
    return FormField(
        key = key,
        name = name,
        type = when (type.lowercase()) {
            "text" -> FormFieldType.TEXT
            "select" -> FormFieldType.SELECT
            else -> FormFieldType.UNKNOWN
        },
        requiredField = requiredField,
        example = example,
        items = items?.map { it.toDomain() },
        minLength = minLength,
        maxLength = maxLength,
        regexValidation = regexValidation
    )
}

fun FormItemDto.toDomain(): FormItem {
    return FormItem(
        key = key,
        name = name
    )
}
