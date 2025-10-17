package com.example.mycv.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mycv.ui.theme.UserViewModel

@Composable
fun DetailScreen(navController: NavController, viewModel: UserViewModel) {
    val user = viewModel.currentUser.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("DETAIL USER", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))

        if (user != null) {
            Text("NIM: ${user.nim}")
            Text("Nama: ${user.nama}")
            Text("Email: ${user.email}")
            Text("Alamat: ${user.alamat}")
        } else {
            Text("Tidak ada data user")
        }

        Spacer(Modifier.height(16.dp))

        Button(onClick = { navController.navigate("daftar") }) {
            Text("Daftar")
        }
    }
}
