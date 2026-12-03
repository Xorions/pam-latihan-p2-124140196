package com.itera.pam.p3.latihanvideo

import androidx.compose.foundation.clickable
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

private val daftarLaporanSimulasi = List(200) { index ->
    LaporanDaftar(
        ringkas = "Laporan ${index + 1}",
        selesai = index % 4 == 0,
        waktu = index.toLong()
    )
}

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
    LazyColumn {
        item {
            KartuLaporan(ringkas = "Panggilan dengan method reference", onKlik = ::bukaLaporan)
        }
        item {
            KartuLaporan(
                ringkas = "Panggilan dengan parameter eksplisit",
                onKlik = { bukaLaporan() }
            )
        }
        item {
            KartuLaporan("Panggilan dengan trailing lambda") { bukaLaporan() }
        }
        items(daftarLaporanSimulasi) { laporan ->
            KartuLaporan(laporan.ringkas) { bukaLaporan() }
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

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (indeks in 0 until kali) {
        aksi(indeks)
    }
}
