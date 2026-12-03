package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class LaporanDaftar(
    val ringkas: String,
    val selesai: Boolean,
    val waktu: Long
)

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

@Composable
fun DaftarLaporanBelumSelesai(daftar: List<LaporanDaftar>) {
    LazyColumn {
        items(
            daftar
                .filter { !it.selesai }
                .sortedByDescending { it.waktu }
        ) { laporan ->
            KartuLaporan(laporan.ringkas) { bukaLaporan() }
        }
    }
}
