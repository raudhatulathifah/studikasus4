package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filkom.mycv2.viewmodel.UserViewModel

@Composable
fun detail(
    userViewModel: UserViewModel,
    onDaftar: () -> Unit
) {
    val user = userViewModel.user.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Detail Pengguna", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text("NIM: ${user.nim}")
        Text("Nama: ${user.nama}")
        Text("Email: ${user.email}")
        Text("Alamat: ${user.alamat}")

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onDaftar, modifier = Modifier.fillMaxWidth()) {
            Text("Daftar")
        }
    }
}
