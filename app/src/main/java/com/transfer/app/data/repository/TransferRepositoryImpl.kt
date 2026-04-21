package com.transfer.app.data.repository

import android.content.Context
import com.transfer.app.R
import com.transfer.app.data.mapper.toDomain
import com.transfer.app.data.remote.api.TransferApi
import com.transfer.app.data.remote.model.FormConfigResponseDto
import com.transfer.app.domain.model.FormConfig
import com.transfer.app.domain.repository.TransferRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject

class TransferRepositoryImpl @Inject constructor(
    private val api: TransferApi,
    @ApplicationContext private val context: Context,
    private val json: Json
) : TransferRepository {

    override suspend fun getFormConfig(): Result<FormConfig> {
        return try {
            val response = api.getFormConfig()
            Result.success(response.data.toDomain())
        } catch (e: Exception) {
            // Fallback to local raw resource
            getLocalFormConfig()
        }
    }

    private fun getLocalFormConfig(): Result<FormConfig> {
        return try {
            val inputStream = context.resources.openRawResource(R.raw.form_config)
            val jsonString = inputStream.bufferedReader().use { it.readText() }
            val response = json.decodeFromString<FormConfigResponseDto>(jsonString)
            Result.success(response.data.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
