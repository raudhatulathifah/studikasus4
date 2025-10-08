package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.Login
import com.filkom.mycv2.screen.detail
import com.filkom.mycv2.screen.daftar
import com.filkom.mycv2.ui.theme.MyCV2Theme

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
                NavHost(navController = navController, startDestination = NavDestination.Login) {

                    composable(NavDestination.Login) {
                        Login(
                            onLogin = { navController.navigate(NavDestination.Detail) },
                            onDaftar = { navController.navigate(NavDestination.Daftar) }
                        )
                    }

                    composable(NavDestination.Detail) {
                        detail(
                            onDaftar = { navController.navigate(NavDestination.Daftar) }
                        )
                    }

                    composable(NavDestination.Daftar) {
                        daftar(
                            onSimpan = { navController.navigate(NavDestination.Detail) }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    MyCV2Theme { }
}
