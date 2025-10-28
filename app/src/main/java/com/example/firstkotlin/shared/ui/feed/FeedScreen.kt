package com.example.firstkotlin.shared.ui.feed

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.core.screen.Screen
import com.example.firstkotlin.App.user.viewmodel.BaseViewModel
import com.example.firstkotlin.shared.presentation.feed.FeedViewModel
import org.koin.java.KoinJavaComponent.getKoin

object FeedScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel: FeedViewModel = getKoin().get()
        FeedScreenContent(viewModel = viewModel)
    }
}

// FeedScreenContent.kt
@Composable
fun FeedScreenContent(viewModel: FeedViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is BaseViewModel.UiEvent.ShowError -> {
                    // Show Snackbar or Toast
                }
                is BaseViewModel.UiEvent.ShowToast -> {
                    // Toast.makeText(...)
                }
                BaseViewModel.UiEvent.NavigateBack -> {
                    // navigator.pop()
                }
            }
        }
    }

    LazyColumn() {
        items(uiState.posts) { post ->
            PostItem(post)
        }
    }
}
