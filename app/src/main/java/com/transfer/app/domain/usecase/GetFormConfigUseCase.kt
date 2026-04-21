package com.transfer.app.domain.usecase

import com.transfer.app.domain.model.FormConfig
import com.transfer.app.domain.repository.TransferRepository
import javax.inject.Inject

class GetFormConfigUseCase @Inject constructor(
    private val repository: TransferRepository
) {
    suspend operator fun invoke(): Result<FormConfig> {
        return repository.getFormConfig()
    }
}
