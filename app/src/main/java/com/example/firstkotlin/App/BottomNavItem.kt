package com.example.firstkotlin.App

import cafe.adriel.voyager.core.screen.Screen
import com.example.firstkotlin.HomeScreen
import com.example.firstkotlin.R

sealed class BottomNavItem(
    val title: String,
    val icon: Int,
    val screen: Screen
) {
    object Orders : BottomNavItem("Đơn hàng", R.drawable.ic_warehouse, OrderScreen)
    object Home : BottomNavItem("Trang chủ", R.drawable.ic_home, HomeScreen)
    object More : BottomNavItem("Khác", R.drawable.ic_more, MoreScreen)

    companion object {
        val items = listOf(Orders, Home, More)
    }
}