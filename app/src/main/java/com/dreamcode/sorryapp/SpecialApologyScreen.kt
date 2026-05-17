package com.dreamcode.sorryapp

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun SpecialApologyScreen(onAccepted: () -> Unit) {
    val hazeState = remember { HazeState() }
    var showButtons by remember { mutableStateOf(false) }
    var currentText by remember { mutableStateOf("") }
    val fullText = "I know I can be difficult sometimes... and I'm truly sorry. You mean the world to me, and I hate it when things aren't right between us. Will you forgive your favorite person? 🥺"

    var noButtonOffset by remember { mutableStateOf(IntOffset(0, 0)) }

    LaunchedEffect(Unit) {
        fullText.forEachIndexed { index, _ ->
            currentText = fullText.substring(0, index + 1)
            delay(40)
        }
        delay(500)
        showButtons = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .hazeSource(state = hazeState)
    ) {
        repeat(3) { index ->
            val animTranslate = rememberInfiniteTransition(label = "bg_move_$index")
            val offsetX by animTranslate.animateValue(
                initialValue = (-100).dp,
                targetValue = 100.dp,
                typeConverter = Dp.VectorConverter,
                animationSpec = infiniteRepeatable(
                    animation = tween<Dp>(4000 + index * 1000, easing = EaseInOutSine),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "offset"
            )
            
            Box(
                modifier = Modifier
                    .size(300.dp)
                    .offset(x = offsetX, y = if (index % 2 == 0) 100.dp else (-200).dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        shape = CircleShape
                    )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .hazeEffect(state = hazeState) {}
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.5f))
                    .padding(24.dp)
            ) {
                Text(
                    text = currentText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 28.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(64.dp))

            AnimatedVisibility(
                visible = showButtons,
                enter = fadeIn() + expandVertically()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                    val pulseScale by infiniteTransition.animateFloat(
                        initialValue = 1f,
                        targetValue = 1.05f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(1000, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "scale"
                    )

                    Button(
                        onClick = onAccepted,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .graphicsLayer {
                                scaleX = pulseScale
                                scaleY = pulseScale
                            }
                            .height(56.dp)
                            .width(160.dp)
                    ) {
                        Text("Yes, I forgive you!", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                    }

                    Spacer(modifier = Modifier.width(24.dp))

                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .offset { noButtonOffset }
                            .height(56.dp)
                            .width(100.dp)
                            .pointerInput(Unit) {
                                awaitPointerEventScope {
                                    while (true) {
                                        val event = awaitPointerEvent()
                                        if (event.changes.any { it.pressed }) {
                                            noButtonOffset = IntOffset(
                                                (Math.random() * 400 - 200).roundToInt(),
                                                (Math.random() * 600 - 300).roundToInt()
                                            )
                                        }
                                    }
                                }
                            }
                    ) {
                        Text("No.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
