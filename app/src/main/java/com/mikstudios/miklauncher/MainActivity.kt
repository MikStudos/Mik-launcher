package com.mikstudios.miklauncher

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090514)
private val Panel = Color(0xFF17102B)
private val Purple = Color(0xFF9B35FF)
private val Lilac = Color(0xFFD4A5FF)
private val Muted = Color(0xFFAA9BBF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Purple, secondary = Lilac, background = Night, surface = Panel
            )) {
                MikLauncherApp(
                    onPlay = {
                        Toast.makeText(this, "Интерфейс готов. Для запуска Java Edition ещё нужен игровой runtime.", Toast.LENGTH_LONG).show()
                    }
                )
            }
        }
    }
}

@Composable
private fun MikLauncherApp(onPlay: () -> Unit) {
    val context = LocalContext.current
    var nickname by remember { mutableStateOf("Player") }
    var version by remember { mutableStateOf("1.21.11") }
    var loader by remember { mutableStateOf("Vanilla") }
    var ram by remember { mutableStateOf("3 GB") }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showVersions by remember { mutableStateOf(false) }
    var showRam by remember { mutableStateOf(false) }
    var showCreateBuild by remember { mutableStateOf(false) }
    var buildName by remember { mutableStateOf("") }
    var buildVersion by remember { mutableStateOf("1.21.11") }
    var buildLoader by remember { mutableStateOf("Fabric") }
    var builds by remember { mutableStateOf(listOf("Чистая игра|1.21.11|Vanilla")) }

    if (selectedTab != 0) {
        MikLauncherSection(
            selectedTab = selectedTab,
            builds = builds,
            onSelectTab = { selectedTab = it },
            onCreateBuild = { selectedTab = 0; showCreateBuild = true }
        )
        return
    }

    Box(
        Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF18072D), Night, Color(0xFF100821)))
        )
    ) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)
        ) {
            Row(
                Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("MIK", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                    Text("LAUNCHER  •  JAVA EDITION", color = Lilac, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Surface(color = Panel, shape = RoundedCornerShape(14.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Purple.copy(alpha = .55f))) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CloudOff, null, tint = Lilac, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("ОФЛАЙН", color = Lilac, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Box(
                Modifier.fillMaxWidth().height(150.dp)
                    .background(Brush.linearGradient(listOf(Color(0xFF4A1680), Color(0xFF1A0D35), Color(0xFF090514))), RoundedCornerShape(22.dp))
                    .border(1.dp, Purple.copy(alpha = .65f), RoundedCornerShape(22.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("✦  ◆  ✦", color = Lilac, fontSize = 24.sp)
                    Text("ТВОЙ МИР.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text("ТВОИ ПРАВИЛА.", color = Lilac, fontSize = 18.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("Minecraft Java на Android", color = Muted, fontSize = 12.sp)
                }
            }

            Spacer(Modifier.height(16.dp))
            SectionTitle("ПРОФИЛЬ")
            CardPanel {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xFF32145A), shape = RoundedCornerShape(15.dp), modifier = Modifier.size(54.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, null, tint = Lilac, modifier = Modifier.size(32.dp))
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Офлайн-аккаунт", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Вход без Microsoft", color = Muted, fontSize = 12.sp)
                    }
                    Text("ЛОКАЛЬНО", color = Color(0xFF8EE6B0), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = nickname, onValueChange = { nickname = it.take(16) },
                    label = { Text("Игровой ник") }, singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Purple, unfocusedBorderColor = Color(0xFF493365),
                        focusedLabelColor = Lilac, unfocusedLabelColor = Muted,
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White
                    )
                )
            }

            Spacer(Modifier.height(16.dp))
            SectionTitle("НАСТРОЙКИ ИГРЫ")
            CardPanel {
                Text("Версия Minecraft", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(7.dp))
                Box {
                    SelectRow(version, Icons.Default.Extension) { showVersions = true }
                    DropdownMenu(expanded = showVersions, onDismissRequest = { showVersions = false }) {
                        listOf("1.21.11", "1.21.4", "1.20.1", "1.19.4", "1.16.5").forEach {
                            DropdownMenuItem(text = { Text(it) }, onClick = { version = it; showVersions = false })
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text("Загрузчик", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(7.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    listOf("Vanilla", "Fabric", "Forge").forEach { item ->
                        val active = loader == item
                        Surface(
                            modifier = Modifier.weight(1f).clickable { loader = item },
                            color = if (active) Color(0xFF54218B) else Color(0xFF100A1D),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, if (active) Purple else Color(0xFF3B2A54))
                        ) {
                            Text(item, modifier = Modifier.padding(vertical = 12.dp), color = if (active) Color.White else Muted, textAlign = TextAlign.Center, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text("Оперативная память", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(7.dp))
                Box {
                    SelectRow(ram, Icons.Default.Memory) { showRam = true }
                    DropdownMenu(expanded = showRam, onDismissRequest = { showRam = false }) {
                        listOf("1 GB", "2 GB", "3 GB", "4 GB", "5 GB").forEach {
                            DropdownMenuItem(text = { Text(it) }, onClick = { ram = it; showRam = false })
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            SectionTitle("МОИ СБОРКИ")
            CardPanel {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Свои игровые профили", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Разные версии, загрузчики и наборы модов", color = Muted, fontSize = 11.sp)
                    }
                    Icon(Icons.Default.Inventory2, null, tint = Lilac, modifier = Modifier.size(26.dp))
                }
                Spacer(Modifier.height(12.dp))
                builds.forEach { entry ->
                    val parts = entry.split("|")
                    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp).background(Color(0xFF100A1D), RoundedCornerShape(11.dp)).padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Folder, null, tint = Lilac)
                        Spacer(Modifier.width(9.dp))
                        Column(Modifier.weight(1f)) {
                            Text(parts.getOrElse(0) { "Сборка" }, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("${parts.getOrElse(1) { "" }} • ${parts.getOrElse(2) { "" }}", color = Muted, fontSize = 10.sp)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = { showCreateBuild = true }, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(13.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Purple), colors = ButtonDefaults.outlinedButtonColors(contentColor = Lilac)) {
                    Icon(Icons.Default.Add, null)
                    Spacer(Modifier.width(7.dp))
                    Text("СОЗДАТЬ СБОРКУ", fontWeight = FontWeight.Bold)
                }
            }
            if (showCreateBuild) {
                AlertDialog(
                    onDismissRequest = { showCreateBuild = false },
                    containerColor = Panel,
                    title = { Text("Новая сборка", color = Color.White, fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(value = buildName, onValueChange = { buildName = it.take(32) }, label = { Text("Название сборки") }, singleLine = true)
                            Text("Версия: $buildVersion", color = Muted, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                listOf("1.21.11", "1.21.4", "1.20.1", "1.19.4", "1.16.5").forEach { v ->
                                    FilterChip(selected = buildVersion == v, onClick = { buildVersion = v }, label = { Text(v, fontSize = 9.sp) })
                                }
                            }
                            Text("Загрузчик", color = Muted, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                listOf("Vanilla", "Fabric", "Forge", "NeoForge").forEach { l ->
                                    FilterChip(selected = buildLoader == l, onClick = { buildLoader = l }, label = { Text(l, fontSize = 9.sp) })
                                }
                            }
                            Text("Моды можно будет добавить в профиль после создания.", color = Muted, fontSize = 10.sp)
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            if (buildName.isNotBlank()) {
                                builds = builds + "${buildName.trim()}|$buildVersion|$buildLoader"
                                buildName = ""
                                showCreateBuild = false
                                Toast.makeText(context, "Сборка создана", Toast.LENGTH_SHORT).show()
                            }
                        }) { Text("Создать", color = Lilac) }
                    },
                    dismissButton = { TextButton(onClick = { showCreateBuild = false }) { Text("Отмена", color = Muted) } }
                )
            }
            Spacer(Modifier.height(22.dp))
            Button(
                onClick = onPlay, modifier = Modifier.fillMaxWidth().height(62.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Purple),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(30.dp))
                Spacer(Modifier.width(8.dp))
                Text("ИГРАТЬ", fontSize = 19.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            }
            Text("Офлайн-профиль • $nickname • $version • $loader • $ram", color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 9.dp))
            Spacer(Modifier.height(20.dp))
            NavigationBar(containerColor = Color(0xFF100A1D), modifier = Modifier.padding(bottom = 16.dp), tonalElevation = 0.dp) {
                val items = listOf("Главная" to Icons.Default.Home, "Сборки" to Icons.Default.Inventory2, "Моды" to Icons.Default.Extension, "Настройки" to Icons.Default.Settings)
                items.forEachIndexed { index, pair ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(pair.second, null) },
                        label = { Text(pair.first, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Lilac, selectedTextColor = Lilac, indicatorColor = Color(0xFF3A185E), unselectedIconColor = Muted, unselectedTextColor = Muted)
                    )
                }
            }
        }
    }
}

@Composable
private fun MikLauncherSection(
    selectedTab: Int,
    builds: List<String>,
    onSelectTab: (Int) -> Unit,
    onCreateBuild: () -> Unit
) {
    val titles = listOf("Главная", "Сборки", "Моды", "Настройки")
    val descriptions = listOf(
        "Главный экран лаунчера",
        "Твои игровые профили",
        "Управление модами",
        "Параметры лаунчера"
    )
    Box(
        Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF18072D), Night, Color(0xFF100821)))
        )
    ) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)
        ) {
            Text("MIK", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
            Text("LAUNCHER  •  ${titles[selectedTab].uppercase()}", color = Lilac, fontSize = 11.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(24.dp))
            Text(titles[selectedTab], color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text(descriptions[selectedTab], color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(18.dp))
            when (selectedTab) {
                1 -> {
                    builds.forEach { entry ->
                        val parts = entry.split("|")
                        CardPanel {
                            Text(parts.getOrElse(0) { "Сборка" }, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("${parts.getOrElse(1) { "" }} • ${parts.getOrElse(2) { "" }}", color = Muted, fontSize = 12.sp)
                        }
                        Spacer(Modifier.height(10.dp))
                    }
                    OutlinedButton(onClick = onCreateBuild, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.Add, null)
                        Spacer(Modifier.width(6.dp))
                        Text("СОЗДАТЬ СБОРКУ")
                    }
                }
                2 -> CardPanel {
                    Text("Моды появятся здесь", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Сначала выбери или создай сборку. Поддержка установки модов ещё разрабатывается.", color = Muted, fontSize = 12.sp)
                }
                3 -> CardPanel {
                    Text("Настройки лаунчера", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Настройки Java Runtime, памяти и загрузок будут добавлены при подключении игрового движка.", color = Muted, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(24.dp))
            NavigationBar(containerColor = Color(0xFF100A1D), tonalElevation = 0.dp) {
                val icons = listOf(Icons.Default.Home, Icons.Default.Inventory2, Icons.Default.Extension, Icons.Default.Settings)
                titles.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { onSelectTab(index) },
                        icon = { Icon(icons[index], null) },
                        label = { Text(title, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Lilac, selectedTextColor = Lilac,
                            indicatorColor = Color(0xFF3A185E),
                            unselectedIconColor = Muted, unselectedTextColor = Muted
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, color = Lilac, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, modifier = Modifier.padding(bottom = 9.dp, start = 3.dp))
}

@Composable
private fun CardPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().background(Panel.copy(alpha = .96f), RoundedCornerShape(18.dp))
            .border(1.dp, Color(0xFF56347B), RoundedCornerShape(18.dp)).padding(15.dp),
        content = content
    )
}

@Composable
private fun SelectRow(value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFF100A1D), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFF493365), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Lilac, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(10.dp))
        Text(value, color = Color.White, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
        Icon(Icons.Default.ExpandMore, null, tint = Lilac)
    }
}

@Composable
private fun SmallFeature(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, modifier: Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(16.dp)).border(1.dp, Color(0xFF493365), RoundedCornerShape(16.dp)).padding(14.dp)) {
        Icon(icon, null, tint = Lilac, modifier = Modifier.size(23.dp))
        Spacer(Modifier.height(8.dp))
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 10.sp)
    }
}
