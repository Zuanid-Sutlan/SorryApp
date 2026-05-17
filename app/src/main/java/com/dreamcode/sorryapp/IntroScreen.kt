package com.dreamcode.sorryapp

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun IntroScreen(onFinished: () -> Unit) {
    var textStep by remember { mutableIntStateOf(0) }
    var textAlpha by remember { mutableStateOf(0f) }
    
    val messages = listOf(
        "I've been thinking...",
        "About us.",
        "And how much you mean to me."
    )

    LaunchedEffect(Unit) {
        for (i in messages.indices) {
            textStep = i
            animate(0f, 1f, animationSpec = tween(1500)) { value, _ -> textAlpha = value }
            delay(2000)
            animate(1f, 0f, animationSpec = tween(1000)) { value, _ -> textAlpha = value }
            delay(500)
        }
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        val infiniteTransition = rememberInfiniteTransition(label = "glow")
        val glowAlpha by infiniteTransition.animateFloat(
            initialValue = 0.1f,
            targetValue = 0.3f,
            animationSpec = infiniteRepeatable(tween(3000), RepeatMode.Reverse),
            label = "alpha"
        )
        
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(MaterialTheme.colorScheme.primary.copy(alpha = glowAlpha), Color.Transparent),
                        radius = 1000f
                    )
                )
        )

        Text(
            text = messages[textStep],
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 24.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .alpha(textAlpha)
                .padding(horizontal = 48.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}
