package com.example.firstkotlin.shared.presentation.feed

import com.example.firstkotlin.shared.domain.model.Post

data class FeedUIState(
    val posts: List<Post> = emptyList()
)