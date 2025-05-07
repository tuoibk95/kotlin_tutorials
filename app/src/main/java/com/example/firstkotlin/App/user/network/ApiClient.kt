package com.example.firstkotlin.App.user.network

// network/ApiClient.kt
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable

object ApiClient {
    val client = HttpClient {
        install(ContentNegotiation) {
            json()
        }
    }
}

// Model response
@Serializable
data class UserDto(
    val id: Int,
    val name: String
)
