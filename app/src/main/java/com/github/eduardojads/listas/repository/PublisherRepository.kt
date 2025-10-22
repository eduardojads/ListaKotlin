package com.github.eduardojads.listas.repository

import androidx.compose.ui.graphics.Color
import com.github.eduardojads.listas.R
import com.github.eduardojads.listas.models.Publisher

val Asmodee = Publisher("Asmodee", R.drawable.asmodee, Color.White)
val Devir = Publisher("Devir", R.drawable.devir, Color(0xFF141E46))
val PaperGames = Publisher("PaperGames", R.drawable.papergames)

fun getAllPublishers(): List<Publisher> {
    return listOf(
        Asmodee,
        Devir,
        PaperGames,

    )
}