package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AgroRepository
import com.example.data.ReelVideo
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.math.cos
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.data.LanguageManager
import com.example.ui.components.LanguageToggleCapsule

@Composable
fun MediaScreen(
    onNavigateBack: () -> Unit,
    onViewProductDetails: (String) -> Unit
) {
    val context = LocalContext.current
    val reels = AgroRepository.reelsList
    var activeIndex by remember { mutableStateOf(0) }
    var isVideoLoading by remember { mutableStateOf(true) }

    LaunchedEffect(activeIndex) {
        isVideoLoading = true
        delay(1100) // Simulated network buffering latency
        isVideoLoading = false
    }
    
    // Swipe gestures tracking
    var swipeOffsetY by remember { mutableStateOf(0f) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragEnd = {
                            if (swipeOffsetY < -150f && activeIndex < reels.size - 1) {
                                activeIndex++
                            } else if (swipeOffsetY > 150f && activeIndex > 0) {
                                activeIndex--
                            }
                            swipeOffsetY = 0f
                        },
                        onDrag = { change, dragAmount ->
                            change.consume()
                            swipeOffsetY += dragAmount.y
                        }
                    )
                }
        ) {
            val currentReel = reels[activeIndex]

            // Video Simulation / Canvas Motion Backdrop
            ReelFieldSimulationBackdrop(
                fieldActionType = currentReel.fieldActionType,
                key = currentReel.id
            )

            // Buffering / Loading Overlay for Videos
            if (isVideoLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.65f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(
                            color = Color(0xFFFFCC00),
                            strokeWidth = 3.dp,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = LanguageManager.getString("Buffering video stream...", "व्हिडिओ लोड होत आहे..."),
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Please wait / कृपया प्रतीक्षा करा",
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // Dark semi-transparent gradients for controls overlay visibility
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.5f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            )
                        )
                    )
            )

            // Header bar overlay (Back button, Title, Swipe hints)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.background(Color.Black.copy(alpha = 0.4f), shape = CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                Text(
                    text = if (LanguageManager.isMarathi) "शेतातील प्रात्यक्षिके" else "FIELD DEMOS",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier.weight(1.0f)
                )

                // Language selection
                LanguageToggleCapsule(isDarkTheme = true)

                // Swipe vertical indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.15f), shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.SwapVert,
                        contentDescription = "Swipe",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${activeIndex + 1}/${reels.size}",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Right sidebar controls overlay (Like, Share, Watch Full Demo details)
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp, bottom = 120.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                var isLiked by remember(currentReel.id) { mutableStateOf(false) }
                val currentLikes = if (isLiked) currentReel.likes + 1 else currentReel.likes

                // Like Overlay button
                ReelVerticalActionButton(
                    icon = Icons.Default.Favorite,
                    label = "$currentLikes",
                    color = if (isLiked) Color.Red else Color.White,
                    onClick = { isLiked = !isLiked }
                )

                // Views Overlay counter
                ReelVerticalActionButton(
                    icon = Icons.Default.Visibility,
                    label = currentReel.views,
                    color = Color.White,
                    onClick = {}
                )

                // Share link Overlay
                ReelVerticalActionButton(
                    icon = Icons.Default.Share,
                    label = "शेतकरी मित्र",
                    color = Color.White,
                    onClick = {
                        Toast.makeText(
                            context,
                            "Link copied! Share with other Farmers.\nलिंक कॉपी झाली, इतर शेतकऱ्यांसोबत शेअर करा.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                )
            }

            // Bottom informational panel overlay
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Video details card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(16.dp),
                    border = AssistChipDefaults.assistChipBorder(enabled = true, borderColor = Color.White.copy(alpha = 0.15f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.tertiary, shape = CircleShape)
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = currentReel.fieldActionType.uppercase(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = Color.Black
                                )
                            }

                            Text(
                                text = "HD Live Demo",
                                color = MaterialTheme.colorScheme.primaryContainer,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = currentReel.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        )

                        Text(
                            text = currentReel.description,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.8f),
                                lineHeight = 18.sp
                            ),
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )

                        Divider(color = Color.White.copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

                        // Connective link button to product details
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Agriculture,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Implement: ${currentReel.productName}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                )
                            }

                            // Try to map model matching ID
                            val matchingProduct = AgroRepository.products.firstOrNull {
                                it.name == currentReel.productName
                            }

                            Button(
                                onClick = {
                                    matchingProduct?.let { onViewProductDetails(it.id) }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("reel_view_details_btn")
                            ) {
                                Text(
                                    text = "Details / माहिती",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Simulated seek bar / progress
                SimulatedReelProgressBar()
            }
        }
    }
}

@Composable
fun ReelVerticalActionButton(
    icon: ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Color.Black.copy(alpha = 0.5f), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
fun ReelFieldSimulationBackdrop(fieldActionType: String, key: String) {
    // Dynamic simulation clock for animations
    val infiniteTransition = rememberInfiniteTransition(label = "simTransition")

    val progressAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "angle"
    )

    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 200f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF132214)) // Rich deep field green night tone
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw Field Rows (Perspective Grid moving continuously to simulate movement)
            val strokeColor = Color(0xFF2E7D32).copy(alpha = 0.4f)
            val ridgeSpacing = 160f
            val groundY = height * 0.45f

            // Drawing sky horizon lines
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF0D1B0E), Color(0xFF1B3D1B))
                ),
                topLeft = Offset(0f, 0f),
                size = androidx.compose.ui.geometry.Size(width, groundY)
            )

            // Drawing field earth blocks
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF3E2723).copy(alpha = 0.9f), Color(0xFF1B0B04))
                ),
                topLeft = Offset(0f, groundY),
                size = androidx.compose.ui.geometry.Size(width, height - groundY)
            )

            // Draw field plowed lines moving downward
            val lineOffset = (progressAngle / 360f) * ridgeSpacing
            for (i in -4..12) {
                val startX = (width / 2f) + (i * ridgeSpacing) - (lineOffset * 2f)
                val lineProgressY = groundY + ((i + 4) * 120f)
                
                // Perspective road lines
                drawLine(
                    color = strokeColor,
                    start = Offset(width / 2f, groundY),
                    end = Offset(startX, height),
                    strokeWidth = 4f
                )
            }

            // 2. Custom visual representation of agricultural tools based on Field Action
            when (fieldActionType) {
                "Unloading" -> {
                    // Draw a robust tractor trailer tipping up diagonally using waveOffset to animate hydraulic tilt angle
                    val maxTiltHeight = 120f
                    val tiltAngleScale = ((sin(Math.toRadians(progressAngle.toDouble())) + 1.0) / 2.0).toFloat() // ranges 0f..1f (Float)
                    val currentTiltHeight = maxTiltHeight * tiltAngleScale // Float

                    // Draw trailer base frame
                    drawLine(
                        color = Color.Gray,
                        start = Offset(width * 0.25f, height * 0.65f),
                        end = Offset(width * 0.75f, height * 0.65f),
                        strokeWidth = 12f
                    )

                    // Draw tipping trailer bed (pivoted on right side)
                    val pivotX = width * 0.7f
                    val pivotY = height * 0.63f
                    val headerX = width * 0.3f
                    val headerY = height * 0.63f - currentTiltHeight
                    drawLine(
                        color = Color(0xFFB30000), // Govinda Auspicious Red trailer!
                        start = Offset(pivotX, pivotY),
                        end = Offset(headerX, headerY),
                        strokeWidth = 24f
                    )

                    // Draw hydraulic cylinder extending from center of chassis to bed
                    drawLine(
                        color = Color(0xFFFFD700), // Golden hydraulic piston cylinder
                        start = Offset(width * 0.5f, height * 0.65f),
                        end = Offset(width * 0.48f, (height * 0.63f - currentTiltHeight * 0.5f)),
                        strokeWidth = 10f
                    )

                    // Falling sand/grain droplets (tipped out from rear bottom)
                    if (tiltAngleScale > 0.4f) {
                        for (i in 0..5) {
                            val particleOffset = (waveOffset * 1.5f + (i * 30f)) % 90f
                            drawCircle(
                                color = Color(0xFFD2B48C), // sand/mud color particles falling
                                radius = 8f,
                                center = Offset(pivotX + 15f + (i * 4f), pivotY + particleOffset)
                            )
                        }
                    }
                }
                "Leakage Check" -> {
                    // Draw a giant horizontal circular water tanker and beautiful pressure leakage spray mist out of side valves
                    val tankerX = width * 0.5f
                    val tankerY = height * 0.55f

                    // Draw Tanker cylindrical profile
                    drawRoundRect(
                        color = Color(0xFFB30000), // red tanker body!
                        topLeft = Offset(tankerX - 180f, tankerY - 70f),
                        size = androidx.compose.ui.geometry.Size(360f, 140f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(16f, 16f)
                    )

                    // draw golden weld stripes on tanker
                    drawLine(
                        color = Color(0xFFFFD700),
                        start = Offset(tankerX, tankerY - 70f),
                        end = Offset(tankerX, tankerY + 70f),
                        strokeWidth = 6f
                    )

                    // Water pressure spray jet mist emanating from nozzles under pressure
                    val sprayExt = waveOffset % 180f
                    for (side in listOf(-1f, 1f)) {
                        for (i in 0..3) {
                            val sprayAngle = (i * 15f) - 22.5f
                            val rads = Math.toRadians(sprayAngle.toDouble())
                            val dx = (cos(rads) * sprayExt).toFloat() * side
                            val dy = (sin(rads) * sprayExt).toFloat() + (i * 5f)
                            drawCircle(
                                color = Color(0xFF80D8FF).copy(alpha = 0.8f - (sprayExt / 200f)), // mist fade out
                                radius = 6f + (sprayExt * 0.05f),
                                center = Offset(tankerX + (side * 180f) + dx, tankerY + dy)
                            )
                        }
                    }
                }
                "Sowing" -> {
                    // Draw seed tube dropping droplets in rhythmic motion
                    for (i in -1..1) {
                        val nozzleX = (width * 0.5f) + (i * 180f)
                        val nozzleY = height * 0.48f

                        // Seed drill tynes
                        drawLine(
                            color = Color.LightGray,
                            start = Offset(nozzleX, nozzleY - 100f),
                            end = Offset(nozzleX, nozzleY + 60f),
                            strokeWidth = 14f
                        )

                        // Drilled seeds dropping
                        val dropOffset = waveOffset % 120f
                        drawCircle(
                            color = Color(0xFFFFD54F),
                            radius = 12f,
                            center = Offset(nozzleX, nozzleY + 60f + dropOffset)
                        )
                    }
                }
                else -> {
                    // "Deep Plowing" or other actions:
                    // Draw thick steel carbon plowing discs churning black soil blocks in circular perspective
                    for (i in 0..2) {
                        val discCenterX = (width * 0.35f) + (i * 140f)
                        val discCenterY = (height * 0.52f) - (i * 30f)
                        
                        // Rotated ellipse discs
                        drawCircle(
                            color = Color.LightGray.copy(alpha = 0.25f),
                            radius = 90f,
                            center = Offset(discCenterX, discCenterY),
                            style = Stroke(width = 6f)
                        )

                        // Outer steel blade reflection
                        drawCircle(
                            color = Color(0xFFFFD700), // Gold reflections
                            radius = 90f,
                            center = Offset(discCenterX + sin(progressAngle * 0.05f) * 12f, discCenterY),
                            style = Stroke(width = 2f)
                        )

                        // Falling soil blocks churning
                        val soilOffset = (waveOffset * 1.2f + (i * 45f)) % 100f
                        drawCircle(
                            color = Color(0xFF5D4037).copy(alpha = 0.9f - (soilOffset / 120f)), // fading brown soil clumps
                            radius = 12f,
                            center = Offset(discCenterX + 40f, discCenterY + 40f + soilOffset)
                        )
                    }
                }
            }

            // 3. Simulated real-time field power metrics
            val rpmVal = (1450 + sin(progressAngle * 0.05f) * 60).toInt()
            val loadVal = (78 + sin(progressAngle * 0.08f) * 4).toInt()

            // Draw field telemetry boxes
            drawRect(
                color = Color.Black.copy(alpha = 0.4f),
                topLeft = Offset(16.dp.toPx(), 110.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(130.dp.toPx(), 44.dp.toPx())
            )
        }

        // Live stats overlay text (makes it feel extremely realistic)
        Column(
            modifier = Modifier
                .padding(top = 114.dp, start = 24.dp)
                .align(Alignment.TopStart),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            val progressFactor = Math.abs(key.hashCode())
            Text(
                text = "Tread: ACTIVE",
                color = Color(0xFF81C784),
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "RPM: ${1400 + (progressFactor % 323)} • LOAD: 74%",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SimulatedReelProgressBar() {
    var progress by remember { mutableStateOf(0.15f) }

    LaunchedEffect(key1 = true) {
        while (true) {
            delay(100)
            progress += 0.005f
            if (progress >= 1f) progress = 0f
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .clip(RoundedCornerShape(50)),
            color = MaterialTheme.colorScheme.tertiary,
            trackColor = Color.White.copy(alpha = 0.2f)
        )
    }
}
