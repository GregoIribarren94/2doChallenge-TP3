package pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.a2do_challenge.ui.theme.*
import componentes.TopBar
import componentes.DrawerItem

fun screenTitle(currentScreen: String, productTitle: String): String = when (currentScreen) {
    "shop_list"      -> "Shop list"
    "favourites"     -> "Favourites"
    "product_detail" -> productTitle
    "profile"        -> "Profile"
    "settings"       -> "Settings"
    else             -> "Shop list"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Layout_Principal(
    currentScreen: String = "shop_list",
    productTitle: String = "",
    onNavigate: (String) -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedDrawer by remember { mutableStateOf("Shop list") }

    LaunchedEffect(currentScreen) {
        selectedDrawer = allDrawerItems.find { it.route == currentScreen }?.label ?: "Shop list"
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = Color.White) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Title", fontSize = 20.sp,
                    color = Color.Black, modifier = Modifier.padding(horizontal = 20.dp))
                Text("Section Header", fontSize = 12.sp, color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp))

                allDrawerItems.forEach { item ->
                    DrawerItem(
                        label      = item.label,
                        icon       = item.icon,
                        badge      = item.badge,
                        isSelected = item.label == selectedDrawer,
                        onClick    = {
                            selectedDrawer = item.label
                            scope.launch { drawerState.close() }
                            onNavigate(item.route)
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    title = screenTitle(currentScreen, productTitle),
                    onMenuClick = {
                        scope.launch {
                            if (drawerState.isClosed) drawerState.open() else drawerState.close()
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                    listOf(
                        Triple("Product", Icons.Default.ShoppingCart, "shop_list"),
                        Triple("Search",  Icons.Default.Search,       ""),
                        Triple("Cart",    Icons.Default.ShoppingCart, ""),
                        Triple("Profile", Icons.Default.Person,       "profile")
                    ).forEach { (label, icon, route) ->
                        val isSelected = currentScreen == route || (label == "Product" && currentScreen == "shop_list")
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { if (route.isNotEmpty()) onNavigate(route) },
                            icon = {
                                if (isSelected) {
                                    Box(
                                        modifier = Modifier.size(36.dp).clip(androidx.compose.foundation.shape.CircleShape).background(BuyBrown),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(18.dp))
                                    }
                                } else {
                                    Icon(icon, contentDescription = label, tint = Color.Gray)
                                }
                            },
                            label = { Text(label, fontSize = 10.sp, color = if (isSelected) Color.Black else Color.Gray) },
                            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
                        )
                    }
                }
            },
            containerColor = ScaffoldBg
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentScreen) {
                    "shop_list"      -> ShopListContent(onNavigate = onNavigate)
                    "favourites"     -> FavouritesContent()
                    "product_detail" -> ProductDetailScreen(
                        productTitle = productTitle,
                        onBack = { onNavigate("shop_list") },
                        onBuy  = { onNavigate("favourites") }
                    )
                    "settings"       -> SettingsScreen()
                    "profile"        -> ProfileScreen()
                    else             -> ShopListContent(onNavigate = onNavigate)
                }
            }
        }
    }
}