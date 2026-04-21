package com.transfer.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.transfer.app.ui.navigation.TransferNavHost
import com.transfer.app.ui.theme.TransferAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TransferAppTheme {
                val navController = rememberNavController()
                TransferNavHost(navController = navController)
            }
        }
    }
}
