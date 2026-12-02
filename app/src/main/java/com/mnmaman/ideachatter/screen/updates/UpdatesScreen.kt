package com.mnmaman.ideachatter.screen.updates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mnmaman.ideachatter.R

@Composable
@Preview(showSystemUi = true)
fun UpdatesScreen() {
    val scrollState = rememberScrollState()

    Scaffold(floatingActionButton = {
        FloatingActionButton(
            {},
            Modifier.size(48.dp),
            containerColor = colorResource(R.color.app_secondary_color),
            contentColor = Color.White
        ) {
            Icon(painterResource(R.drawable.icon_camera), "Chat Icon", Modifier.size(28.dp))
        }
    }, topBar = { TopBar() }) {
        Column(
            Modifier
                .padding(it)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            Text(
                "Status",
                Modifier.padding(12.dp, 4.dp),
                colorResource(R.color.app_secondary_color),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
            StatusItem()
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = Color.Gray)

            Text(
                "Channels",
                Modifier.padding(12.dp, 4.dp),
                colorResource(R.color.app_secondary_color),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
            ChannelsItem()
            Spacer(Modifier.height(128.dp))
        }
    }
}