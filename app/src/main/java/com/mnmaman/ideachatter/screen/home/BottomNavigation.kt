package com.mnmaman.ideachatter.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mnmaman.ideachatter.R

@Composable
@Preview(showSystemUi = true)
fun BottomNavigation() {
    BottomAppBar(tonalElevation = 12.dp, containerColor = Color.White) {
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
            BottomNavIcon(R.drawable.icon_chat, "Chats")
            BottomNavIcon(R.drawable.icon_support, "Updates")
            BottomNavIcon(R.drawable.icon_phone, "Calls")
            BottomNavIcon(R.drawable.icon_groups, "Community")
        }
    }
}

@Composable
fun BottomNavIcon(icon: Int, name: String) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = "$name Icon",
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.height(2.dp))
        Text(name, fontWeight = FontWeight.Bold)
    }
}