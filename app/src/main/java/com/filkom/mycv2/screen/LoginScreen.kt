package com.example.mycv.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mycv.ui.theme.UserViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: UserViewModel) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("LOGIN", style = MaterialTheme.typography.headlineMedium)

        TextField(value = nim, onValueChange = { nim = it }, label = { Text("NIM") })
        TextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") })

        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            val success = viewModel.loginUser(nim, nama)
            if (success) {
                navController.navigate("detail")
            }
        }) {
            Text("Login")
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = { navController.navigate("daftar") }) {
            Text("Daftar")
        }

        if (viewModel.errorMessage.value.isNotEmpty()) {
            Text(viewModel.errorMessage.value, color = Color.Red)
        }
    }
}
