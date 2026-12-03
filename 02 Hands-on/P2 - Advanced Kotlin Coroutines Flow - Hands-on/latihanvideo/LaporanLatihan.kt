package latihanvideo

data class Laporan(
    val id: String,
    val judul: String,
    val status: StatusLaporan,
    val fotoUrl: String? = null
)

sealed class StatusLaporan {
    object Menunggu : StatusLaporan()
    object Diproses : StatusLaporan()
    object Selesai : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Menunggu -> "Menunggu"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "$judul (${status.label()})"

fun Laporan.adaFoto(): Boolean = fotoUrl != null
