package com.example.mycv.ui.theme

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.mycv.data.UserData

class UserViewModel : ViewModel() {

    private val userList = mutableListOf<UserData>()
    var currentUser = mutableStateOf<UserData?>(null)
    var errorMessage = mutableStateOf("")

    fun registerUser(nim: String, nama: String, email: String, alamat: String, password: String) {
        if (userList.any { it.nim == nim }) {
            errorMessage.value = "NIM sudah terdaftar!"
        } else {
            val newUser = UserData(nim, nama, email, alamat, password)
            userList.add(newUser)
            currentUser.value = newUser
            errorMessage.value = "Pendaftaran berhasil!"
        }
    }

    fun loginUser(nim: String, nama: String): Boolean {
        val user = userList.find { it.nim == nim && it.nama == nama }
        return if (user != null) {
            currentUser.value = user
            errorMessage.value = ""
            true
        } else {
            errorMessage.value = "NIM atau Nama salah!"
            false
        }
    }
}
