package com.example.firstkotlin.App.user.repository

import com.example.firstkotlin.App.user.network.UserDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class UserRepository(private val client: HttpClient) {

    suspend fun getUsers(): List<UserDto> {
        return client.get("http://your-api.com/users").body()
    }

    suspend fun login(username: String, password: String): String {
        return client.post("http://192.168.1.104:5000/Accounts/login") {
            url {
                parameters.append("username", username)
                parameters.append("password", password)
            }
//            headers {
//                append(HttpHeaders.Accept, "*/*")
//            }
            setBody("")
        }.body()
    }
}