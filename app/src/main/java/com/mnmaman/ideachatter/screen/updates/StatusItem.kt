package com.mnmaman.ideachatter.screen.updates

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mnmaman.ideachatter.R

@Composable
fun CreateStatus() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            Image(
                painterResource(R.drawable.profile),
                "Profile Icon",
                Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Icon(
                painterResource(R.drawable.icon_add),
                "Add Icon",
                Modifier
                    .size(20.dp)
                    .align(Alignment.BottomEnd)
                    .padding(2.dp)
                    .background(
                        colorResource(R.color.app_secondary_color),
                        RoundedCornerShape(12.dp)
                    ),
                tint = Color.White
            )
        }

        Spacer(Modifier.width(12.dp))

        Column {
            Text("Our Idea", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(3.dp))
            Text("Tap to share current mindset", color = Color.Gray, fontSize = 16.sp)
        }
    }
}

@Composable
fun ReadStatus() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(10.dp, 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painterResource(R.drawable.profile),
            "Profile Icon",
            Modifier
                .size(48.dp)
                .padding(4.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(4.dp))

        Column {
            Text("Full Name", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text("Just Now", color = Color.Gray, fontSize = 13.sp)
        }

    }
}

@Composable
@Preview(showSystemUi = true)
fun StatusItem() {
    Column {
        CreateStatus()

        Spacer(Modifier.height(2.dp))

        Text(
            "Recent updates",
            Modifier.padding(12.dp, 4.dp),
            Color.Gray,
            fontSize = 16.sp
        )

        var i = 0
        while (i < 5) {
            ReadStatus()
            i++
        }

    }
}