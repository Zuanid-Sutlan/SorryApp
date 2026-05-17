package com.dreamcode.sorryapp

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.delay

@Composable
fun NameCelebrationScreen(onNext: () -> Unit) {
    val hazeState = remember { HazeState() }
    var displayedMessage by remember { mutableStateOf("") }
    var showName by remember { mutableStateOf(false) }
    var showButton by remember { mutableStateOf(false) }

    val sprinkleColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        Color(0xFFFFD700),
        Color(0xFF87CEEB)
    )

    LaunchedEffect(Unit) {
        delay(500)
        showName = true
        delay(1000)
        AppConstants.SPECIAL_MESSAGE.forEachIndexed { index, _ ->
            displayedMessage = AppConstants.SPECIAL_MESSAGE.substring(0, index + 1)
            delay(30)
        }
        delay(500)
        showButton = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .hazeSource(state = hazeState)
    ) {
        SprinklesLayer(sprinkleColors)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = showName,
                enter = fadeIn(tween(1000)) + scaleIn(tween(1000), initialScale = 0.5f)
            ) {
                Text(
                    text = AppConstants.HER_NAME,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .hazeEffect(state = hazeState) {}
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.4f))
                    .padding(24.dp)
            ) {
                Text(
                    text = displayedMessage,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 26.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            AnimatedVisibility(
                visible = showButton,
                enter = fadeIn() + slideInVertically { it / 2 }
            ) {
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.height(56.dp).padding(horizontal = 32.dp)
                ) {
                    Text("See My Heart", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }
}

@Composable
fun SprinklesLayer(colors: List<Color>) {
    val sprinkleData = remember {
        List(50) {
            Triple(Math.random().toFloat(), Math.random().toFloat(), colors.random())
        }
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        val time = System.currentTimeMillis() / 1000f
        sprinkleData.forEach { (xRatio, yRatio, color) ->
            val x = xRatio * size.width
            val speed = 100f + (xRatio * 100f)
            val y = ((yRatio * size.height) + (time * speed)) % size.height
            drawCircle(
                color = color.copy(alpha = 0.7f),
                radius = 6f,
                center = Offset(x, y)
            )
        }
    }
}
