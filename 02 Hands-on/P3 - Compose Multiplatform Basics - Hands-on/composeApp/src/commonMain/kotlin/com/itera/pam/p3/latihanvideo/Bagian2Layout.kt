package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun LayarDaftar() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Laporan")
            Text("Terbaru")
        }
        Text("Daftar laporan")
    }
}

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(lokasi, modifier = Modifier.weight(2f))
        Text(waktu, modifier = Modifier.weight(1f))
    }
}

@Composable
fun LabelStatus(status: String) {
    Box {
        Text(
            text = status,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .background(Color.LightGray)
                .padding(8.dp)
        )
    }
}

@Composable
fun FotoLaporan(fotoUrl: String?) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(if (fotoUrl == null) "Tidak ada foto" else "Foto laporan")
    }
}

@Composable
fun KotakBerlapis() {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .background(Color.LightGray)
            .padding(8.dp)
    ) {
        Text("Konten")
    }
}
