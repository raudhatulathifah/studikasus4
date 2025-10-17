package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filkom.mycv2.data.UserData

@Composable
fun UserCard(user: UserData) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Nama: ${user.nama}")
            Text("NIM: ${user.nim}")
            Text("Email: ${user.email}")
            Text("Alamat: ${user.alamat}")
        }
    }
}
