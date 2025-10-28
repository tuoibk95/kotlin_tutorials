package com.example.firstkotlin.shared.domain.model

data class Post(
    val id: Int,
    val username: String,
    val avatarUrl: String,
    val time: String,
    val text: String,
    val imageUrls: List<String>,
    val likes: Int,
    val comments: Int,
    val author: String,
    val content: String,
    val views: Int
)
