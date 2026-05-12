package pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.colorResource
import com.example.a2do_challenge.R
import com.example.a2do_challenge.ui.theme.*
import componentes.FavouriteItem

@Composable
fun FavouritesContent() {
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            items(favoriteItems) { item ->
                FavouriteItem(
                    id       = item.id,
                    title    = item.title,
                    price    = item.price,
                    imageRes = item.imageRes
                )
            }
        }
        Button(
            onClick = { },
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrownPrimary)
        ) {
            Text("+ Buy", color = Color.White)
        }
    }
}