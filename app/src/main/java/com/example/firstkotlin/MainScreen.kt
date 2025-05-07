import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.Navigator
import com.example.firstkotlin.App.BottomNavItem
import com.example.firstkotlin.HomeScreen

@Composable
fun MainScreenWithBottomNav() {
    Navigator(HomeScreen) { navigator ->

        val currentTab = BottomNavItem.items.find {
            it.screen::class == navigator.lastItem::class
        } ?: BottomNavItem.Home

        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    BottomNavItem.items.forEach { item ->
                        val isSelected = item == currentTab

                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                if (!isSelected) {
                                    navigator.replace(item.screen)
                                }
                            },
                            icon = {
                                Icon(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    tint = if (isSelected) Color(0xFF0073E6) else Color.Gray
                                )
                            },
                            label = {
                                Text(
                                    text = item.title,
                                    fontSize = 12.sp,
                                    color = if (isSelected) Color(0xFF0073E6) else Color.Gray
                                )
                            },
                            alwaysShowLabel = true,
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                navigator.lastItem.Content()
            }
        }
    }
}
