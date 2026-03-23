package com.alejandrofi.Galeria.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImagenModel(
    val id: String,
    @SerialName("url") val imgUrl: String
)