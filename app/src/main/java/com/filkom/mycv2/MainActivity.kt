package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.*
import com.filkom.mycv2.ui.theme.MyCV2Theme
import com.filkom.mycv2.viewmodel.UserViewModel

object NavDestination {
    const val Login = "login"
    const val Detail = "detail"
    const val Daftar = "daftar"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                val navController = rememberNavController()
                val userViewModel: UserViewModel = viewModel()

                NavHost(navController = navController, startDestination = NavDestination.Login) {
                    composable(NavDestination.Login) {
                        Login(
                            onLogin = { navController.navigate(NavDestination.Detail) },
                            onDaftar = { navController.navigate(NavDestination.Daftar) }
                        )
                    }

                    composable(NavDestination.Detail) {
                        detail(
                            userViewModel = userViewModel,
                            onDaftar = { navController.navigate(NavDestination.Daftar) }
                        )
                    }

                    composable(NavDestination.Daftar) {
                        daftar(
                            onSimpan = { nim, nama, email, alamat ->
                                userViewModel.daftarUser(nim, nama, email, alamat)
                                navController.navigate(NavDestination.Detail)
                            }
                        )
                    }
                }
            }
        }
    }
}
