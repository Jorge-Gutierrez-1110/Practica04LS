package com.example.practica04ls

import java.io.Serializable

data class EventoDeportivo(
    val nombre: String,
    val disciplina: String,
    val capacidad: Int,
    val esVip: Boolean,
    val categoria: String
) : Serializable
