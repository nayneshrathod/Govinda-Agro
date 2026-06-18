package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun GovindaLogo(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    drawTextRing: Boolean = true,
    primaryColor: Color = Color(0xFF386641),
    accentColor: Color = Color(0xFFBC6C25)
) {
    // Pulse animation to make Lord Venkateshwara's symbol vibrant and dynamic
    val infiniteTransition = rememberInfiniteTransition(label = "TilakPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        val centerX = width / 2f
        val centerY = height / 2f
        val radius = (width.coerceAtMost(height) / 2f) * 0.92f * pulseScale

        // 1. Draw outer double ring seal if enabled (Image 3 style)
        if (drawTextRing) {
            drawCircle(
                color = primaryColor.copy(alpha = 0.15f),
                radius = radius,
                center = Offset(centerX, centerY)
            )
            drawCircle(
                color = primaryColor,
                radius = radius,
                center = Offset(centerX, centerY),
                style = Stroke(width = 4f)
            )
            drawCircle(
                color = primaryColor,
                radius = radius * 0.82f,
                center = Offset(centerX, centerY),
                style = Stroke(width = 1.5f)
            )
        }

        // 2. Draw Vaishnava Namam Tilak (U-shaped white markers + central red/orange wedge + bottom dot)
        // Let's draw the Left White Namam patch
        val innerRadius = radius * (if (drawTextRing) 0.72f else 0.98f)
        val pathLeft = Path().apply {
            moveTo(centerX - innerRadius * 0.42f, centerY - innerRadius * 0.35f)
            quadraticBezierTo(
                centerX - innerRadius * 0.40f, centerY + innerRadius * 0.30f,
                centerX - innerRadius * 0.12f, centerY + innerRadius * 0.45f
            )
            lineTo(centerX - innerRadius * 0.05f, centerY + innerRadius * 0.45f)
            quadraticBezierTo(
                centerX - innerRadius * 0.22f, centerY + innerRadius * 0.28f,
                centerX - innerRadius * 0.22f, centerY - innerRadius * 0.35f
            )
            close()
        }

        // Draw Right White Namam patch (Symmetric)
        val pathRight = Path().apply {
            moveTo(centerX + innerRadius * 0.42f, centerY - innerRadius * 0.35f)
            quadraticBezierTo(
                centerX + innerRadius * 0.40f, centerY + innerRadius * 0.30f,
                centerX + innerRadius * 0.12f, centerY + innerRadius * 0.45f
            )
            lineTo(centerX + innerRadius * 0.05f, centerY + innerRadius * 0.45f)
            quadraticBezierTo(
                centerX + innerRadius * 0.22f, centerY + innerRadius * 0.28f,
                centerX + innerRadius * 0.22f, centerY - innerRadius * 0.35f
            )
            close()
        }

        // Draw Central Red Flame / Wedge (Sri Churnam - Vermillion marker)
        val pathCenter = Path().apply {
            moveTo(centerX, centerY - innerRadius * 0.35f)
            quadraticBezierTo(
                centerX - innerRadius * 0.08f, centerY + innerRadius * 0.10f,
                centerX - innerRadius * 0.04f, centerY + innerRadius * 0.38f
            )
            lineTo(centerX + innerRadius * 0.04f, centerY + innerRadius * 0.38f)
            quadraticBezierTo(
                centerX + innerRadius * 0.08f, centerY + innerRadius * 0.10f,
                centerX, centerY - innerRadius * 0.35f
            )
            close()
        }

        // Draw base circle / binding bindu dot at the bottom center of Tilak
        val baseDotCenter = Offset(centerX, centerY + innerRadius * 0.58f)
        val baseDotRadius = innerRadius * 0.07f

        // Let's paint them!
        val namamsColor = if (isDarkTheme) Color.White else Color(0xFFFBFDFA)
        val namamsOutlineColor = primaryColor.copy(alpha = 0.8f)
        val centralRedColor = Color(0xFFD32F2F) // Vibrant vermillion red

        // Draw left & right white shapes
        drawPath(path = pathLeft, color = namamsColor)
        drawPath(path = pathLeft, color = namamsOutlineColor, style = Stroke(width = 2f))

        drawPath(path = pathRight, color = namamsColor)
        drawPath(path = pathRight, color = namamsOutlineColor, style = Stroke(width = 2f))

        // Draw central flame shape
        drawPath(path = pathCenter, color = centralRedColor)
        drawPath(path = pathCenter, color = Color(0xFFFFB300), style = Stroke(width = 1.5f)) // Gold outline

        // Draw bottom bindu dot
        drawCircle(color = namamsColor, radius = baseDotRadius, center = baseDotCenter)
        drawCircle(color = namamsOutlineColor, radius = baseDotRadius, center = baseDotCenter, style = Stroke(width = 2f))
        drawCircle(color = centralRedColor, radius = baseDotRadius * 0.4f, center = baseDotCenter)
    }
}
