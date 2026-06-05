package com.example.practicadelsdksupabaselistview.Models

import kotlinx.serialization.Serializable

@Serializable
data class Alumno(
    val id: Long,
    val created_at: String? = null,
    val nombres: String? = null,
    val correo: String? = null,
    val telefono: String? = null,
    val paralelo: String? = null,
    val foto: String? = null
)
