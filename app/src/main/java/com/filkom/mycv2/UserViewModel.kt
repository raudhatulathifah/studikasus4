package com.filkom.mycv2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import com.filkom.mycv2.data.UserData

class UserViewModel : ViewModel() {
    var user = mutableStateOf(UserData())

    fun daftarUser(nim: String, nama: String, email: String, alamat: String) {
        user.value = UserData(nim, nama, email, alamat)
    }
}
