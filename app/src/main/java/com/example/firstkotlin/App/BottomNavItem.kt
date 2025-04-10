package com.example.firstkotlin.App

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.ui.graphics.vector.ImageVector
import cafe.adriel.voyager.core.screen.Screen
import com.example.firstkotlin.HomeScreen

sealed class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val screen: Screen
) {
    object Orders : BottomNavItem("Đơn hàng", Icons.Default.Add, OrderScreen)
    object Home : BottomNavItem("Trang chủ", Icons.Default.Home, HomeScreen)
    object More : BottomNavItem("Khác", Icons.Default.MoreVert, MoreScreen)

    companion object {
        val items = listOf(Orders, Home, More)
    }
}