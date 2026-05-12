package pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import componentes.ShopItemCard

@Composable
fun ShopListContent(onNavigate: (String) -> Unit = {}) {
    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(items = sampleItems, key = { it.id }) { item ->
            ShopItemCard(
                item             = item,
                onFavouriteClick = { onNavigate("favourites") },
                onBuyClick       = { onNavigate("product_detail/${item.title}") }
            )
        }
    }
}