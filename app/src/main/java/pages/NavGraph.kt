package pages

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController    = navController,
        startDestination = "shop_list"
    ) {
        composable("shop_list") {
            Layout_Principal(onNavigate = { route -> navController.navigate(route) })
        }
        composable("favourites") {
            Layout_Principal(
                currentScreen = "favourites",
                onNavigate = { route -> navController.navigate(route) })
        }
        composable("settings") {
            Layout_Principal(
                currentScreen = "settings",
                onNavigate = { route -> navController.navigate(route) })
        }
        composable("profile") {
            Layout_Principal(
                currentScreen = "profile",
                onNavigate = { route -> navController.navigate(route) })
        }
        composable(
            route = "product_detail/{title}",
            arguments = listOf(navArgument("title") { type = NavType.StringType })
        ) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            Layout_Principal(
                currentScreen = "product_detail",
                productTitle = title,
                onNavigate = { route -> navController.navigate(route) }
            )
        }
    }
}