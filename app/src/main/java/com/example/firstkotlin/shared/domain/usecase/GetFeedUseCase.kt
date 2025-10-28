package com.example.firstkotlin.shared.domain.usecase

import com.example.firstkotlin.shared.domain.model.Post
import com.example.firstkotlin.shared.domain.repository.PostRepository

class GetFeedUseCase(private val repo: PostRepository) {
    suspend operator fun invoke(): List<Post> = repo.getAllPosts()
}