package com.example.firstkotlin.App.user.viewmodel

import com.example.firstkotlin.App.user.network.UserDto
import com.example.firstkotlin.App.user.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class UserViewModel(private val userRepo: UserRepository) : BaseViewModel() {

    private val _users = MutableStateFlow<List<UserDto>>(emptyList())
    val users: StateFlow<List<UserDto>> = _users

    private val _isLogin = MutableStateFlow<String>("")
    val isLogin: StateFlow<String> = _isLogin

    fun fetchUsers() {
        launch {
            _isLogin.value = userRepo.login("tuoibk95", "123456")
//            _users.value = userRepo.getUsers()
        }
    }
}
