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
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Menunggu -> "Menunggu"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
}

fun Laporan.ringkas(): String = "$judul (${status.label()})"
