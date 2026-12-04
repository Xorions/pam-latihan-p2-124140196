package com.itera.pam.p10.latihanvideo

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val ringkasanTindakan: String
)

@Serializable
data class Skema(
    val type: String,
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val properties: Map<String, Skema>? = null,
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val required: List<String>? = null
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema(type = "STRING"),
        "urgensi" to Skema(type = "STRING"),
        "ringkasanTindakan" to Skema(type = "STRING")
    ),
    required = listOf("kategori", "urgensi", "ringkasanTindakan")
)

@Serializable
data class GeminiRequest(
    val contents: List<ContentDto>,
    val generationConfig: GenerationConfigDto = GenerationConfigDto()
)

@Serializable
data class ContentDto(val parts: List<PartDto>)

@Serializable
data class PartDto(val text: String)

@Serializable
data class GenerationConfigDto(
    val responseMimeType: String = "application/json",
    val responseSchema: Skema = SKEMA_SARAN
)

@Serializable
data class GeminiResponse(val candidates: List<CandidateDto>? = null)

@Serializable
data class CandidateDto(val content: ContentDto? = null)
