package com.itera.pam.p10.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

interface AsistenLaporan {
    suspend fun beriSaran(judulTugas: String, deskripsiTugas: String): Result<SaranLaporan>
}

sealed interface AsistenUiState {
    data object Awal : AsistenUiState
    data object Memuat : AsistenUiState
    data class Berhasil(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> = Result.success(
        SaranLaporan(
            kategori = "Tugas kuliah",
            urgensi = "Sedang",
            ringkasanTindakan = "Buat langkah pengerjaan untuk $judulTugas berdasarkan deskripsi tugas."
        )
    )
}

class AsistenGemini(
    private val apiKey: String,
    private val client: HttpClient
) : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> {
        if (apiKey.isBlank()) {
            return Result.failure(IllegalArgumentException("API key Gemini belum diatur."))
        }

        return try {
            val request = GeminiRequest(
                contents = listOf(
                    ContentDto(
                        parts = listOf(
                            PartDto(text = susunPromptTugas(judulTugas, deskripsiTugas))
                        )
                    )
                ),
                generationConfig = GenerationConfigDto(
                    responseMimeType = "application/json",
                    responseSchema = SKEMA_SARAN
                )
            )
            val response = client.post(
                "https://generativelanguage.googleapis.com/v1beta/models/" +
                    "gemini-2.5-flash:generateContent?key=$apiKey"
            ) {
                contentType(ContentType.Application.Json)
                setBody(Json.encodeToString(request))
            }
            if (response.status.value !in 200..299) {
                return Result.failure(
                    IllegalStateException("Gemini API merespons HTTP ${response.status.value}.")
                )
            }

            val json = Json { ignoreUnknownKeys = true }
            val geminiResponse = json.decodeFromString<GeminiResponse>(response.bodyAsText())
            val output = geminiResponse.candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?.takeIf { it.isNotBlank() }
                ?: return Result.failure(IllegalStateException("Gemini tidak mengirim saran."))
            Result.success(json.decodeFromString<SaranLaporan>(output))
        } catch (error: Exception) {
            Result.failure(error)
        }
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> = Result.failure(
        Exception("Layanan AI sedang tidak tersedia")
    )
}

@Composable
fun LayarAsisten(
    state: AsistenUiState,
    onMintaSaran: () -> Unit = {},
    onCobaLagi: () -> Unit = onMintaSaran
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Asisten Laporan Tugas")
        when (val currentState = state) {
            AsistenUiState.Awal -> {
                Text("Masukkan tugas untuk mendapatkan saran pengerjaan.")
                Button(onClick = onMintaSaran) {
                    Text("Minta Saran")
                }
            }
            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Asisten sedang menyiapkan saran...")
            }
            is AsistenUiState.Berhasil -> {
                Text("Kategori: ${currentState.saran.kategori}")
                Text("Urgensi: ${currentState.saran.urgensi}")
                Text(currentState.saran.ringkasanTindakan)
            }
            is AsistenUiState.Gagal -> {
                Text(currentState.pesan)
                Button(onClick = onCobaLagi) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
