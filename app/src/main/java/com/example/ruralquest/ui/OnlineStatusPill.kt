package com.example.ruralquest.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.R

@Composable
fun OnlineStatusPill(
    modifier: Modifier = Modifier,
    isOnline: Boolean = true,
    backgroundColor: Color = colorResource(id = R.color.online_green_bg),
    contentColor: Color = colorResource(id = R.color.online_green_text)
) {
    val statusText = if (isOnline) "Online" else "Offline"
    val bgColor = if (isOnline) backgroundColor else colorResource(id = R.color.red_primary).copy(alpha = 0.1f)
    val textColor = if (isOnline) contentColor else colorResource(id = R.color.red_primary)
    val iconRes = if (isOnline) R.drawable.ic_wifi_tethering else R.drawable.ic_offline

    Box(
        modifier = modifier
            .background(
                color = bgColor,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = statusText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}
