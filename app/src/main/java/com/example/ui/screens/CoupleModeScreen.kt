package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.BucketListItemEntity
import com.example.data.db.LoveReasonEntity
import com.example.data.db.MemoryEntity
import com.example.data.model.AstronomyCapsule
import com.example.ui.components.AudioSynthesizer
import com.example.ui.components.BackgroundSkyCanvas
import com.example.ui.theme.*

@Composable
fun CoupleModeScreen(
    daysTogether: Long,
    daysAsCouple: Long,
    memories: List<MemoryEntity>,
    bucketList: List<BucketListItemEntity>,
    loveReasons: List<LoveReasonEntity>,
    astronomyCapsule: AstronomyCapsule,
    onAddMemory: (String, String, String) -> Unit,
    onAddBucketItem: (String, String) -> Unit,
    onToggleBucket: (Long, Boolean) -> Unit,
    audioSynth: AudioSynthesizer
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0: Início/Counters, 1: Cápsula, 2: Memórias, 3: Sonhos, 4: Razões
    var showAddMemoryDialog by remember { mutableStateOf(false) }
    var showAddBucketDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        BackgroundSkyCanvas(showConstellation = true)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            // Top Header Banner
            Surface(
                color = CelestialNavy.copy(alpha = 0.9f),
                border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Favorite, contentDescription = null, tint = RoseGold, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Nós. • Duda & Paulo",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Surface(
                        color = StarlightPurple,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Modo Namorados ✨",
                            color = GoldStar,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Tab Navigation Bar
            ScrollableTabRow(
                selectedTabIndex = activeTab,
                containerColor = SpaceDark.copy(alpha = 0.8f),
                contentColor = RoseGold,
                edgePadding = 12.dp,
                divider = {}
            ) {
                listOf("Início", "Cápsula", "Diário", "Sonhos", "100 Razões").forEachIndexed { index, title ->
                    Tab(
                        selected = activeTab == index,
                        onClick = {
                            audioSynth.playClickSound()
                            activeTab = index
                        },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (activeTab == index) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }

            // Tab Content
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
            ) {
                when (activeTab) {
                    0 -> CoupleHomeTab(daysTogether = daysTogether, daysAsCouple = daysAsCouple)
                    1 -> CapsuleTab(astronomyCapsule = astronomyCapsule)
                    2 -> MemoriesTab(
                        memories = memories,
                        onOpenAddDialog = { showAddMemoryDialog = true },
                        audioSynth = audioSynth
                    )
                    3 -> BucketListTab(
                        bucketList = bucketList,
                        onToggle = onToggleBucket,
                        onOpenAddDialog = { showAddBucketDialog = true },
                        audioSynth = audioSynth
                    )
                    else -> LoveReasonsTab(reasons = loveReasons, audioSynth = audioSynth)
                }
            }
        }
    }

    // Dialogs
    if (showAddMemoryDialog) {
        AddMemoryDialog(
            onDismiss = { showAddMemoryDialog = false },
            onConfirm = { title, desc, dateText ->
                onAddMemory(title, desc, dateText)
                showAddMemoryDialog = false
            }
        )
    }

    if (showAddBucketDialog) {
        AddBucketDialog(
            onDismiss = { showAddBucketDialog = false },
            onConfirm = { title, cat ->
                onAddBucketItem(title, cat)
                showAddBucketDialog = false
            }
        )
    }
}

@Composable
fun CoupleHomeTab(daysTogether: Long, daysAsCouple: Long) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, RoseGold.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(imageVector = Icons.Default.Favorite, contentDescription = null, tint = RoseGold, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Dias Como Namorados",
                        color = LavenderStardust,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "$daysAsCouple",
                        color = RoseGold,
                        fontSize = 54.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Oficialmente juntos para sempre!",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = StarlightPurple.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldStar.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = GoldStar, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "História Completa",
                            color = GoldStar,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Hoje fazem $daysTogether dias desde que nossa história começou em Tubarão SC (24/06/2026).",
                        color = Color.White,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun CapsuleTab(astronomyCapsule: AstronomyCapsule) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldStar.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Nightlight, contentDescription = null, tint = GoldStar, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Cápsula do Tempo • Tubarão SC",
                            color = GoldStar,
                            fontSize = 18.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "📅 Data: ${astronomyCapsule.dateText}", color = Color.White, fontSize = 14.sp)
                    Text(text = "📍 Local: ${astronomyCapsule.location}", color = LavenderStardust, fontSize = 13.sp)
                    Text(text = "🌐 Coordenadas: ${astronomyCapsule.coordinates}", color = LavenderStardust, fontSize = 13.sp)
                    Text(text = "🌡️ Clima: ${astronomyCapsule.weather}", color = LavenderStardust, fontSize = 13.sp)
                    Text(text = "🌕 Fase da Lua: ${astronomyCapsule.moonPhase}", color = LavenderStardust, fontSize = 13.sp)

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = GlassBorder)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Constelações Visíveis:",
                        color = GoldGlow,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    astronomyCapsule.visibleConstellations.forEach { constellation ->
                        Text(text = "• $constellation", color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(top = 2.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = astronomyCapsule.message,
                        color = LavenderStardust,
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }
        }
    }
}

@Composable
fun MemoriesTab(
    memories: List<MemoryEntity>,
    onOpenAddDialog: () -> Unit,
    audioSynth: AudioSynthesizer
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Galeria de Memórias",
                color = Color.White,
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    audioSynth.playClickSound()
                    onOpenAddDialog()
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoseGold, contentColor = SpaceDark),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Nova Memória", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(memories) { memory ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.85f)),
                    shape = RoundedCornerShape(18.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = memory.dateText, color = GoldStar, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(text = memory.title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = memory.description, color = LavenderStardust, fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun BucketListTab(
    bucketList: List<BucketListItemEntity>,
    onToggle: (Long, Boolean) -> Unit,
    onOpenAddDialog: () -> Unit,
    audioSynth: AudioSynthesizer
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Nossos Sonhos Juntos",
                color = Color.White,
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    audioSynth.playClickSound()
                    onOpenAddDialog()
                },
                colors = ButtonDefaults.buttonColors(containerColor = GoldStar, contentColor = SpaceDark),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Novo Sonho", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(bucketList) { item ->
                Surface(
                    onClick = {
                        audioSynth.playClickSound()
                        onToggle(item.id, item.isCompleted)
                    },
                    color = CelestialNavy.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (item.isCompleted) RoseGold else GlassBorder
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (item.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (item.isCompleted) RoseGold else LavenderStardust,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = item.title,
                                color = if (item.isCompleted) LavenderStardust else Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                            Text(text = item.category, color = GoldStar, fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LoveReasonsTab(reasons: List<LoveReasonEntity>, audioSynth: AudioSynthesizer) {
    var currentIndex by remember { mutableIntStateOf(0) }
    val currentReason = reasons.getOrNull(currentIndex) ?: reasons.firstOrNull()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Razões Pelas Quais Te Amo",
            color = Color.White,
            fontSize = 22.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        currentReason?.let { reason ->
            Card(
                colors = CardDefaults.cardColors(containerColor = StarlightPurple.copy(alpha = 0.95f)),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, RoseGold),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Razão #${reason.number}",
                        color = GoldStar,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "\"${reason.reason}\"",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        lineHeight = 26.sp
                    )
                }
            }
        }

        Button(
            onClick = {
                audioSynth.playClickSound()
                currentIndex = (currentIndex + 1) % reasons.size
            },
            colors = ButtonDefaults.buttonColors(containerColor = RoseGold, contentColor = SpaceDark),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Ver Outra Razão ✨",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
fun AddMemoryDialog(onDismiss: () -> Unit, onConfirm: (String, String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf("Hoje") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Nova Memória", color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título") }
                )
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Descrição") }
                )
                OutlinedTextField(
                    value = dateText,
                    onValueChange = { dateText = it },
                    label = { Text("Data (ex: 15/08/2026)") }
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isNotBlank() && desc.isNotBlank()) {
                    onConfirm(title, desc, dateText)
                }
            }) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
        containerColor = CelestialNavy
    )
}

@Composable
fun AddBucketDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var cat by remember { mutableStateOf("Viagem") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Novo Sonho", color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Descrição do Sonho") }
                )
                OutlinedTextField(
                    value = cat,
                    onValueChange = { cat = it },
                    label = { Text("Categoria (ex: Viagem, Romance)") }
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isNotBlank()) {
                    onConfirm(title, cat)
                }
            }) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
        containerColor = CelestialNavy
    )
}
