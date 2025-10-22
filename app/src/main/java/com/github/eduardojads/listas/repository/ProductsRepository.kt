package com.github.eduardojads.listas.repository

import com.github.eduardojads.listas.models.Products
import com.github.eduardojads.listas.models.Publisher

fun getAllProducts(): List<Products> {
    return listOf(
        Products("Azul", listOf(Asmodee)),
        Products("Ticket to Ride", listOf(Asmodee)),
        Products("Tripulação: Em busca do Nono Planeta", listOf(Devir))
    )
}

fun getBy(publisher: Publisher) : List<Products>{
    return getAllProducts().filter {
        it.publisher.contains(publisher) }
}

fun getNameBy(name: String) : List<Products> {
    return getAllProducts().filter { it.name.startsWith(prefix = name, ignoreCase = true)}
}