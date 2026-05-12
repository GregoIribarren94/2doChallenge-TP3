package componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a2do_challenge.ui.theme.BuyBrown
import com.example.a2do_challenge.ui.theme.PurpleAccent
import pages.ShopItem

@Composable
fun ShopItemCard(
    item: ShopItem,
    onFavouriteClick: () -> Unit = {},
    onBuyClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(2.dp, PurpleAccent, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
    ) {
        Column {
            Image(
                painter            = painterResource(id = item.imageRes),
                contentDescription = item.title,
                modifier           = Modifier.fillMaxWidth().height(220.dp),
                contentScale       = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text(item.title, fontSize = 16.sp, fontWeight = FontWeight.Bold,    color = Color.Black)
                    Text(item.price, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    item.description, fontSize = 13.sp, color = Color.Gray,
                    maxLines = 3, overflow = TextOverflow.Ellipsis, lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick  = onFavouriteClick,
                        modifier = Modifier.weight(1f),
                        shape    = RoundedCornerShape(50),
                        colors   = ButtonDefaults.outlinedButtonColors(contentColor = Color.Black)
                    ) {
                        Text("Add to favourite", fontSize = 12.sp)
                    }
                    Button(
                        onClick = onBuyClick,
                        shape   = RoundedCornerShape(50),
                        colors  = ButtonDefaults.buttonColors(containerColor = BuyBrown)
                    ) {
                        Text("Buy", fontSize = 12.sp, color = Color.White)
                    }
                }
            }
        }
    }
}