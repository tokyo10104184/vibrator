package com.example.vibrationapp

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    VibrationApp(context = this)
                }
            }
        }
    }
}

@Composable
fun VibrationApp(context: Context) {
    // 状態管理
    var amplitude by remember { mutableFloatStateOf(128f) } // 1..255
    var duration by remember { mutableFloatStateOf(500f) } // 10..5000 ms

    val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "バイブレーション設定", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        // 強さ (Amplitude)
        Text(text = "強さ: ${amplitude.roundToInt()}")
        Slider(
            value = amplitude,
            onValueChange = { amplitude = it },
            valueRange = 1f..255f
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 長さ (Duration)
        Text(text = "長さ: ${duration.roundToInt()} ms")
        Slider(
            value = duration,
            onValueChange = { duration = it },
            valueRange = 10f..5000f
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = {
                val amp = amplitude.roundToInt()
                val dur = duration.toLong()

                // createOneShot requires amplitude 1-255 or DEFAULT_AMPLITUDE (-1)
                val effect = VibrationEffect.createOneShot(dur, amp)
                vibrator.vibrate(effect)
            }) {
                Text("振動開始")
            }

            Button(onClick = {
                vibrator.cancel()
            }) {
                Text("停止")
            }
        }
    }
}
