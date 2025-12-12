package com.example.levelupgamer_.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.levelupgamer_.R

@Composable
fun LogoComponent(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.logo_gamer),
        contentDescription = "Logo de Level Up Gamer",
        modifier = modifier.size(250.dp)
    )
}
