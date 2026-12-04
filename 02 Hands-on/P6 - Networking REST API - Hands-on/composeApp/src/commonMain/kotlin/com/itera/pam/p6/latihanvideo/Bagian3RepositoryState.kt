package com.itera.pam.p6.latihanvideo

data class LaporanModel(
    val id: Int?,
    val title: String,
    val completed: Boolean,
    val userId: Int
)

fun LaporanDto.keLaporan(): LaporanModel = LaporanModel(
    id = null,
    title = title,
    completed = completed,
    userId = userId
)

fun TaskDto.keLaporan(): LaporanModel = LaporanModel(
    id = id,
    title = title,
    completed = completed,
    userId = userId
)

fun pesanUntuk(error: Throwable): String = when {
    error.message?.contains("timeout", ignoreCase = true) == true ->
        "Koneksi terlalu lama. Periksa jaringanmu lalu coba lagi."
    error.message?.contains("connect", ignoreCase = true) == true ->
        "Tidak dapat terhubung ke jaringan. Periksa koneksi internetmu."
    else -> error.message?.takeIf { it.isNotBlank() } ?: "Terjadi kesalahan. Silakan coba lagi."
}

class SumberLaporanJaringan(private val api: LaporanApi) {
    suspend fun muatDaftar(): List<LaporanModel> =
        api.ambilSemua().map { it.keLaporan() }

    suspend fun kirim(laporan: LaporanDto): String = try {
        api.kirimBaru(laporan)
        "Laporan terkirim"
    } catch (error: Exception) {
        pesanUntuk(error)
    }
}
