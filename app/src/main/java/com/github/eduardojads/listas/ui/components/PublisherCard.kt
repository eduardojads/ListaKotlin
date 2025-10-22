package com.github.eduardojads.listas.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.github.eduardojads.listas.models.Publisher

@Composable
fun PublisherCard(
    publisher: Publisher,
    onClick: ((Publisher) -> Unit)? = null
) {

    Card(
        shape = CircleShape,
        modifier = Modifier
            .size(100.dp)
            .clickable(enabled = onClick != null) { onClick?.invoke(publisher) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardColors(contentColor = publisher.backGroundColor, containerColor = publisher.backGroundColor, disabledContentColor = publisher.backGroundColor, disabledContainerColor = publisher.backGroundColor)
    ) {
        Column (
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            //Text(publisher.name)
            Image(
                painter = painterResource(publisher.imageId),
                contentDescription = publisher.name,
                modifier = Modifier.size(96.dp)
            )
        }
    }
}