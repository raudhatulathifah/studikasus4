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
fun DaftarScreen(navController: NavController, viewModel: UserViewModel) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("DAFTAR", style = MaterialTheme.typography.headlineMedium)

        TextField(value = nim, onValueChange = { nim = it }, label = { Text("NIM") })
        TextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") })
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        TextField(value = alamat, onValueChange = { alamat = it }, label = { Text("Alamat") })
        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") })

        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            viewModel.registerUser(nim, nama, email, alamat, password)
            navController.navigate("detail")
        }) {
            Text("SIMPAN")
        }

        if (viewModel.errorMessage.value.isNotEmpty()) {
            Text(viewModel.errorMessage.value, color = Color.Blue)
        }
    }
}
