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

data class JadwalPengingat(
    val judulTugas: String,
    val waktuPengingat: String
)

interface PengingatJadwal {
    fun jadwalkan(jadwal: JadwalPengingat)
}

class PengingatJadwalPalsu : PengingatJadwal {
    val jadwalTersimpan = mutableListOf<JadwalPengingat>()

    override fun jadwalkan(jadwal: JadwalPengingat) {
        jadwalTersimpan.add(jadwal)
    }
}
