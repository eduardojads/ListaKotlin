package com.github.eduardojads.listas.repository

import com.github.eduardojads.listas.models.Products

fun getAllProducts(): List<Products> {
    return listOf(
        Products("Azul", listOf(Asmodee)),
        Products("Ticket to Ride", listOf(Asmodee))
    )
}