package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun SapaanPelapor(nama: String) {
    Text(text = "Halo, $nama")
}

fun panggilDariFungsiBiasa(): @Composable () -> Unit = {
    SapaanPelapor("Pelapor")
}

@Composable
fun PanggilDariFungsiBiasaWrapper() {
    val sapaan = panggilDariFungsiBiasa()
    sapaan()
}

@Composable
fun TombolAksi() {
    Row {
        Button(onClick = {}) {
            Text("Button")
        }
        OutlinedButton(onClick = {}) {
            Text("Outlined")
        }
        TextButton(onClick = {}) {
            Text("Text")
        }
    }
}
