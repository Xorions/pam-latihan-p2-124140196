package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {
    var izinKamera by remember { mutableStateOf(hasCameraPermission()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (izinKamera) "diizinkan" else "belum diizinkan"}")
        Text(
            if (izinKamera) "Aplikasi dapat menggunakan kamera."
            else "Izin kamera belum tersedia di perangkat ini."
        )
        Button(onClick = { izinKamera = hasCameraPermission() }) {
            Text("Periksa Lagi")
        }
    }
}
