package com.example.kotline_commerceapplication.Domain.Models

import kotlinx.serialization.Serializable

@Serializable
data class CategoriesResponse(
    val categories: List<Category>
)

@Serializable
data class Category(
    val id: String,
    val name: String,
    val description: String,
    val coverPictureUrl: String
)