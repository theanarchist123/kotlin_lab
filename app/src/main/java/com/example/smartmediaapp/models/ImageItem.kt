package com.example.smartmediaapp.models

import java.io.Serializable

data class ImageItem(
    val name: String,
    val category: String,
    val description: String,
    val resourceId: Int
) : Serializable
