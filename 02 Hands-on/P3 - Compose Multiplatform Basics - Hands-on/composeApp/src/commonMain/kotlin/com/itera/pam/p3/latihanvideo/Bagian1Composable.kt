package com.itera.pam.p3.latihanvideo

import androidx.compose.material3.Text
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
