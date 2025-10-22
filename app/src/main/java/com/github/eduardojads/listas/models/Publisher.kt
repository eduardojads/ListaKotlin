package com.github.eduardojads.listas.models

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class Publisher (
    val name: String,
    @DrawableRes val imageId: Int,
    val backGroundColor: Color = Color.LightGray
)