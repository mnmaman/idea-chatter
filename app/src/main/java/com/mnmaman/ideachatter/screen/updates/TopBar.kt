package com.mnmaman.ideachatter.screen.updates

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun TopBar() {
    var isSearching by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var showMenu by remember { mutableStateOf(false) }

    @Composable
    fun IconBtn(action: () -> Unit, icon: Int, name: String) {
        IconButton(onClick = action) {
            Icon(painterResource(icon), "$name Icon")
        }
    }

    @Composable
    fun MenuItem(name: String) {
        DropdownMenuItem({ Text(name) }, { showMenu = false })
    }

    @Composable
    fun MenuList() {
        IconButton({ showMenu = true }) {
            Icon(painterResource(R.drawable.icon_round_more), "More Icon")
            DropdownMenu(
                showMenu, { showMenu = false }) {
                MenuItem("Status Privacy")
                MenuItem("Create Channel")
                MenuItem("Settings")
            }
        }
    }

    Box(Modifier.fillMaxWidth()) {
        Column {
            Row {
                if (isSearching) {
                    TextField(
                        search, { search = it },
                        placeholder = { Text("Search") },
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.padding(start = 12.dp),
                        singleLine = true
                    )
                } else {
                    Text(
                        "Updates",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.app_secondary_color),
                        modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                    )
                }

                Spacer(Modifier.weight(1f))

                if (isSearching) {
                    IconBtn(
                        { isSearching = false; search = "" },
                        R.drawable.icon_close,
                        "Close"
                    )
                } else {
                    IconBtn({ }, R.drawable.icon_camera, "Camera")
                    IconBtn({ isSearching = true }, R.drawable.icon_search, "Search")
                    MenuList()
                }
            }
            HorizontalDivider()
        }
    }
}