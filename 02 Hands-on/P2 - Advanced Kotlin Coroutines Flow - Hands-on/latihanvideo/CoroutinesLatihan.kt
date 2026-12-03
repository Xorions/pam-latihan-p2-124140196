package latihanvideo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.system.measureTimeMillis

suspend fun ambilRiwayat(): String {
    delay(1500)
    return "Riwayat tersedia"
}

suspend fun ambilProfil(): String {
    delay(300)
    return "Profil tersedia"
}

suspend fun muatDetail(id: String): String = withContext(Dispatchers.IO) {
    delay(500)
    "Detail laporan $id"
}

fun main() = runBlocking {
    val sequentialTime = measureTimeMillis {
        ambilRiwayat()
        ambilProfil()
    }
    println("Sequential: ${sequentialTime}ms")

    val parallelTime = measureTimeMillis {
        val riwayat = async { ambilRiwayat() }
        val profil = async { ambilProfil() }
        riwayat.await()
        profil.await()
    }
    println("Async paralel: ${parallelTime}ms")

    val sequentialAsyncTime = measureTimeMillis {
        async { ambilRiwayat() }.await()
        async { ambilProfil() }.await()
    }
    println("Async await berurutan: ${sequentialAsyncTime}ms")

    println(muatDetail("1"))
}
