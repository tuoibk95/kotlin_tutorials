package com.example.firstkotlin.shared.domain.repository

import com.example.firstkotlin.shared.domain.model.Post

interface PostRepository {
    suspend fun getAllPosts(): List<Post>
}