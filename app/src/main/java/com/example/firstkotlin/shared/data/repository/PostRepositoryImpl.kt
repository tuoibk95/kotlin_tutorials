package com.example.firstkotlin.shared.data.repository

import com.example.firstkotlin.shared.domain.model.Post
import com.example.firstkotlin.shared.domain.repository.PostRepository

class PostRepositoryImpl : PostRepository {
    override suspend fun getAllPosts(): List<Post> {
        return listOf(
            Post(
                id = 1,
                username = "nguyenvana",
                avatarUrl = "", // Tạm thời để trống nếu chưa dùng ảnh
                time = "1 giờ trước",
                text = "Đây là bài viết đầu tiên!",
                imageUrls = listOf(),
                likes = 120,
                comments = 10,
                author = "Nguyễn Văn A",
                content = "Chia sẻ một chút cảm xúc ngày đầu đi làm.",
                views = 450
            ),
            Post(
                id = 2,
                username = "tranthib",
                avatarUrl = "",
                time = "2 giờ trước",
                text = "Thời tiết hôm nay thật đẹp ☀️",
                imageUrls = listOf(),
                likes = 89,
                comments = 5,
                author = "Trần Thị B",
                content = "Cảm ơn cuộc sống mỗi ngày vẫn trôi qua thật yên bình.",
                views = 300
            ),
            Post(
                id = 3,
                username = "leminhc",
                avatarUrl = "",
                time = "3 giờ trước",
                text = "Bạn đã thử món này chưa?",
                imageUrls = listOf(),
                likes = 150,
                comments = 18,
                author = "Lê Minh C",
                content = "Món mì cay 7 cấp độ ở quận 1 thực sự bùng nổ vị giác!",
                views = 500
            ),
            Post(
                id = 4,
                username = "phamthid",
                avatarUrl = "",
                time = "5 giờ trước",
                text = "Quote hay trong sách mình đọc hôm qua...",
                imageUrls = listOf(),
                likes = 70,
                comments = 2,
                author = "Phạm Thị D",
                content = "\"Hãy sống như thể hôm nay là ngày cuối cùng.\"",
                views = 190
            ),
            Post(
                id = 5,
                username = "dangvanh",
                avatarUrl = "",
                time = "6 giờ trước",
                text = "Một ngày cuối tuần thư giãn",
                imageUrls = listOf(),
                likes = 110,
                comments = 7,
                author = "Đặng Văn H",
                content = "Dạo quanh hồ Gươm, uống cafe, và đọc sách. Tuyệt vời!",
                views = 320
            ),
            Post(
                id = 1,
                username = "nguyenvana",
                avatarUrl = "", // Tạm thời để trống nếu chưa dùng ảnh
                time = "1 giờ trước",
                text = "Đây là bài viết đầu tiên!",
                imageUrls = listOf(),
                likes = 120,
                comments = 10,
                author = "Nguyễn Văn A",
                content = "Chia sẻ một chút cảm xúc ngày đầu đi làm.",
                views = 450
            ),
            Post(
                id = 2,
                username = "tranthib",
                avatarUrl = "",
                time = "2 giờ trước",
                text = "Thời tiết hôm nay thật đẹp ☀️",
                imageUrls = listOf(),
                likes = 89,
                comments = 5,
                author = "Trần Thị B",
                content = "Cảm ơn cuộc sống mỗi ngày vẫn trôi qua thật yên bình.",
                views = 300
            ),
            Post(
                id = 3,
                username = "leminhc",
                avatarUrl = "",
                time = "3 giờ trước",
                text = "Bạn đã thử món này chưa?",
                imageUrls = listOf(),
                likes = 150,
                comments = 18,
                author = "Lê Minh C",
                content = "Món mì cay 7 cấp độ ở quận 1 thực sự bùng nổ vị giác!",
                views = 500
            ),
            Post(
                id = 4,
                username = "phamthid",
                avatarUrl = "",
                time = "5 giờ trước",
                text = "Quote hay trong sách mình đọc hôm qua...",
                imageUrls = listOf(),
                likes = 70,
                comments = 2,
                author = "Phạm Thị D",
                content = "\"Hãy sống như thể hôm nay là ngày cuối cùng.\"",
                views = 190
            ),
            Post(
                id = 5,
                username = "dangvanh",
                avatarUrl = "",
                time = "6 giờ trước",
                text = "Một ngày cuối tuần thư giãn",
                imageUrls = listOf(),
                likes = 110,
                comments = 7,
                author = "Đặng Văn H",
                content = "Dạo quanh hồ Gươm, uống cafe, và đọc sách. Tuyệt vời!",
                views = 320
            ),
        )
    }
}