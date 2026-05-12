package componentes



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import com.example.a2do_challenge.ui.theme.*


@Composable
fun BottomBar() {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            selected = true,
            onClick  = { },
            icon = {
                Box(
                    modifier         = Modifier.size(36.dp).clip(CircleShape).background(PurpleAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Product", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            },
            label  = { Text("Product", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(selectedTextColor = Color.Black, indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            selected = false,
            onClick  = { },
            icon     = { Icon(Icons.Default.Search,       contentDescription = "Search",  tint = Color.Gray) },
            label    = { Text("Search",  fontSize = 10.sp, color = Color.Gray) },
            colors   = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            selected = false,
            onClick  = { },
            icon     = { Icon(Icons.Default.ShoppingCart, contentDescription = "Cart",    tint = Color.Gray) },
            label    = { Text("Cart",    fontSize = 10.sp, color = Color.Gray) },
            colors   = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            selected = false,
            onClick  = { },
            icon     = { Icon(Icons.Default.Person,       contentDescription = "Profile", tint = Color.Gray) },
            label    = { Text("Profile", fontSize = 10.sp, color = Color.Gray) },
            colors   = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
    }
}