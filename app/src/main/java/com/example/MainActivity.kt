package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: MainViewModel = viewModel()
                val currentScreen = viewModel.currentScreen

                BackHandler(enabled = currentScreen != "home") {
                    if (currentScreen == "detail") {
                        viewModel.navigateTo("home")
                    } else {
                        viewModel.navigateTo("home")
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        if (currentScreen != "detail") {
                            MayyuTubeTopBar(
                                onSearchClick = { viewModel.navigateTo("home") },
                                onNotificationsClick = { /* Notifications */ },
                                onProfileClick = { viewModel.navigateTo("library") }
                            )
                        }
                    },
                    bottomBar = {
                        if (currentScreen != "detail") {
                            MayyuTubeBottomBar(
                                currentScreen = currentScreen,
                                onTabSelected = { screen -> viewModel.navigateTo(screen) }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (currentScreen) {
                            "home" -> HomeScreen(viewModel)
                            "shorts" -> ShortsScreen(viewModel)
                            "upload" -> UploadScreen(viewModel)
                            "subscriptions" -> SubscriptionsScreen(viewModel)
                            "library" -> LibraryScreen(viewModel)
                            "detail" -> VideoDetailScreen(viewModel)
                            else -> HomeScreen(viewModel)
                        }
                    }
                }
            }
        }
    }
}

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem("home", "Home", Icons.Default.Home)
    object Shorts : BottomNavItem("shorts", "Shorts", Icons.Default.PlayCircle)
    object Upload : BottomNavItem("upload", "Create", Icons.Default.AddCircle)
    object Subscriptions : BottomNavItem("subscriptions", "Subs", Icons.Default.Subscriptions)
    object Library : BottomNavItem("library", "You", Icons.Default.VideoLibrary)
}

@Composable
fun MayyuTubeBottomBar(
    currentScreen: String,
    onTabSelected: (String) -> Unit
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Shorts,
        BottomNavItem.Upload,
        BottomNavItem.Subscriptions,
        BottomNavItem.Library
    )

    NavigationBar(
        modifier = Modifier.navigationBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        items.forEach { item ->
            val selected = currentScreen == item.route
            NavigationBarItem(
                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = selected,
                onClick = { onTabSelected(item.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
