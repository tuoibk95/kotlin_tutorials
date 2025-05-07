package com.example.firstkotlin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow

object HomeScreen : Screen {
    override val key: String = "home"
    val LocalUserName = compositionLocalOf<String> { "" }

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        CompositionLocalProvider(LocalUserName provides "Lê Văn Tươi") {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("${LocalUserName.current}", fontSize = 20.sp)
                Button(onClick = {
                    navigator?.push(DetailScreen())
                }) {
                    Text("Đi tới Chi Tiết")
                }
            }
        }
    }
}