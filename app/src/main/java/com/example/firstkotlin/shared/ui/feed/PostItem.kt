package com.example.firstkotlin.shared.ui.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstkotlin.shared.domain.model.Post

@Composable
fun PostItem(post: Post) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Header: Avatar + Tên + Thời gian
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
            ) {
                // Avatar placeholder
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = post.author, fontWeight = FontWeight.Bold)
                Text(text = post.time, fontSize = 12.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Nội dung bài viết
        Text(text = post.content, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(12.dp))

        // Footer: Like - Comment - View
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "❤️ ${post.likes}", fontSize = 13.sp)
            Text(text = "💬 ${post.comments}", fontSize = 13.sp)
            Text(text = "👁 ${post.views}", fontSize = 13.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))
        Divider()
    }
}
