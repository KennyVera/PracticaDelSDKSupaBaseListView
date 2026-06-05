package com.example.practicadelsdksupabaselistview.Models

import kotlinx.serialization.Serializable

@Serializable
data class Materia(
    val id: Long,
    val created_at: String? = null,
    val nombre: String? = null,
    val nivel: Int? = null
)
