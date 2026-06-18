package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LanguageManager

@Composable
fun LanguageToggleCapsule(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = true
) {
    val activeColor = if (isDarkTheme) Color(0xFFFFCC00) else MaterialTheme.colorScheme.primary
    val inactiveColor = if (isDarkTheme) Color.White else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
    val bgColor = if (isDarkTheme) Color.White.copy(alpha = 0.15f) else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(bgColor, shape = RoundedCornerShape(20.dp))
            .clickable { LanguageManager.toggleLanguage() }
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .testTag("shared_language_toggle_capsule")
    ) {
        Text(
            text = "EN",
            fontSize = 11.sp,
            color = if (!LanguageManager.isMarathi) activeColor else inactiveColor,
            fontWeight = if (!LanguageManager.isMarathi) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = "•",
            color = (if (isDarkTheme) Color.White else MaterialTheme.colorScheme.onBackground).copy(alpha = 0.4f),
            modifier = Modifier.padding(horizontal = 4.dp),
            fontSize = 8.sp
        )
        Text(
            text = "मराठी",
            fontSize = 11.sp,
            color = if (LanguageManager.isMarathi) activeColor else inactiveColor,
            fontWeight = if (LanguageManager.isMarathi) FontWeight.Bold else FontWeight.Normal
        )
    }
}
