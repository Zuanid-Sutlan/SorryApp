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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun UniverseRepairScreen() {
    var showMessage by remember { mutableStateOf(value = false) }
    val particleCount = 300 // Increased for better resolution
    
    val animationProgress = remember { Animatable(0f) }
    
    // Heart pumping animation
    val infiniteTransition = rememberInfiniteTransition(label = "pumping")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    LaunchedEffect(Unit) {
        animationProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(6000, easing = EaseInOutQuart)
        )
        delay(500)
        showMessage = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        // Subtle glow that adapts to the theme
        val infiniteGlow = rememberInfiniteTransition(label = "glow")
        val glowAlpha by infiniteGlow.animateFloat(
            initialValue = 0.05f,
            targetValue = 0.15f,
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

        // The Pulsing Heart Container
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    // Start pulsing only after the heart is mostly formed
                    if (animationProgress.value > 0.8f) {
                        scaleX = pulseScale
                        scaleY = pulseScale
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            val particleColor = MaterialTheme.colorScheme.primary
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)
                
                for (i in 0 until particleCount) {
                    val angle = (i.toFloat() / particleCount) * 2 * PI.toFloat()
                    
                    val seed = i.toLong() * 98765L
                    val startX = (Math.abs(seed % size.width.toLong())).toFloat()
                    val startY = (Math.abs((seed * 3) % size.height.toLong())).toFloat()
                    
                    // Heart shape formula
                    val t = angle
                    val heartX = 16 * sin(t).let { it * it * it }
                    val heartY = -( (13 * cos(t)) - (5 * cos(2 * t)) - (2 * cos(3 * t)) - cos(4 * t) )
                    
                    // Scale up the heart
                    val targetX = center.x + heartX * 24f
                    val targetY = center.y + heartY * 24f
                    
                    val currentX = startX + (targetX - startX) * animationProgress.value
                    val currentY = startY + (targetY - startY) * animationProgress.value
                    
                    drawCircle(
                        color = particleColor.copy(alpha = 0.7f),
                        radius = 4f,
                        center = Offset(currentX, currentY)
                    )
                }
            }

            // Her Name at the center of the heart
            AnimatedVisibility(
                visible = animationProgress.value > 0.9f,
                enter = fadeIn(tween(2000)) + scaleIn(tween(2000), initialScale = 0.5f)
            ) {
                Text(
                    text = AppConstants.HER_NAME,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }
        }

        if (showMessage) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 64.dp)
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "YAAAY! ❤️",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "You're truly the best thing that ever happened to me.",
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Button(
                    onClick = { /* Finish app */ },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.height(56.dp).padding(horizontal = 32.dp)
                ) {
                    Text("You're my world", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }
}
