package componentes

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a2do_challenge.ui.theme.*

@Composable
fun SizeItem(size: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        onClick        = onClick,
        shape          = RoundedCornerShape(8.dp),
        colors         = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) PurpleAccent else Color.White,
            contentColor   = if (isSelected) Color.White  else Color.Black
        ),
        modifier       = Modifier.size(52.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(text = size, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}