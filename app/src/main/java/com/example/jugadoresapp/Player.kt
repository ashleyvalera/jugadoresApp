package com.example.jugadoresapp

import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val nombre: String,
    val edad: Int,
    val pais: String,
    val equipo: String,
    val posicion: String,
    val goles: Int,
    val asistencias: Int,
    val altura: String,
    val peso: String,
    val foto: String
)
