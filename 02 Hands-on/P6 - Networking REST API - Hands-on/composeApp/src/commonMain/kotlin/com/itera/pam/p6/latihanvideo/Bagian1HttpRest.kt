package com.itera.pam.p6.latihanvideo

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Sukses"
    in 300..399 -> "Pengalihan (Redirect)"
    in 400..499 -> "Kesalahan klien"
    in 500..599 -> "Kesalahan server"
    else -> "Kode status tidak dikenal"
}

fun main() {
    println(artiStatus(301))
}
