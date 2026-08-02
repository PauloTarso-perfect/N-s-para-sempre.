package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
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
import com.example.data.db.MemoryEntity
import com.example.ui.components.AudioSynthesizer
import com.example.ui.theme.*

@Composable
fun ChapterTwoScreen(
    memories: List<MemoryEntity>,
    onNextChapter: () -> Unit,
    audioSynth: AudioSynthesizer
) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val currentMemory = memories.getOrNull(selectedIndex) ?: memories.firstOrNull()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    color = GlassWhite10,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        text = "Capítulo II • Memórias",
                        color = RoseGold,
                        fontSize = 13.sp,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "A Nossa Linha do Tempo",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Deslize e toque para reviver cada momento.",
                    color = LavenderStardust,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Timeline Selector Carousel
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(memories) { index, item ->
                    val isSelected = index == selectedIndex
                    Surface(
                        onClick = {
                            audioSynth.playClickSound()
                            selectedIndex = index
                        },
                        color = if (isSelected) RoseGold else StarlightPurple.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) GoldStar else GlassBorder
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Icon(
                                imageVector = when (item.iconName) {
                                    "star" -> Icons.Default.Star
                                    "sparkles" -> Icons.Default.AutoAwesome
                                    else -> Icons.Default.Favorite
                                },
                                contentDescription = null,
                                tint = if (isSelected) SpaceDark else GoldStar,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = item.title,
                                color = if (isSelected) SpaceDark else Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // Memory Card Display
            currentMemory?.let { memory ->
                AnimatedContent(
                    targetState = memory,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(400)) + scaleIn(initialScale = 0.92f) togetherWith
                                fadeOut(animationSpec = tween(200))
                    },
                    label = "memory_card"
                ) { target ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.9f)),
                        shape = RoundedCornerShape(24.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 280.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val drawableId = when (target.imageResName) {
                                "img_hero_night_sky_1785698411123" -> com.example.R.drawable.img_hero_night_sky_1785698411123
                                "img_flower_garden_1785698449837" -> com.example.R.drawable.img_flower_garden_1785698449837
                                "img_time_capsule_1785698462853" -> com.example.R.drawable.img_time_capsule_1785698462853
                                else -> com.example.R.drawable.img_story_beginning_1785698436894
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            ) {
                                Image(
                                    painter = painterResource(id = drawableId),
                                    contentDescription = target.title,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(Color.Transparent, CelestialNavy.copy(alpha = 0.9f))
                                            )
                                        )
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = target.dateText,
                                color = GoldStar,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = target.title,
                                color = Color.White,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = target.description,
                                color = LavenderStardust,
                                fontSize = 14.sp,
                                lineHeight = 22.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Bottom Navigation
            Button(
                onClick = {
                    audioSynth.playClickSound()
                    if (selectedIndex < memories.size - 1) {
                        selectedIndex++
                    } else {
                        onNextChapter()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoseGold, contentColor = SpaceDark),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (selectedIndex < memories.size - 1) "Próxima Memória" else "Ir para as Pequenas Coisas",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}
