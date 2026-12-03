package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun KartuLaporan(ringkas: String, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .clickable(onClick = onKlik)
    ) {
        Text(ringkas, modifier = Modifier.padding(16.dp))
    }
}

private fun bukaLaporan() {}

@Composable
fun ContohPemanggilanKartuLaporan() {
    Column {
        KartuLaporan(ringkas = "Laporan baru", onKlik = ::bukaLaporan)
        KartuLaporan("Laporan diproses") { bukaLaporan() }
        listOf("Laporan selesai", "Laporan menunggu").forEach { ringkas ->
            KartuLaporan(ringkas) { bukaLaporan() }
        }
    }
}
