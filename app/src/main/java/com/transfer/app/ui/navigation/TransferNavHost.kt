package com.transfer.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.transfer.app.ui.transfer.TransferConfirmationScreen
import com.transfer.app.ui.transfer.TransferFormScreen
import com.transfer.app.ui.transfer.TransferFormViewModel

@Composable
fun TransferNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = TransferFormRoute
    ) {
        composable<TransferFormRoute> {
            val viewModel: TransferFormViewModel = hiltViewModel()
            TransferFormScreen(
                viewModel = viewModel,
                onNavigateToConfirmation = { formData ->
                    val route = TransferConfirmationRoute(
                        recipientType = viewModel.getDisplayValue("recipientType", formData["recipientType"] ?: ""),
                        accountName = formData["accountName"] ?: "",
                        bankName = viewModel.getDisplayValue("bankCode", formData["bankCode"] ?: ""),
                        accountNumber = formData["accountNumber"] ?: "",
                        address = formData["address-name"] ?: "",
                        country = viewModel.getDisplayValue("address-country", formData["address-country"] ?: ""),
                        email = formData["email"] ?: "",
                        notes = formData["notes"] ?: ""
                    )
                    navController.navigate(route)
                }
            )
        }
        composable<TransferConfirmationRoute> { backStackEntry ->
            val data: TransferConfirmationRoute = backStackEntry.toRoute()
            TransferConfirmationScreen(
                data = data,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
