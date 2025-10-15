package com.github.eduardojads.listas.repository

import com.github.eduardojads.listas.models.Publisher

val Asmodee = Publisher("Asmodee")
val Devir = Publisher("Devir")
val PaperGames = Publisher("PaperGames")

fun getAllPublishers(): List<Publisher> {
    return listOf(
        Asmodee,
        Devir,
        PaperGames
    )
}