package com.example.firstkotlin.shared.presentation.feed

import com.example.firstkotlin.App.user.viewmodel.BaseViewModel
import com.example.firstkotlin.shared.domain.usecase.GetFeedUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FeedViewModel(
    private val getFeedUseCase: GetFeedUseCase
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(FeedUIState())
    val uiState: StateFlow<FeedUIState> = _uiState

    init {
        fetchFeed()
    }

    private fun fetchFeed() {
        launch {
            val result = getFeedUseCase() // <=> getFeedUseCase.invoke()
            _uiState.value = FeedUIState(posts = result)
        }
    }
}