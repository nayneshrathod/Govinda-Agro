package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.GovindaLogo
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun SplashScreen(onNavigateToHome: () -> Unit) {
    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.6f) }
    val textSlideY = remember { Animatable(45f) }
    val textAlpha = remember { Animatable(0f) }
    
    LaunchedEffect(key1 = true) {
        // Co-ordinated premium animations matching Framer Motion's professional ease
        launch {
            logoAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1100)
            )
        }
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1100)
            )
        }
        
        delay(350) // Subtle delay for the tagline and titles to slide in elegantly
        
        launch {
            textSlideY.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 900)
            )
        }
        launch {
            textAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 900)
            )
        }
        
        delay(2300) // Keep the premium splash visible
        onNavigateToHome()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF800000), // Deep Auspicious Red
                        Color(0xFF4A0000)  // Deep Dark Burgundy Red
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Sunbeam golden rays background for a spiritual workshop feel
        Canvas(modifier = Modifier.fillMaxSize()) {
            val centerX = size.width / 2f
            val centerY = size.height / 2f
            drawCircle(
                color = Color(0xFFFFD700).copy(alpha = 0.03f),
                radius = size.minDimension * 0.45f,
                center = Offset(centerX, centerY)
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.02f),
                radius = size.minDimension * 0.65f,
                center = Offset(centerX * 0.2f, centerY * 0.3f)
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            // Divine Tagline at the very top: Slide-in with fade-in animation
            Box(
                modifier = Modifier
                    .offset(y = textSlideY.value.dp)
                    .graphicsLayer(alpha = textAlpha.value)
            ) {
                Text(
                    text = "॥ श्री विश्वकर्मा प्रसन्न ॥",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFD700), // Holy Gold color
                        letterSpacing = 2.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(bottom = 32.dp)
                )
            }

            // Big branding icon with custom Govinda Vaishnava Namam Tilak Logo
            // Animations mapped: logoScale & logoAlpha (equivalent of Framer Motion's scale & opacity)
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .graphicsLayer(
                        scaleX = logoScale.value,
                        scaleY = logoScale.value,
                        alpha = logoAlpha.value
                    )
                    .background(Color.White.copy(alpha = 0.12f), shape = MaterialTheme.shapes.extraLarge)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                GovindaLogo(
                    modifier = Modifier.fillMaxSize(),
                    isDarkTheme = true,
                    drawTextRing = true,
                    primaryColor = Color.White,
                    accentColor = Color(0xFFFFD700) // Gold accent
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Main Labels slide in and fade in as well
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .offset(y = textSlideY.value.dp)
                    .graphicsLayer(alpha = textAlpha.value)
            ) {
                Text(
                    text = "GOVINDA AGRO\n& WELDING WORKS",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        lineHeight = 34.sp,
                        textAlign = TextAlign.Center,
                        letterSpacing = 1.5.sp
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "गोविंदा ॲग्रो व वेल्डिंग वर्क्स",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFD700), // Gold highlighted text
                        textAlign = TextAlign.Center
                    )
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Smooth loading indicator
                CircularProgressIndicator(
                    color = Color(0xFFFFD700),
                    strokeWidth = 3.5.dp,
                    modifier = Modifier.size(44.dp)
                )

                Spacer(modifier = Modifier.height(50.dp))

                // Owner mention
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "PROPRIETOR / प्रोप्रायटर",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.6f),
                            letterSpacing = 2.sp
                        )
                    )
                    Text(
                        text = "Manoj Champalal Lohar (Rathod)",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    )
                    Text(
                        text = "मनोज चंपालाल लोहार (राठोड)",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFFFFD700).copy(alpha = 0.9f)
                        )
                    )
                }
            }
        }
    }
}
