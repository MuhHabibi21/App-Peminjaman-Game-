package com.rentopia.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rentopia.app.ui.admin.AdminDashboardScreen
import com.rentopia.app.ui.admin.AdminPeminjamanScreen
import com.rentopia.app.ui.admin.AdminProdukScreen
import com.rentopia.app.ui.admin.ProdukFormScreen
import com.rentopia.app.ui.auth.LoginScreen
import com.rentopia.app.ui.auth.RegisterScreen
import com.rentopia.app.ui.pembeli.CartScreen
import com.rentopia.app.ui.pembeli.KatalogScreen
import com.rentopia.app.ui.pembeli.PeminjamanSayaScreen
import com.rentopia.app.ui.theme.GlassBg
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red400
import com.rentopia.app.ui.theme.Secondary
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.TextWhite
import com.rentopia.app.ui.viewmodel.AuthViewModel
import com.rentopia.app.ui.viewmodel.BuyerViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object AdminDashboard : Screen("admin_dashboard")
    object AdminProduk : Screen("admin_produk")
    object AdminProdukForm : Screen("admin_produk_form")
    object AdminPeminjaman : Screen("admin_peminjaman")
    object Katalog : Screen("katalog")
    object Cart : Screen("cart")
    object PeminjamanSaya : Screen("peminjaman_saya")
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTextApi::class)
@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    buyerViewModel: BuyerViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    val currentRole by authViewModel.currentUserRole.collectAsState(initial = null)
    val currentUserId by authViewModel.currentUserId.collectAsState(initial = null)
    val cartItemCount by buyerViewModel.cartItemCount.collectAsState()

    LaunchedEffect(currentUserId) {
        currentUserId?.let {
            buyerViewModel.observeCartItemCount(it)
        }
    }

    val isAuthScreen = currentRoute == Screen.Login.route || currentRoute == Screen.Register.route

    Scaffold(
        topBar = {
            if (!isAuthScreen) {
                TopAppBar(
                    title = {
                        Text(
                            text = "🎮 Rentopia",
                            fontWeight = FontWeight.Bold,
                            style = TextStyle(
                                brush = Brush.horizontalGradient(listOf(Primary, Secondary))
                            )
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = GlassBg,
                        titleContentColor = TextWhite
                    ),
                    actions = {
                        IconButton(onClick = { 
                            authViewModel.logout()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0)
                            }
                        }) {
                            Icon(Icons.Filled.ExitToApp, contentDescription = "Logout", tint = Red400)
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (!isAuthScreen && currentRole != null) {
                NavigationBar(
                    containerColor = Slate900,
                    contentColor = TextWhite
                ) {
                    if (currentRole == "admin") {
                        NavigationBarItem(
                            icon = { Icon(Icons.Filled.Dashboard, contentDescription = "Dashboard") },
                            label = { Text("Dashboard", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.AdminDashboard.route,
                            onClick = { navController.navigate(Screen.AdminDashboard.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Filled.Inventory, contentDescription = "Produk") },
                            label = { Text("Produk", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.AdminProduk.route || currentRoute == Screen.AdminProdukForm.route,
                            onClick = { navController.navigate(Screen.AdminProduk.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Peminjaman") },
                            label = { Text("Peminjaman", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.AdminPeminjaman.route,
                            onClick = { navController.navigate(Screen.AdminPeminjaman.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                    } else if (currentRole == "pembeli") {
                        NavigationBarItem(
                            icon = { Icon(Icons.Filled.Storefront, contentDescription = "Katalog") },
                            label = { Text("Katalog", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.Katalog.route,
                            onClick = { navController.navigate(Screen.Katalog.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                        NavigationBarItem(
                            icon = { 
                                BadgedBox(badge = { if (cartItemCount > 0) Badge(containerColor = Red400) { Text("$cartItemCount", color = TextWhite) } }) {
                                    Icon(Icons.Filled.ShoppingCart, contentDescription = "Keranjang")
                                }
                            },
                            label = { Text("Keranjang", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.Cart.route,
                            onClick = { navController.navigate(Screen.Cart.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Peminjaman Saya") },
                            label = { Text("Peminjaman", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            selected = currentRoute == Screen.PeminjamanSaya.route,
                            onClick = { navController.navigate(Screen.PeminjamanSaya.route) { launchSingleTop = true } },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Slate800, unselectedIconColor = Color.Gray, unselectedTextColor = Color.Gray)
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Auth Routes
            composable(Screen.Login.route) {
                LoginScreen(
                    viewModel = authViewModel,
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onLoginSuccess = { role ->
                        val dest = if (role == "admin") Screen.AdminDashboard.route else Screen.Katalog.route
                        navController.navigate(dest) { popUpTo(0) }
                    }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    viewModel = authViewModel,
                    onNavigateToLogin = { navController.popBackStack() },
                    onRegisterSuccess = {
                        navController.navigate(Screen.Katalog.route) { popUpTo(0) }
                    }
                )
            }
            
            // Admin Routes
            composable(Screen.AdminDashboard.route) {
                AdminDashboardScreen(onNavigateToProdukForm = { navController.navigate(Screen.AdminProdukForm.route) }, onNavigateToPeminjaman = { navController.navigate(Screen.AdminPeminjaman.route) })
            }
            composable(Screen.AdminProduk.route) {
                AdminProdukScreen(onNavigateToForm = { navController.navigate(Screen.AdminProdukForm.route) })
            }
            composable(Screen.AdminProdukForm.route) {
                ProdukFormScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(Screen.AdminPeminjaman.route) {
                AdminPeminjamanScreen()
            }
            
            // Buyer Routes
            composable(Screen.Katalog.route) {
                KatalogScreen(viewModel = buyerViewModel, userId = currentUserId ?: 0L)
            }
            composable(Screen.Cart.route) {
                CartScreen(
                    viewModel = buyerViewModel, 
                    userId = currentUserId ?: 0L,
                    onNavigateToKatalog = { navController.navigate(Screen.Katalog.route) { launchSingleTop = true } },
                    onCheckoutSuccess = { navController.navigate(Screen.PeminjamanSaya.route) { launchSingleTop = true } }
                )
            }
            composable(Screen.PeminjamanSaya.route) {
                PeminjamanSayaScreen(viewModel = buyerViewModel, userId = currentUserId ?: 0L, onNavigateToKatalog = { navController.navigate(Screen.Katalog.route) { launchSingleTop = true } })
            }
        }
    }
}
