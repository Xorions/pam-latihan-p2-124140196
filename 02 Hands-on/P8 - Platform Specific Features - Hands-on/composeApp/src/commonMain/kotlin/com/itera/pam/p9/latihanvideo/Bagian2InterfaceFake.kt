package com.itera.pam.p9.latihanvideo

fun gedungTerdekat(): String {
    val daftarGedung = listOf(
        "Gedung Kuliah Umum 1",
        "Gedung Kuliah Umum 2",
        "Laboratorium Teknik",
        "Perpustakaan ITERA"
    )
    return daftarGedung.random()
}

interface Pemberitahu {
    fun kirimPesan(pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTerkirim = mutableListOf<String>()

    override fun kirimPesan(pesan: String) {
        pesanTerkirim.add(pesan)
    }
}
