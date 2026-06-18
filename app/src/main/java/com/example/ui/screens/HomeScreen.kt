package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AgroRepository
import com.example.data.Product
import com.example.data.LanguageManager
import com.example.ui.components.GovindaLogo
import com.example.ui.components.LanguageToggleCapsule

@Composable
fun HomeScreen(
    onNavigateToCatalog: (String?) -> Unit,
    onNavigateToMedia: () -> Unit,
    onNavigateToContact: () -> Unit,
    onNavigateToProductDetail: (String) -> Unit
) {
    val context = LocalContext.current
    val ownerPhone = "+919158726731"

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
                            )
                        )
                    )
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Custom Drawn Sacred Vaishnava Tilak Logo
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color.White.copy(alpha = 0.15f), shape = RoundedCornerShape(8.dp))
                                .padding(2.dp)
                        ) {
                            GovindaLogo(
                                modifier = Modifier.fillMaxSize(),
                                isDarkTheme = true,
                                drawTextRing = false,
                                primaryColor = Color.White,
                                accentColor = MaterialTheme.colorScheme.tertiary
                            )
                        }

                        Column {
                            Text(
                                text = "Govinda Agro & Welding",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 19.sp
                                )
                            )
                            Text(
                                text = "गोविंदा ॲग्रो व वेल्डिंग • मनोज लोहार (राठोड)",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.tertiary,
                                    fontWeight = FontWeight.Medium
                                )
                            )
                        }
                    }

                    // Actions Row
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Language Toggle Capsule
                        LanguageToggleCapsule(modifier = Modifier.testTag("language_toggle_switch"))

                        // Contact quick float badge
                        IconButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$ownerPhone"))
                                context.startActivity(intent)
                            },
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(50))
                                .testTag("app_quick_call_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Quick Call",
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Hero Billboard Banner Card
            item {
                HomeHeroSection(onNavigateToCatalog = { onNavigateToCatalog(null) })
            }

            // Quick Bilingual Helpline Shortcut Panel
            item {
                FarmerHelplineRow(
                    onCall = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$ownerPhone"))
                        context.startActivity(intent)
                    },
                    onOpenMap = { onNavigateToContact() }
                )
            }

            // Interactive Business Card section drawn from the images
            item {
                DigitalVisitingCardSection()
            }

            // Segment Header: Visual Categories
            item {
                SectionHeader(
                    titleEnglish = "Browse Machinery Categories",
                    titleMarathi = "यंत्रसामग्री प्रकार निवडा",
                    icon = Icons.Default.GridView
                )
            }

            // Grid of categories
            item {
                CategoriesGridSection(onCategorySelected = onNavigateToCatalog)
            }

            // Segment Header: Demonstration Videos Highlight
            item {
                SectionHeader(
                    titleEnglish = "Watch Machinery in Action",
                    titleMarathi = "यंत्र काम करतानाचे व्हिडिओ",
                    icon = Icons.Default.PlayCircle,
                    actionText = "View All / सर्व व्हिडिओ",
                    onActionClick = onNavigateToMedia
                )
            }

            // Media Quick Entry Row
            item {
                MediaShortcutsRow(onNavigateToMedia = onNavigateToMedia)
            }

            // Segment Header: Hot Demanded Tractor Implements Showcase
            item {
                SectionHeader(
                    titleEnglish = "Featured Heavy Implements",
                    titleMarathi = "मुख्य अवजारे आणि यंत्रे",
                    icon = Icons.Default.Agriculture
                )
            }

            // Highlighting Top 3 Tractor Products
            val featuredProducts = AgroRepository.products.take(3)
            items(featuredProducts) { product ->
                ProductFeaturedCard(
                    product = product,
                    onClick = { onNavigateToProductDetail(product.id) }
                )
            }

            // Quality trust banner at the footer
            item {
                TrustBadgeFooter()
            }
        }
    }
}

@Composable
fun HomeHeroSection(onNavigateToCatalog: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Elegant background vector elements to represent modern agricultural engineering
            Canvas(modifier = Modifier.fillMaxSize()) {
                val pathColor = Color.White.copy(alpha = 0.08f)
                val accentColor = Color(0xFFFFB300).copy(alpha = 0.15f)

                // Sun rays representing farming dawn
                drawCircle(
                    color = accentColor,
                    radius = size.maxDimension * 0.35f,
                    center = Offset(size.width * 0.9f, size.height * 0.1f)
                )

                // Tractor wheel-tread simulation patterns
                for (i in 0..15) {
                    drawLine(
                        color = pathColor,
                        start = Offset(0f, i * 40f),
                        end = Offset(size.width, i * 40f + 100f),
                        strokeWidth = 3f
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "PREMIUM QUALITY STEEL / उच्च दर्जाचे स्टील",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiary,
                                fontSize = 9.sp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Heavy Machinery & Tractor Mounted Implements",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontSize = 20.sp,
                            lineHeight = 24.sp
                        )
                    )

                    Text(
                        text = "ट्रॅक्टर संचलित शेतीची अवजारे आणि यंत्रे",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

                Button(
                    onClick = onNavigateToCatalog,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("explore_catalog_banner_btn")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Explore Catalog / अवजारे पहा",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Go",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FarmerHelplineRow(onCall: () -> Unit, onOpenMap: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Direct Action: Call Card
        Card(
            modifier = Modifier
                .weight(1f)
                .height(84.dp)
                .clickable { onCall() },
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Call",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = "Call Business",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = "थेट संपर्क साधा",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        // Direct Action: Map / Address Card
        Card(
            modifier = Modifier
                .weight(1f)
                .height(84.dp)
                .clickable { onOpenMap() },
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = "Our Shop Map",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = "पत्ता व लोकेशन",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    titleEnglish: String,
    titleMarathi: String,
    icon: ImageVector,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )

            Column {
                Text(
                    text = if (LanguageManager.isMarathi) titleMarathi else titleEnglish,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
                Text(
                    text = if (LanguageManager.isMarathi) titleEnglish else titleMarathi,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp
                    )
                )
            }
        }

        if (actionText != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoriesGridSection(onCategorySelected: (String) -> Unit) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        maxItemsInEachRow = 2
    ) {
        val categories = AgroRepository.categories
        categories.forEach { (catName, icon) ->
            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp)
                    .clickable { onCategorySelected(catName) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(12.dp),
                border = AssistChipDefaults.assistChipBorder(enabled = true, borderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                                shape = RoundedCornerShape(50)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = catName,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = catName,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    // Marathi translation helper
                    val localLabel = when (catName) {
                        "Soil Preparation" -> "जमीन मशागत"
                        "Sowing & Planting" -> "पेरणी व लागवड"
                        "Weeding & Cultivation" -> "खुरपणी व मशागत"
                        "Post-Harvest & Transport" -> "वाहतूक व वाहतूक अवजारे"
                        else -> "इतर यंत्रे"
                    }
                    Text(
                        text = localLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun MediaShortcutsRow(onNavigateToMedia: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { onNavigateToMedia() },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Reel design visual frame stack
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.Black, shape = RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.SmartDisplay,
                        contentDescription = "Video Demo",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column {
                    Text(
                        text = "1080p Tractor Field Demos",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "शेतात चालणारे अवजार बघा (रील्स स्वरूपात)",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "Browse Reels",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ProductFeaturedCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Visual implement stylized placeholder representation
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.08f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            )
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Draw machine aesthetic gearing details
                    drawCircle(
                        color = Color(0xFFFFB300).copy(alpha = 0.25f),
                        radius = size.width * 0.25f,
                        center = Offset(size.width * 0.5f, size.height * 0.5f),
                        style = Stroke(width = 4f)
                    )
                }

                Icon(
                    imageVector = product.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(36.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .background(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = product.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 8.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        lineHeight = 18.sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Bolt,
                        contentDescription = "Required Power",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "Power: ${product.hpRequired}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            IconButton(
                onClick = onClick,
                modifier = Modifier.testTag("featured_product_go_${product.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowRight,
                    contentDescription = "Open Details",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

@Composable
fun TrustBadgeFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TrustItem(icon = Icons.Default.Verified, title = "30+ Years Trust", subtitle = "अनुभव व विश्वास")
            TrustItem(icon = Icons.Default.Shield, title = "Heavy Steel", subtitle = "मजबूत बनावट")
            TrustItem(icon = Icons.Default.Star, title = "Best Service", subtitle = "उत्कृष्ट सेवा")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Govinda Agro Engineering • Manoj Champalal Lohar (Rathod)",
            style = MaterialTheme.typography.labelSmall.copy(
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            ),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun TrustItem(icon: ImageVector, title: String, subtitle: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = subtitle,
            color = MaterialTheme.colorScheme.secondary,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp)
        )
    }
}

@Composable
fun DigitalVisitingCardSection() {
    val context = LocalContext.current
    var isFrontSelected by remember { mutableStateOf(true) }

    val ownerPhone1 = "+919158726731"
    val ownerPhone2 = "+918208331593"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Section Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Digital Business Card",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
                Text(
                    text = "डिझिटल संपर्क व विझिटिंग कार्ड",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Medium
                    )
                )
            }

            // Tab switchers (Front / Back / Banner design)
            Row(
                modifier = Modifier
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Button(
                    onClick = { isFrontSelected = true },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFrontSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                        contentColor = if (isFrontSelected) Color.White else MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Agro / ॲग्रो", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { isFrontSelected = false },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isFrontSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                        contentColor = if (!isFrontSelected) Color.White else MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Welding / वेल्डिंग", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Interacting Simulated Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isFrontSelected) Color(0xFFFCF9F2) else Color(0xFF8B0000)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                if (isFrontSelected) {
                    // FRONT SIDE (Govinda Agro Engineering in Professional Cream Gold Theme)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "॥ श्री विश्वकर्मा प्रसन्न ॥",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFFBC6C25),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            )
                            Text(
                                text = "Govinda Agro",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF4A6B53),
                                    fontSize = 24.sp
                                )
                            )
                            Text(
                                text = "Engineering",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFBC6C25),
                                    fontSize = 16.sp
                                )
                            )
                        }

                        // Logo Circular Seal
                        Box(modifier = Modifier.size(52.dp)) {
                            GovindaLogo(
                                modifier = Modifier.fillMaxSize(),
                                isDarkTheme = false,
                                drawTextRing = true,
                                primaryColor = Color(0xFF4A6B53),
                                accentColor = Color(0xFFBC6C25)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Divider(color = Color(0xFF4A6B53).copy(alpha = 0.15f), thickness = 1.5.dp)

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "गोविंदा ॲग्रो इंजिनिअरिंग",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF8B0000),
                            fontSize = 21.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "आमच्याकडे ट्रॅक्टर ट्रॉली, पाण्याचे टँकर, पेरणी यंत्र, ट्रेलर, नांगर तयार व दुरुस्त करून मिळेल. योग्य व माफक दरात सेवा उपलब्ध!",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFF4A4A4A),
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 18.sp,
                            fontSize = 13.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = Color(0xFF4A6B53), modifier = Modifier.size(16.dp))
                            Text(
                                text = "Prop: Manoj Champalal Lohar (Rathod) - मनोज चंपालाल लोहार (राठोड)",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF333333))
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = Color(0xFF4A6B53), modifier = Modifier.size(16.dp))
                            Text(
                                text = "Phone 1: +91 91587 26731 / Phone 2: +91 82083 31593",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF333333))
                            )
                        }
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF4A6B53), modifier = Modifier.size(16.dp))
                            Text(
                                text = "पत्ता: M. D. Collage समोर, अमळनेर रोड, नरडाणा, ता. शिंदखेडा, जि. धुळे",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, color = Color(0xFF555555), fontSize = 11.2.sp)
                            )
                        }
                    }
                } else {
                    // BACK SIDE (Govinda Welding Works in Deep Maroon & Gold Banner Style)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "॥ श्री विश्वकर्मा प्रसन्न ॥",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFFFFCC00),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            )
                            Text(
                                text = "Govinda Welding",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    fontSize = 24.sp
                                )
                            )
                            Text(
                                text = "Works & Steel Fabrication",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFFCC00),
                                    fontSize = 14.sp
                                )
                            )
                        }

                        // Logo Circular Seal (drawn clean with White)
                        Box(modifier = Modifier.size(52.dp)) {
                            GovindaLogo(
                                modifier = Modifier.fillMaxSize(),
                                isDarkTheme = true,
                                drawTextRing = true,
                                primaryColor = Color.White,
                                accentColor = Color(0xFFFFCC00)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Divider(color = Color.White.copy(alpha = 0.25f), thickness = 1.5.dp)

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "गोविंदा वेल्डिंग वर्क्स व रोटर सर्व्हिस",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFFFCC00),
                            fontSize = 21.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "लोखंडी चॅनल गेट्स, रोलिंग शटर, बारीक पाईप खिडक्या, लोखंडी दरवाजा, रोटर सर्व्हिसिंग, बेअरिंग बसवणे व गॅस कटिंगचे सर्व कामे अचूकपणे व खात्रीशीर केली जातील.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color.White.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Medium,
                            lineHeight = 18.sp,
                            fontSize = 13.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = Color(0xFFFFCC00), modifier = Modifier.size(16.dp))
                            Text(
                                text = "चालक: मनोज चंपालाल लोहार (राठोड) (Lohar Brother Nardana)",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color.White)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = Color(0xFFFFCC00), modifier = Modifier.size(16.dp))
                            Text(
                                text = "संपर्क: +91 91587 26731 / +91 82083 31593",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color.White)
                            )
                        }
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFFFFCC00), modifier = Modifier.size(16.dp))
                            Text(
                                text = "पत्ता: जळगाव-धुळे हायवे - नरडाणा (MD कॉलेज समोर अमळनेर चौफुली)",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, color = Color(0xFFFFCC00), fontSize = 11.2.sp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Interacting buttons for instant sharing or dialing from the card
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Share Card button
            OutlinedButton(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Govinda Agro & Welding Works Card")
                        putExtra(Intent.EXTRA_TEXT, """
                            ॥ श्री विश्वकर्मा प्रसन्न ॥
                            
                            *गोविंदा ॲग्रो इंजिनिअरिंग व वेल्डिंग वर्क्स, नरडाणा*
                            मजबूत बनावट, रास्त किंमत!
                            
                            👤 प्रोप्रायटर: मनोज चंपालाल लोहार (राठोड)
                            📞 संपर्क म: +91 91587 26731 / 82083 31593
                            📍 पत्ता: M. D. Collage समोर, अमळनेर रोड, नरडाणा, ता. शिंदखेडा, जि. धुळे
                            
                            🛠️ उपलब्ध सेवा व यंत्र सामग्री:
                            • उत्कृष्ट दर्जाची हायड्रोलिक ट्रॅक्टर ट्रॉली 
                            • सुरक्षित व गंजरोधक पाण्याचे टँकर
                            • आधुनिक पेरणी यंत्र (Automatic Multi-Row Seed Drill)
                            • कठीण काळ्या मातीचे मजबूत पलटी नांगर
                            • लोखंडी रोलिंग शटर, गेट चॅनल व स्टील रेलिंग
                            • रोटर मशीन दुरुस्ती व आधुनिक गॅस कटिंग कामे
                            
                            आपल्या शेतीच्या उत्तम समृद्धीसाठी आजच संपर्क करा!
                        """.trimIndent())
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Share Business Card"))
                },
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                border = ButtonDefaults.outlinedButtonBorder.copy()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(imageVector = Icons.Default.Share, contentDescription = "Share", modifier = Modifier.size(16.dp))
                    Text("Share Card / पाठवा", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Quick Call button 2
            Button(
                onClick = {
                    val activePhone = if (isFrontSelected) ownerPhone1 else ownerPhone2
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$activePhone"))
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(imageVector = Icons.Default.Phone, contentDescription = "Call", modifier = Modifier.size(16.dp))
                    Text("Call Now / कॉल करा", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
