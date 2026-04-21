package com.transfer.app.domain.repository

import com.transfer.app.domain.model.FormConfig

interface TransferRepository {
    suspend fun getFormConfig(): Result<FormConfig>
}
