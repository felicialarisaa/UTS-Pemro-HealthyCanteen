package com.example.healthycanteen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

object AppRoute {
    const val DASHBOARD = "dashboard"
    const val MENU_LIST = "menu_list"
    const val MENU_FORM = "menu_form?menuId={menuId}"
    const val MENU_DETAIL = "menu_detail/{menuId}"

    fun menuForm(menuId: Int? = null): String {
        return if (menuId == null) {
            "menu_form"
        } else {
            "menu_form?menuId=$menuId"
        }
    }

    fun menuDetail(menuId: Int) = "menu_detail/$menuId"
}

private val PrimaryGreen = Color(0xFF10B981)
private val DarkEmerald = Color(0xFF047857)

@Composable
fun AppNavigation(menuViewModel: MenuViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Determine if bottom bar should be shown on the 3 main screens
    val showBottomBar = currentRoute == AppRoute.DASHBOARD ||
            currentRoute == AppRoute.MENU_LIST ||
            currentRoute == AppRoute.MENU_FORM

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        icon = { Text("🏠", fontSize = 20.sp) },
                        label = { Text("Dashboard", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == AppRoute.DASHBOARD,
                        onClick = {
                            if (currentRoute != AppRoute.DASHBOARD) {
                                navController.navigate(AppRoute.DASHBOARD) {
                                    popUpTo(AppRoute.DASHBOARD) {
                                        inclusive = false
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryGreen,
                            selectedTextColor = DarkEmerald,
                            indicatorColor = Color(0xFFD1FAE5)
                        )
                    )

                    NavigationBarItem(
                        icon = { Text("🍽️", fontSize = 20.sp) },
                        label = { Text("Daftar Menu", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == AppRoute.MENU_LIST,
                        onClick = {
                            if (currentRoute != AppRoute.MENU_LIST) {
                                navController.navigate(AppRoute.MENU_LIST) {
                                    popUpTo(AppRoute.DASHBOARD) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryGreen,
                            selectedTextColor = DarkEmerald,
                            indicatorColor = Color(0xFFD1FAE5)
                        )
                    )

                    NavigationBarItem(
                        icon = { Text("➕", fontSize = 20.sp) },
                        label = { Text("Tambah", fontWeight = FontWeight.Bold) },
                        selected = currentRoute?.startsWith("menu_form") == true,
                        onClick = {
                            if (currentRoute?.startsWith("menu_form") != true) {
                                navController.navigate(AppRoute.menuForm()) {
                                    popUpTo(AppRoute.DASHBOARD) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryGreen,
                            selectedTextColor = DarkEmerald,
                            indicatorColor = Color(0xFFD1FAE5)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.DASHBOARD,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppRoute.DASHBOARD) {
                DashboardScreen(
                    menuViewModel = menuViewModel,
                    onNavigateToMenuList = {
                        navController.navigate(AppRoute.MENU_LIST) {
                            popUpTo(AppRoute.DASHBOARD) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToForm = {
                        navController.navigate(AppRoute.menuForm()) {
                            popUpTo(AppRoute.DASHBOARD) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            composable(AppRoute.MENU_LIST) {
                MenuListScreen(
                    menuViewModel = menuViewModel,
                    onNavigateToForm = {
                        navController.navigate(AppRoute.menuForm()) {
                            popUpTo(AppRoute.DASHBOARD) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToDetail = { id ->
                        navController.navigate(AppRoute.menuDetail(id))
                    }
                )
            }

            composable(
                route = AppRoute.MENU_FORM,
                arguments = listOf(
                    navArgument("menuId") {
                        type = NavType.IntType
                        defaultValue = -1
                    }
                )
            ) { entry ->
                val argument = entry.arguments?.getInt("menuId") ?: -1
                val menuId = argument.takeIf { it != -1 }

                MenuFormScreen(
                    menuViewModel = menuViewModel,
                    menuId = menuId,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = AppRoute.MENU_DETAIL,
                arguments = listOf(
                    navArgument("menuId") {
                        type = NavType.IntType
                    }
                )
            ) { entry ->
                val menuId = entry.arguments?.getInt("menuId") ?: 0

                DetailMenuScreen(
                    menuViewModel= menuViewModel,
                    menuId = menuId,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onNavigateToEdit = { id ->
                        navController.navigate(AppRoute.menuForm(id))
                    }
                )
            }
        }
    }
}
