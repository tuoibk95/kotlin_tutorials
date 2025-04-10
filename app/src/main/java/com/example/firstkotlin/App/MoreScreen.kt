package com.example.firstkotlin.App

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.firstkotlin.R

object MoreScreen : Screen {
    @Composable
    override fun Content() {
        MoreScreenContent()
    }

    @Composable
    fun MoreScreenContent() {
        val navigator = LocalNavigator.currentOrThrow
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF2F6FF))
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0073E6))
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(R.drawable.cukcuk), // thay bằng ảnh thật
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("NV Order", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Phở phụ gia", color = Color.White.copy(alpha = 0.8f))
                    Text("phophugia.cukcuk.vn", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Menu
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                MoreMenuItem(painterResource(R.drawable.book_saved), text = "Tri thức") {
                    navigator?.push(KnowledgeScreen)
                }
                MoreMenuItem(painterResource(R.drawable.introduce), text = "Giới thiệu cho bạn")
                MoreMenuItem(painterResource(R.drawable.cukcuk), text = "Sản phẩm", isHighlighted = true)
                MoreMenuItem(painterResource(R.drawable.star), text = "Đánh giá ứng dụng")
                MoreMenuItem(painterResource(R.drawable.info_circle), text = "Gửi thông báo lỗi")
                MoreMenuItem(painterResource(R.drawable.danger), text =  "Thông tin sản phẩm")
                MoreMenuItem(painterResource(R.drawable._4_support), text =  "Chat với MISA CukCuk")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Logout
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Divider()
                MoreMenuItem(painterResource(R.drawable.logout), text = "Đăng xuất", iconColor = Color.Red, textColor = Color.Red)
            }
        }
    }

    @Composable
    fun MoreMenuItem(
        icon: Painter? = null,                    // Icon từ resource (SVG/PNG)
        vectorIcon: ImageVector? = null,          // Hoặc icon mặc định (ImageVector)
        text: String,
        isHighlighted: Boolean = false,
        iconColor: Color = Color.Black,
        textColor: Color = Color.Black,
        onClick: () -> Unit = {}
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    painter = icon,
                    contentDescription = text,
                    tint = if (isHighlighted) Color(0xFF0073E6) else iconColor,
                    modifier = Modifier.size(24.dp)
                )
            } else if (vectorIcon != null) {
                Icon(
                    imageVector = vectorIcon,
                    contentDescription = text,
                    tint = if (isHighlighted) Color(0xFF0073E6) else iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = text,
                fontSize = 16.sp,
                color = if (isHighlighted) Color(0xFF0073E6) else textColor
            )
        }
    }
}