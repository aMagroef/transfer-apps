package com.transfer.app.data.remote.api

import com.transfer.app.data.remote.model.FormConfigResponseDto
import retrofit2.http.GET

interface TransferApi {
    @GET("form-config")
    suspend fun getFormConfig(): FormConfigResponseDto
}
