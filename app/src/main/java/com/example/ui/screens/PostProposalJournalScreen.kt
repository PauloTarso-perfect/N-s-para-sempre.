package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.EasterEggEntity
import com.example.data.MemoryEntity
import com.example.ui.components.HeaderBar
import com.example.ui.theme.GoldStarlight
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

@Composable
fun PostProposalJournalScreen(
    partnerName: String,
    startDate: String,
    memories: List<MemoryEntity>,
    easterEggs: List<EasterEggEntity>,
    unlockedCount: Int,
    onAddMemory: (String, String, String, String) -> Unit,
    onDeleteMemory: (Long) -> Unit,
    onBackToChapters: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Timeline, 1: Bucket List, 2: Saudades, 3: Easter Eggs
    var showAddMemoryDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding()
    ) {
        HeaderBar(
            chapterTitle = "PÓS-PEDIDO",
            subtitle = "Nosso Diário",
            showJournalIcon = false
        )

        // Relationship Counter Header Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, PinkAccent.copy(alpha = 0.4f), RoundedCornerShape(24.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1B1428))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "HISTÓRIA DE AMOR DE",
                        style = MaterialTheme.typography.labelSmall,
                        color = IndigoAccent
                    )
                    Text(
                        text = if (partnerName.isBlank()) "Nós Dois" else partnerName,
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 24.sp,
                        color = TextLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Juntos e Construindo o Para Sempre",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                }

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(IndigoAccent, PinkAccent))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Amor",
                        tint = TextLight,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        // Navigation Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.Transparent,
            contentColor = PinkAccent,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                Text("Memórias", modifier = Modifier.padding(12.dp), color = if (selectedTab == 0) PinkAccent else TextMuted)
            }
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                Text("Desejos", modifier = Modifier.padding(12.dp), color = if (selectedTab == 1) PinkAccent else TextMuted)
            }
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }) {
                Text("Saudades", modifier = Modifier.padding(12.dp), color = if (selectedTab == 2) PinkAccent else TextMuted)
            }
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }) {
                Text("Easter Eggs ($unlockedCount/100)", modifier = Modifier.padding(12.dp), color = if (selectedTab == 3) GoldStarlight else TextMuted)
            }
        }

        // Content Body
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (selectedTab) {
                0 -> MemoriesTabContent(
                    memories = memories,
                    onAddClick = { showAddMemoryDialog = true },
                    onDeleteClick = onDeleteMemory
                )
                1 -> BucketListTabContent()
                2 -> MissYouTabContent()
                3 -> EasterEggsTabContent(easterEggs = easterEggs, unlockedCount = unlockedCount)
            }
        }

        TextButton(
            onClick = onBackToChapters,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 8.dp)
        ) {
            Text("← Reviver Capitulos da Experiência", color = IndigoAccent)
        }
    }

    if (showAddMemoryDialog) {
        AddMemoryDialog(
            onDismiss = { showAddMemoryDialog = false },
            onSave = { title, desc, date, cat ->
                onAddMemory(title, desc, date, cat)
                showAddMemoryDialog = false
            }
        )
    }
}

@Composable
fun MemoriesTabContent(
    memories: List<MemoryEntity>,
    onAddClick: () -> Unit,
    onDeleteClick: (Long) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Linha do Tempo das Memórias",
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                color = TextLight
            )
            IconButton(
                onClick = onAddClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(PinkAccent)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = TextLight)
            }
        }

        if (memories.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Nenhuma memória registrada ainda.\nToque no '+' para eternizar o nosso primeiro momento!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextMuted,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(memories, key = { it.id }) { memory ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF141420))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = memory.title,
                                    fontFamily = FontFamily.Serif,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 18.sp,
                                    color = TextLight
                                )
                                IconButton(onClick = { onDeleteClick(memory.id) }) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = TextMuted)
                                }
                            }
                            Text(
                                text = memory.date,
                                style = MaterialTheme.typography.labelSmall,
                                color = IndigoAccent
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = memory.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BucketListTabContent() {
    val defaultBucketList = remember {
        mutableStateListOf(
            "Ver o nascer do sol juntos na praia" to true,
            "Fazer uma viagem internacional a dois" to false,
            "Cozinhar um jantar de 3 pratos juntos" to false,
            "Adoptar ou cuidar de um pet juntos" to false,
            "Maratonar todas as nossas séries favoritas sob o edredom" to true,
            "Ir a um show ao vivo da nossa banda preferida" to false
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Lista de Desejos a Dois (Bucket List)",
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                color = TextLight,
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
        items(defaultBucketList.size) { index ->
            val (title, checked) = defaultBucketList[index]
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { defaultBucketList[index] = title to !checked },
                colors = CardDefaults.cardColors(
                    containerColor = if (checked) Color(0xFF1F122B) else Color(0xFF141420)
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { defaultBucketList[index] = title to it },
                        colors = CheckboxDefaults.colors(checkedColor = PinkAccent)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (checked) TextLight else TextMuted
                    )
                }
            }
        }
    }
}

@Composable
fun MissYouTabContent() {
    val comfortNotes = listOf(
        "Quando Estiver num Dia Difícil" to "Respire fundo. Lembre-se de que nada no mundo consegue apagar a luz que você traz no coração. Eu estou aqui por você sempre.",
        "Quando Sentir Minha Falta" to "Feche os olhos por três segundos. Aquele quentinho no peito é o meu abraço cruzando qualquer distância.",
        "Para um Sorriso Instantâneo" to "Você lembra daquela risada desajeitada na sala? Nós fomos feitos para ser felizes juntos!"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Quando Sentir Saudades...",
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                color = TextLight,
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }

        items(comfortNotes) { (title, desc) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, IndigoAccent.copy(alpha = 0.3f), RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF121424))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.FavoriteBorder, contentDescription = "Icon", tint = PinkAccent)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = title, fontFamily = FontFamily.Serif, fontStyle = FontStyle.Italic, fontSize = 18.sp, color = TextLight)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = desc, style = MaterialTheme.typography.bodyLarge, color = TextMuted)
                }
            }
        }
    }
}

@Composable
fun EasterEggsTabContent(
    easterEggs: List<EasterEggEntity>,
    unlockedCount: Int
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text(
                    text = "Guia dos 100 Easter Eggs & Segredos",
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 20.sp,
                    color = GoldStarlight
                )
                Text(
                    text = "Desbloqueados: $unlockedCount de 100 segredos cósmicos",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted
                )
            }
        }

        items(easterEggs, key = { it.id }) { egg ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        1.dp,
                        if (egg.unlocked) GoldStarlight.copy(alpha = 0.4f) else Color.White.copy(alpha = 0.08f),
                        RoundedCornerShape(16.dp)
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = if (egg.unlocked) Color(0xFF1A1A26) else Color(0xFF101018)
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (egg.unlocked) Icons.Default.Star else Icons.Default.Lock,
                        contentDescription = "Egg",
                        tint = if (egg.unlocked) GoldStarlight else TextMuted
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = if (egg.unlocked) egg.title else "Segredo Oculto (${egg.category})",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextLight
                            )
                            Text(
                                text = egg.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = IndigoAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (egg.unlocked) egg.description else "Dica: ${egg.hint}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AddMemoryDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("Hoje") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Adicionar Nova Memória",
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                color = TextLight
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título do Momento") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PinkAccent, focusedTextColor = TextLight, unfocusedTextColor = TextLight)
                )
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Descrição / O que aconteceu") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PinkAccent, focusedTextColor = TextLight, unfocusedTextColor = TextLight)
                )
                OutlinedTextField(
                    value = date,
                    onValueChange = { date = it },
                    label = { Text("Data (ex: 15/08/2026)") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PinkAccent, focusedTextColor = TextLight, unfocusedTextColor = TextLight)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank() && desc.isNotBlank()) {
                        onSave(title, desc, date, "Memória")
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PinkAccent)
            ) {
                Text("Salvar no Diário")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = TextMuted)
            }
        },
        containerColor = Color(0xFF161624),
        shape = RoundedCornerShape(24.dp)
    )
}
