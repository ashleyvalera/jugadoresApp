package com.example.jugadoresapp

import kotlinx.serialization.Serializable

@Serializable
data class Team(
    val nombre: String,
    val ciudad: String,
    val pais: String,
    val estadio: String,
    val fundacion: Int,
    val titulos_liga: Int,
    val entrenador: String,
    val color_primario: String,
    val descripcion: String,
    val logo: String
)
