package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
