package com.example.firstkotlin.App

import cafe.adriel.voyager.core.screen.Screen
import com.example.firstkotlin.HomeScreen
import com.example.firstkotlin.R
import com.example.firstkotlin.shared.ui.feed.FeedScreen

sealed class BottomNavItem(
    val title: String,
    val icon: Int,
    val screen: Screen
) {
    object Orders : BottomNavItem("Đơn hàng", R.drawable.ic_warehouse, OrderScreen)
    object Home : BottomNavItem("Trang chủ", R.drawable.ic_home, HomeScreen)
    object More : BottomNavItem("Khác", R.drawable.ic_more, MoreScreen)
    object Post : BottomNavItem("Post", R.drawable.ic_post, FeedScreen)

    companion object {
        val items = listOf(Post, Orders, Home, More)
    }
}