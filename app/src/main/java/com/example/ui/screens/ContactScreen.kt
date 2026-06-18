package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LanguageManager
import com.example.ui.components.LanguageToggleCapsule
import com.example.ui.components.GovindaLogo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val ownerName = "Manoj Champalal Lohar (Rathod)"
    val ownerPhone = "+919158726731"
    val lat = "21.195533575077455"
    val lng = "74.83137778568576"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = LanguageManager.t("contact").uppercase(),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = if (LanguageManager.isMarathi) "CONTACT & LOCATION" else "संपर्क आणि दुकानाचा पत्ता",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Row(modifier = Modifier.padding(end = 12.dp)) {
                        LanguageToggleCapsule()
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Earth header banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(modifier = Modifier.size(56.dp)) {
                        GovindaLogo(
                            modifier = Modifier.fillMaxSize(),
                            isDarkTheme = true,
                            drawTextRing = false,
                            primaryColor = Color.White,
                            accentColor = MaterialTheme.colorScheme.tertiary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "GOVINDA AGRO & WELDING WORKS",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 17.sp,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "गोविंदा ॲग्रो व वेल्डिंग वर्क्स, नरडाणा",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Owner Profile Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(MaterialTheme.colorScheme.primary, shape = CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "ML",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }

                            Column {
                                Text(
                                    text = ownerName,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                )
                                Text(
                                    text = "मनोज चंपालाल लोहार (राठोड) (संचालक)",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = MaterialTheme.colorScheme.secondary,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }

                        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.12f))

                        // Business summary statistics
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            AddressDetailItem(icon = Icons.Default.Verified, label = "Trust Brand", value = "Govinda Agro")
                            AddressDetailItem(icon = Icons.Default.Engineering, label = "Specialty", value = "Tractor Tools")
                            AddressDetailItem(icon = Icons.Default.SupportAgent, label = "Support", value = "24/7 Helpline")
                        }
                    }
                }

                // Help/Call helpline module
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Phone icon",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        )

                        Text(
                            text = "Direct Booking & Support",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "थेट कॉल करण्यासाठी खालील बटन दाबा. आम्ही वाजवी दरात दर्जेदार कृषी अवजारे बनवून देतो.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        )

                        // Call direct trigger: Manoj Lohar
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$ownerPhone"))
                                context.startActivity(intent)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("contact_call_now_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Phone, contentDescription = "Call")
                                Text(
                                    text = "कॉल १: +91 91587 26731",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                            }
                        }

                        // Call direct trigger: Second shop number
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+918208331593"))
                                context.startActivity(intent)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("contact_call_secondary_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Phone, contentDescription = "Call Secondary")
                                Text(
                                    text = "कॉल २: +91 82083 31593",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }

                // Location Map coordinates & link module
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Map,
                                contentDescription = "Map pin",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column {
                                Text(
                                    text = "GEOGRAPHIC COORDINATES",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                )
                                Text(
                                    text = "21.1955 / 74.8314",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        // Custom drawn offline Google Map mock Canvas
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFE8ECE9))
                                .clickable {
                                    val mapIntentUri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(Govinda+Agro+Engineering)")
                                    val mapIntent = Intent(Intent.ACTION_VIEW, mapIntentUri)
                                    mapIntent.setPackage("com.google.android.apps.maps")
                                    if (mapIntent.resolveActivity(context.packageManager) != null) {
                                        context.startActivity(mapIntent)
                                    } else {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, mapIntentUri))
                                    }
                                }
                        ) {
                            InteractiveOfflineMapMock(lat = lat, lng = lng)

                            // Maps Hint Overlay
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .fillMaxWidth()
                                    .background(Color.Black.copy(alpha = 0.6f))
                                    .padding(vertical = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Tap Map to Open Live Google Maps Navigation / मार्ग शोधण्यासाठी येथे दाबा",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        // Large Open Maps Navigation CTA
                        Button(
                            onClick = {
                                val mapIntentUri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(Govinda+Agro+Engineering)")
                                val mapIntent = Intent(Intent.ACTION_VIEW, mapIntentUri)
                                mapIntent.setPackage("com.google.android.apps.maps")
                                context.startActivity(mapIntent)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("contact_navigate_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Navigation, contentDescription = "Navigate")
                                Text(
                                    text = "START GOOGLE MAPS ROUTE / रस्ता शोधा",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun AddressDetailItem(
    icon: ImageVector,
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 9.sp,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun InteractiveOfflineMapMock(lat: String, lng: String) {
    // Dynamic pin pulsing indicator
    val infiniteTransition = rememberInfiniteTransition(label = "mapPulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 10f,
        targetValue = 60f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val px = w * 0.5f
        val py = h * 0.45f

        // Draw green crops field background mock lines
        val roadColor = Color.White
        val riverColor = Color(0xFF90CAF9)
        val boundaryColor = Color(0xFFA5D6A7).copy(alpha = 0.5f)

        // Draw boundaries fields
        drawRect(color = Color(0xFFC8E6C9), size = size)

        // Green grid zones
        drawRect(color = Color(0xFFA5D6A7), topLeft = Offset(0f, 0f), size = androidx.compose.ui.geometry.Size(w * 0.4f, h * 0.5f))
        drawRect(color = Color(0xFF81C784).copy(0.7f), topLeft = Offset(w * 0.6f, h * 0.2f), size = androidx.compose.ui.geometry.Size(w * 0.35f, h * 0.7f))

        // Draw River water stream
        drawLine(
            color = riverColor,
            start = Offset(0f, h * 0.15f),
            end = Offset(w, h * 0.25f),
            strokeWidth = 32f
        )

        // Draw Roads grid lines
        drawLine(color = roadColor, start = Offset(w * 0.5f, 0f), end = Offset(w * 0.5f, h), strokeWidth = 24f)
        drawLine(color = roadColor, start = Offset(0f, h * 0.5f), end = Offset(w, h * 0.5f), strokeWidth = 24f)

        // Secondary small pathways
        drawLine(color = roadColor.copy(alpha = 0.7f), start = Offset(w * 0.2f, h * 0.5f), end = Offset(w * 0.2f, h * 0.9f), strokeWidth = 12f)
        drawLine(color = roadColor.copy(alpha = 0.7f), start = Offset(w * 0.5f, h * 0.75f), end = Offset(w, h * 0.75f), strokeWidth = 12f)

        // Pulsing location ripple
        drawCircle(
            color = Color.Red.copy(alpha = (1f - (pulseRadius / 60f)).coerceIn(0f, 0.4f)),
            radius = pulseRadius,
            center = Offset(px, py)
        )

        // Red Map marker bubble pointing to shop
        drawCircle(
            color = Color.Red,
            radius = 16f,
            center = Offset(px, py)
        )
        // Red Map Pin Arrowhead
        drawCircle(
            color = Color.White,
            radius = 6f,
            center = Offset(px, py)
        )

        // Draw map labels
        // Spot label at coordinates
        drawCircle(
            color = Color.Black.copy(alpha = 0.6f),
            radius = 32f,
            center = Offset(px, py - 40f)
        )
    }

    // Floating text label
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 68.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Govinda Agro",
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.sp
            )
            Text(
                text = "📍 $lat, $lng",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
