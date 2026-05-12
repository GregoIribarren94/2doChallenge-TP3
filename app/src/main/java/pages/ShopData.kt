package pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.a2do_challenge.R

data class ShopItem(
    val id: Int,
    val title: String,
    val price: String,
    val description: String,
    val imageRes: Int
)

val sampleItems = listOf(
    ShopItem(1, "Leather boots",   "27,5 $", "Great warm shoes from the artificial leather. You can buy this model only in our shop", R.drawable.boots),
    ShopItem(2, "Sneakers Pro",    "45,0 $", "Lightweight and comfortable sneakers perfect for everyday use and sports activities.",   R.drawable.boots),
    ShopItem(3, "Classic Loafers", "38,9 $", "Elegant loafers crafted from premium materials, ideal for formal and casual occasions.", R.drawable.boots),
    ShopItem(4, "Running Shoes",   "59,9 $", "High-performance running shoes with advanced cushioning technology for maximum comfort.", R.drawable.boots)
)

data class DrawerItem(
    val label: String,
    val icon: ImageVector,
    val badge: String? = null,
    val route: String
)

val allDrawerItems = listOf(
    DrawerItem("Shop list",  Icons.Default.ShoppingCart, route = "shop_list"),
    DrawerItem("Favourites", Icons.Default.Favorite, badge = "3", route = "favourites"),
    DrawerItem("Profile",    Icons.Default.Person,   route = "profile"),
    DrawerItem("Settings",   Icons.Default.Settings, route = "settings")
)

data class FavoriteItem(
    val id: Int,
    val title: String,
    val price: String,
    val imageRes: Int
)

val favoriteItems = listOf(
    FavoriteItem(1, "Leather boots", "27,5 $", R.drawable.boots),
    FavoriteItem(2, "Leather boots", "27,5 $", R.drawable.boots),
    FavoriteItem(3, "Leather boots", "27,5 $", R.drawable.boots)
)