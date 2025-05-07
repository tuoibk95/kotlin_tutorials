package com.example.firstkotlin.App.user.di

// di/AppModule.kt
import com.example.firstkotlin.App.user.network.ApiClient
import com.example.firstkotlin.App.user.repository.UserRepository
import com.example.firstkotlin.App.user.viewmodel.UserViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApiClient.client } // HttpClient
    single { UserRepository(get()) } // inject HttpClient vào repo
    viewModel { UserViewModel(get()) } // inject UserRepository vào viewmodel
}
