package pages


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import componentes.BottomBar
import componentes.ProfileInput
import com.example.a2do_challenge.ui.theme.*
import componentes.ProfileAvatar

// ── Modelo del input ──────────────────────────────────────────────────────────

data class ProfileField(
    val label: String,
    val icon: ImageVector,
    val isPassword: Boolean = false
)

// ── Lista de campos ───────────────────────────────────────────────────────────

val profileFields = listOf(
    ProfileField("E-Mail Address", Icons.Default.Email),
    ProfileField("Phone Number",   Icons.Default.Phone),
    ProfileField("Web Site",       Icons.Default.Settings),
    ProfileField("Password",       Icons.Default.Lock, isPassword = true)
)

// ── Pantalla ──────────────────────────────────────────────────────────────────

@Composable
fun ProfileScreen() {
    val fieldValues = remember { mutableStateListOf("", "", "", "") }

    LazyColumn(
        modifier       = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(vertical = 24.dp)
    ) {
        item {
            ProfileAvatar(name = "Martin", role = "UI UX DESIGN")
        }
        items(profileFields.indices.toList()) { index ->
            ProfileInput(
                label         = profileFields[index].label,
                value         = fieldValues[index],
                onValueChange = { fieldValues[index] = it },
                icon          = profileFields[index].icon,
                isPassword    = profileFields[index].isPassword
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen()
}