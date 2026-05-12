package pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import componentes.BottomBar
import com.example.a2do_challenge.ui.theme.*
import componentes.SizeItem



val availableSizes = listOf("36", "37", "38", "39", "40", "41", "42")

@Composable
fun ProductDetailScreen(
    productTitle: String = "Leather boots",
    onBack: () -> Unit = {},
    onBuy:  () -> Unit = {}
) {
    var selectedSize by remember { mutableStateOf("") }
    var count        by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text       = "Select size",
            fontSize   = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier   = Modifier.align(Alignment.CenterHorizontally)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier              = Modifier.fillMaxWidth()
        ) {
            items(availableSizes) { size ->
                SizeItem(
                    size       = size,
                    isSelected = size == selectedSize,
                    onClick    = { selectedSize = size }
                )
            }
        }

        TextButton(onClick = {}) {
            Text("Count of product", color = BrownAccent, fontSize = 14.sp)
        }

        OutlinedTextField(
            value         = count,
            onValueChange = { count = it },
            label         = { Text("Label") },
            modifier      = Modifier.fillMaxWidth(),
            shape         = RoundedCornerShape(8.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick  = onBack,
                shape    = RoundedCornerShape(50),
                modifier = Modifier.weight(1f)
            ) {
                Text("Back")
            }
            Button(
                onClick  = onBuy,
                shape    = RoundedCornerShape(50),
                colors   = ButtonDefaults.buttonColors(containerColor = BrownAccent),
                modifier = Modifier.weight(1f)
            ) {
                Text("Buy", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProductDetailScreenPreview() {
    ProductDetailScreen()
}