package latihanvideo

sealed class NetworkResult<out T> {
    object Loading : NetworkResult<Nothing>()
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val pesan: String) : NetworkResult<Nothing>()
}

fun <T> NetworkResult<T>.tangani(): String = when (this) {
    NetworkResult.Loading -> "Sedang memuat"
    is NetworkResult.Success -> "Berhasil: $data"
    is NetworkResult.Error -> "Gagal: $pesan"
}

fun main() {
    println(NetworkResult.Loading.tangani())
    println(NetworkResult.Success("Data laporan").tangani())
    println(NetworkResult.Error("Koneksi gagal").tangani())
}
