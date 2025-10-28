package com.example.firstkotlin.App.user.di

// di/AppModule.kt
import com.example.firstkotlin.App.user.network.ApiClient
import com.example.firstkotlin.App.user.repository.UserRepository
import com.example.firstkotlin.App.user.viewmodel.UserViewModel
import com.example.firstkotlin.shared.data.repository.PostRepositoryImpl
import com.example.firstkotlin.shared.domain.repository.PostRepository
import com.example.firstkotlin.shared.domain.usecase.GetFeedUseCase
import com.example.firstkotlin.shared.presentation.feed.FeedViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApiClient.client } // HttpClient
    single { UserRepository(get()) } // inject HttpClient vào repo
    single<PostRepository> { PostRepositoryImpl() }
    factory { GetFeedUseCase(get()) }
    viewModel { UserViewModel(get()) } // inject UserRepository vào viewmodel
    viewModel { FeedViewModel(get()) }
}
