package com.example.vestora.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class CategoryItem(
    val slug: String,
    val name: String,
    val url: String
)
