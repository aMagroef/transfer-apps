package com.transfer.app.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object TransferFormRoute

@Serializable
data class TransferConfirmationRoute(
    val recipientType: String,
    val accountName: String,
    val bankName: String,
    val accountNumber: String,
    val address: String,
    val country: String,
    val email: String,
    val notes: String
)
