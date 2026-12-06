package com.yplay.tv.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yplay.tv.NativeHomeScreen

object AppRoutes {
    const val HOME = "home"
    const val PROFILE = "profile"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val HISTORY = "history"
    const val SOURCES = "sources"
    const val DETAIL = "detail/{mediaId}"
    const val PLAYER = "player/{mediaId}"
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(AppRoutes.HOME) {
            NativeHomeScreen()
        }

        composable(AppRoutes.PROFILE) {
            NativePlaceholder("个人中心", navController)
        }

        composable(AppRoutes.SEARCH) {
            NativePlaceholder("搜索", navController)
        }

        composable(AppRoutes.FAVORITES) {
            NativePlaceholder("我的收藏", navController)
        }

        composable(AppRoutes.HISTORY) {
            NativePlaceholder("播放历史", navController)
        }

        composable(AppRoutes.SOURCES) {
            NativePlaceholder("影视源管理", navController)
        }

        composable(AppRoutes.DETAIL) {
            NativePlaceholder("影视详情", navController)
        }

        composable(AppRoutes.PLAYER) {
            NativePlaceholder("原生播放器", navController)
        }
    }
}

@Composable
private fun NativePlaceholder(
    title: String,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontSize = 22.sp)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("返回")
        }
    }
}
