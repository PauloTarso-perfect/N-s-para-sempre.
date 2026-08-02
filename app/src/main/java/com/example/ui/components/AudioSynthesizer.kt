package com.example.ui.components

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

class AudioSynthesizer(private val context: Context) {

    private val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
        vibratorManager?.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }

    fun playClickSound() {
        vibrateShort()
        CoroutineScope(Dispatchers.Default).launch {
            try {
                playTone(frequency = 587.33, durationMs = 80, volume = 0.15f) // D5
            } catch (_: Exception) {}
        }
    }

    fun playStarTone() {
        vibrateShort()
        CoroutineScope(Dispatchers.Default).launch {
            try {
                playTone(frequency = 880.0, durationMs = 120, volume = 0.2f) // A5
            } catch (_: Exception) {}
        }
    }

    fun playUnlockSound() {
        vibrateMedium()
        CoroutineScope(Dispatchers.Default).launch {
            try {
                val notes = listOf(523.25, 659.25, 783.99, 1046.50) // C5, E5, G5, C6 arpeggio
                notes.forEach { note ->
                    playTone(frequency = note, durationMs = 100, volume = 0.25f)
                }
            } catch (_: Exception) {}
        }
    }

    fun playRomanticCelebrationMelody() {
        vibrateHeavy()
        CoroutineScope(Dispatchers.Default).launch {
            try {
                // Gentle romantic melody notes (Jósean Log - Chachachá inspired warm acoustic arpeggio)
                val melody = listOf(
                    392.00 to 200, // G4
                    440.00 to 200, // A4
                    493.88 to 200, // B4
                    523.25 to 350, // C5
                    587.33 to 200, // D5
                    659.25 to 400, // E5
                    523.25 to 250, // C5
                    783.99 to 600  // G5
                )
                melody.forEach { (freq, duration) ->
                    playTone(frequency = freq, durationMs = duration, volume = 0.35f)
                    kotlinx.coroutines.delay(duration.toLong() + 30)
                }
            } catch (_: Exception) {}
        }
    }

    private fun playTone(frequency: Double, durationMs: Int, volume: Float) {
        try {
            val sampleRate = 22050
            val numSamples = durationMs * sampleRate / 1000
            val samples = DoubleArray(numSamples)
            val buffer = ShortArray(numSamples)

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val envelope = when {
                    i < numSamples * 0.1 -> i / (numSamples * 0.1)
                    i > numSamples * 0.8 -> (numSamples - i) / (numSamples * 0.2)
                    else -> 1.0
                }
                samples[i] = sin(2.0 * Math.PI * frequency * t) * envelope
                buffer[i] = (samples[i] * Short.MAX_VALUE * volume).toInt().toShort()
            }

            val minBuffer = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val bufferSize = maxOf(buffer.size * 2, if (minBuffer > 0) minBuffer else 1024)

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(buffer, 0, buffer.size)
            track.play()
            CoroutineScope(Dispatchers.Default).launch {
                kotlinx.coroutines.delay(durationMs.toLong() + 50)
                try { track.release() } catch (_: Throwable) {}
            }
        } catch (_: Throwable) {}
    }

    private fun vibrateShort() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(30, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(30)
            }
        } catch (_: Throwable) {}
    }

    private fun vibrateMedium() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(80)
            }
        } catch (_: Throwable) {}
    }

    private fun vibrateHeavy() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(
                    VibrationEffect.createWaveform(
                        longArrayOf(0, 100, 50, 150, 50, 200),
                        -1
                    )
                )
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(400)
            }
        } catch (_: Throwable) {}
    }
}
