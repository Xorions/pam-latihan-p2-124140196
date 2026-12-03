package latihanvideo

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

object SumberLaporanPalsu {
    fun pantau(laporanAwal: Laporan): Flow<Laporan> = flow {
        delay(500)
        emit(laporanAwal.copy(status = StatusLaporan.Menunggu))
        delay(500)
        emit(laporanAwal.copy(status = StatusLaporan.Diproses))
        delay(500)
        emit(laporanAwal.copy(status = StatusLaporan.Selesai))
    }
}

fun main() = runBlocking {
    val laporanAwal = Laporan(
        id = "1",
        judul = "Jalan rusak",
        status = StatusLaporan.Menunggu
    )
    val aliran = SumberLaporanPalsu.pantau(laporanAwal)

    val durasiPertama = measureTimeMillis {
        aliran.collect { println(it.ringkas()) }
    }
    println("Koleksi pertama: ${durasiPertama}ms")

    val durasiKedua = measureTimeMillis {
        aliran.collect { println(it.ringkas()) }
    }
    println("Koleksi kedua: ${durasiKedua}ms")

    aliran
        .map { it.ringkas() }
        .filter { it.contains("Selesai") }
        .collect { println(it) }
}
