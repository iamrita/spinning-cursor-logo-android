package com.cursor.spinninglogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cursor.spinninglogo.ui.theme.SpinningCursorLogoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpinningCursorLogoTheme {
                SpinningLogoScreen()
            }
        }
    }
}

val CursorBackground = Color(0xFF0A6E2D)
val CursorForeground = Color(0xFFEDECEC)
val CursorAccent = Color(0xFFF54E00)
val CursorCard = Color(0xFF1B1913)

@Composable
fun SpinningLogoScreen() {
    val infiniteTransition = rememberInfiniteTransition(label = "rotation")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CursorBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(40.dp)
        ) {
            CursorLogo(
                modifier = Modifier
                    .size(150.dp)
                    .rotate(rotation)
            )

            Text(
                text = "Cursor",
                color = CursorForeground,
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun CursorLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20))
            .background(CursorCard),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .size(75.dp)
        ) {
            val width = size.width
            val height = size.height

            val path = Path().apply {
                moveTo(width * 0.1f, height * 0.05f)
                lineTo(width * 0.1f, height * 0.95f)
                lineTo(width * 0.35f, height * 0.72f)
                lineTo(width * 0.55f, height * 0.95f)
                lineTo(width * 0.78f, height * 0.85f)
                lineTo(width * 0.55f, height * 0.6f)
                lineTo(width * 0.9f, height * 0.55f)
                close()
            }

            drawPath(
                path = path,
                color = CursorAccent
            )
        }

        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(20))
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                drawRoundRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.1f),
                            Color.White.copy(alpha = 0.05f)
                        ),
                        start = Offset.Zero,
                        end = Offset(size.width, size.height)
                    ),
                    style = Stroke(width = 2f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(size.width * 0.2f)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SpinningLogoPreview() {
    SpinningCursorLogoTheme {
        SpinningLogoScreen()
    }
}
