package pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import componentes.SettingsArrowItem
import componentes.SettingsToggleItem
import com.example.a2do_challenge.ui.theme.*

sealed class SettingItem {
    data class Arrow(val label: String)                   : SettingItem()
    data class Toggle(val label: String, val key: String) : SettingItem()
}

data class SettingsSection(val title: String, val items: List<SettingItem>)

val settingsSections = listOf(
    SettingsSection(
        title = "Account Settings",
        items = listOf(
            SettingItem.Arrow("Edit profile"),
            SettingItem.Arrow("Change password"),
            SettingItem.Toggle("Push notifications", "push"),
            SettingItem.Toggle("Dark mode", "dark")
        )
    ),
    SettingsSection(
        title = "More",
        items = listOf(
            SettingItem.Arrow("About us"),
            SettingItem.Arrow("Privacy policy"),
            SettingItem.Arrow("Terms and conditions")
        )
    )
)

@Composable
fun SettingsScreen() {
    var toggleStates by remember { mutableStateOf(mapOf("push" to true, "dark" to true)) }

    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        settingsSections.forEach { section ->
            item {
                Text(
                    text     = section.title,
                    fontSize = 12.sp,
                    color    = SectionText,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }
            item {
                Card(
                    modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape     = RoundedCornerShape(12.dp),
                    colors    = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    section.items.forEachIndexed { index, settingItem ->
                        when (settingItem) {
                            is SettingItem.Arrow  -> SettingsArrowItem(label = settingItem.label)
                            is SettingItem.Toggle -> SettingsToggleItem(
                                label    = settingItem.label,
                                checked  = toggleStates[settingItem.key] ?: false,
                                onToggle = { value ->
                                    toggleStates = toggleStates.toMutableMap().apply {
                                        put(settingItem.key, value)
                                    }
                                }
                            )
                        }
                        if (index < section.items.size - 1) {
                            HorizontalDivider(
                                color     = DividerColor,
                                thickness = 0.5.dp,
                                modifier  = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}