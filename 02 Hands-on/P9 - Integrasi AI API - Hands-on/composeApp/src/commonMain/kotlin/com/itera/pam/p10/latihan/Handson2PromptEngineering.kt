package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.AiRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class JawabanTerstruktur(
    val jawaban: String,
    val poinPenting: List<String>
)

fun buildPrompt(userInput: String): String {
    val systemInstruction = """
        Kamu adalah asisten belajar yang menjawab dalam Bahasa Indonesia.
        Balas hanya dengan JSON valid tanpa markdown menggunakan bentuk:
        {"jawaban":"ringkasan jawaban","poinPenting":["poin 1","poin 2"]}
        Isi jawaban dengan ringkas dan gunakan poinPenting untuk konsep utama.
    """.trimIndent()
    return "$systemInstruction\n\nPertanyaan pengguna:\n${userInput.trim()}"
}

fun parseJawabanTerstruktur(json: String): JawabanTerstruktur =
    Json { ignoreUnknownKeys = true }.decodeFromString<JawabanTerstruktur>(json)

private class MockStructuredAiRepository : AiRepository {
    override suspend fun ask(prompt: String): Result<String> {
        delay(700)
        val pertanyaan = prompt.substringAfter("Pertanyaan pengguna:").trim()
        val hasil = JawabanTerstruktur(
            jawaban = "Jawaban simulasi untuk: $pertanyaan",
            poinPenting = listOf("Pahami konsep utama", "Coba contoh sederhana")
        )
        return Result.success(Json.encodeToString(hasil))
    }
}

private val mockRepository = MockStructuredAiRepository()

@Composable
fun Handson2Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Structured JSON Output")
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Pertanyaan") },
            enabled = !isLoading
        )
        Button(
            onClick = {
                promptPreview = buildPrompt(input)
                scope.launch {
                    isLoading = true
                    answer = mockRepository.ask(promptPreview).fold(
                        onSuccess = { output ->
                            runCatching { parseJawabanTerstruktur(output) }
                                .fold(
                                    onSuccess = { parsed ->
                                        "${parsed.jawaban}\n\nPoin penting:\n${parsed.poinPenting.joinToString("\n") { "• $it" }}"
                                    },
                                    onFailure = { "Output JSON tidak valid: ${it.message}" }
                                )
                        },
                        onFailure = { "Gagal: ${it.message}" }
                    )
                    isLoading = false
                }
            },
            enabled = input.isNotBlank() && !isLoading
        ) {
            Text("Kirim")
        }
        Text("Prompt:")
        Text(promptPreview.ifBlank { "Belum ada prompt." })
        Text("Hasil:")
        Text(answer.ifBlank { "Belum ada jawaban." })
    }
}
