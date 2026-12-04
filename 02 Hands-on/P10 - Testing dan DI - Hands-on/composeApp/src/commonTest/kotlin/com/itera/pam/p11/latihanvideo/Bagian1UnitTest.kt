package com.itera.pam.p11.latihanvideo

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = ""
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank()
}

class FormLaporanUiStateTest {
    @Test
    fun judulDanLokasiTerisiMengembalikanTrue() {
        val state = FormLaporanUiState(judul = "Laporan kegiatan", lokasi = "Gedung A")
        val bisaKirim = state.bisaKirim
        assertTrue(bisaKirim)
    }

    @Test
    fun judulKosongMengembalikanFalse() {
        val state = FormLaporanUiState(judul = "", lokasi = "Gedung A")
        val bisaKirim = state.bisaKirim
        assertFalse(bisaKirim)
    }

    @Test
    fun judulHanyaSpasiMengembalikanFalse() {
        val state = FormLaporanUiState(judul = "   ", lokasi = "Gedung A")
        val bisaKirim = state.bisaKirim
        assertFalse(bisaKirim)
    }

    @Test
    fun lokasiKosongMengembalikanFalse() {
        val state = FormLaporanUiState(judul = "Laporan kegiatan", lokasi = "")
        val bisaKirim = state.bisaKirim
        assertFalse(bisaKirim)
    }
}

fun contohPengujianDenganCheck() {
    val formValid = FormLaporanUiState(judul = "Laporan kegiatan", lokasi = "Gedung A")
    check(formValid.bisaKirim)

    val formTidakValid = FormLaporanUiState(judul = "", lokasi = "Gedung A")
    check(!formTidakValid.bisaKirim)
}
