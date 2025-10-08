package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun detail(onDaftar: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "DETAIL",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "NIM: 12345678", fontSize = 14.sp, modifier = Modifier.padding(vertical = 6.dp))
        Text(text = "Nama: Raudhatul athifah", fontSize = 14.sp, modifier = Modifier.padding(vertical = 6.dp))
        Text(text = "Email: raudhatulathifah@filkom.ac.id", fontSize = 14.sp, modifier = Modifier.padding(vertical = 6.dp))
        Text(text = "Alamat: Malang", fontSize = 14.sp, modifier = Modifier.padding(vertical = 6.dp))

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { onDaftar() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview
@Composable
fun DetailPreview() {
    detail({})
}
