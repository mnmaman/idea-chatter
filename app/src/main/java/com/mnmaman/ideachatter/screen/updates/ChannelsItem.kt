package com.mnmaman.ideachatter.screen.updates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
fun ChannelItemDesign() {
    var isFollowing by remember { mutableStateOf(false) }

    Row(
        Modifier
            .fillMaxWidth()
            .padding(3.dp, 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(R.drawable.icon_image),
            "Channel Logo",
            Modifier.size(64.dp)
        )
        Spacer(Modifier.width(2.dp))

        Column {
            Text("Channel Name", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text("Description about channel", color = Color.Gray, fontSize = 12.sp)
        }

        Spacer(Modifier.weight(1f))

        Button(
            { isFollowing = !isFollowing },
            Modifier
                .height(36.dp),
            colors = ButtonDefaults.buttonColors(
                if (isFollowing) {
                    Color.Gray
                } else {
                    colorResource(R.color.app_secondary_color)
                }
            )
        ) {
            Text(
                if (isFollowing) {
                    "Following"
                } else {
                    "Follow"
                },
                color = Color.White

            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun ChannelsItem() {
    Column(Modifier.padding(12.dp, 8.dp)) {
        Text("Stay updates on topics that matter to you. The channels you follow will appear here.")

        Spacer(Modifier.height(16.dp))

        Text(
            "Find channels to follow",
            Modifier.padding(0.dp),
            Color.Gray,
            fontSize = 16.sp
        )

        var i = 0
        while (i < 5) {
            ChannelItemDesign()
            i++
        }

    }
}