package com.itera.pam.p6.latihanvideo

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class TaskDto(
    val id: Int,
    val title: String,
    val completed: Boolean,
    val userId: Int
)

fun buatClient(): HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

@Serializable
data class LaporanDto(
    val title: String,
    val completed: Boolean,
    val userId: Int
)

class LaporanApi(private val client: HttpClient) {
    suspend fun ambilSemua(): List<TaskDto> =
        client.get("$baseUrl/todos").body()

    suspend fun ambilSatu(id: Int): TaskDto =
        client.get("$baseUrl/todos/$id").body()

    suspend fun kirimBaru(laporan: LaporanDto): TaskDto =
        client.post("$baseUrl/todos") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()

    private companion object {
        const val baseUrl = "https://jsonplaceholder.typicode.com"
    }
}
