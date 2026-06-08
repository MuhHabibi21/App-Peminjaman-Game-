package com.rentopia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rentopia.app.ui.navigation.AppNavigation
import com.rentopia.app.ui.theme.RentopiaTheme
import com.rentopia.app.ui.viewmodel.AuthViewModel
import com.rentopia.app.ui.viewmodel.BuyerViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            RentopiaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val app = application as RentopiaApp
                    val authViewModel: AuthViewModel = viewModel(
                        factory = AuthViewModel.Factory(app.repository, app.sessionManager)
                    )
                    val buyerViewModel: BuyerViewModel = viewModel(
                        factory = BuyerViewModel.Factory(app.repository)
                    )
                    
                    AppNavigation(
                        authViewModel = authViewModel,
                        buyerViewModel = buyerViewModel
                    )
                }
            }
        }
    }
}
