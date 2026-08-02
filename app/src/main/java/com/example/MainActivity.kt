package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AudioSynthesizer
import com.example.ui.components.BackgroundSkyCanvas
import com.example.ui.screens.*
import com.example.ui.theme.NosTheme

class MainActivity : ComponentActivity() {

    private lateinit var audioSynth: AudioSynthesizer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        audioSynth = AudioSynthesizer(this)

        setContent {
            NosTheme {
                val viewModel: MainViewModel = viewModel()
                val coupleState by viewModel.coupleState.collectAsStateWithLifecycle()
                val memories by viewModel.memories.collectAsStateWithLifecycle()
                val bucketList by viewModel.bucketList.collectAsStateWithLifecycle()
                val loveReasons by viewModel.loveReasons.collectAsStateWithLifecycle()
                val daysTogether by viewModel.daysTogether.collectAsStateWithLifecycle()

                val state = coupleState
                val isAccepted = state?.proposalAccepted == true
                val currentChapter = state?.currentChapter ?: 1
                val daysAsCouple = viewModel.getDaysAsCouple(state?.acceptedTimestamp ?: 0L)

                Box(modifier = Modifier.fillMaxSize()) {
                    if (isAccepted) {
                        CoupleModeScreen(
                            daysTogether = daysTogether,
                            daysAsCouple = daysAsCouple,
                            memories = memories,
                            bucketList = bucketList,
                            loveReasons = loveReasons,
                            astronomyCapsule = viewModel.astronomyCapsule,
                            onAddMemory = { title, desc, date -> viewModel.addMemory(title, desc, date) },
                            onAddBucketItem = { title, cat -> viewModel.addBucketItem(title, cat) },
                            onToggleBucket = { id, comp -> viewModel.toggleBucketCompletion(id, comp) },
                            audioSynth = audioSynth
                        )
                    } else {
                        BackgroundSkyCanvas(showConstellation = currentChapter >= 6)

                        AnimatedContent(
                            targetState = currentChapter,
                            transitionSpec = {
                                fadeIn(animationSpec = tween(500)) togetherWith fadeOut(animationSpec = tween(300))
                            },
                            label = "chapter_transition"
                        ) { chapter ->
                            when (chapter) {
                                1 -> ChapterOneScreen(
                                    onNextChapter = { viewModel.setChapter(2) },
                                    audioSynth = audioSynth
                                )
                                2 -> ChapterTwoScreen(
                                    memories = memories,
                                    onNextChapter = { viewModel.setChapter(3) },
                                    audioSynth = audioSynth
                                )
                                3 -> ChapterThreeScreen(
                                    onNextChapter = { viewModel.setChapter(4) },
                                    audioSynth = audioSynth
                                )
                                4 -> ChapterFourScreen(
                                    onNextChapter = { viewModel.setChapter(5) },
                                    audioSynth = audioSynth
                                )
                                5 -> ChapterFiveScreen(
                                    onNextChapter = { viewModel.setChapter(6) },
                                    audioSynth = audioSynth
                                )
                                else -> ChapterSixScreen(
                                    onAcceptProposal = { viewModel.acceptProposal() },
                                    audioSynth = audioSynth
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
