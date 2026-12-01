package com.example.kotline_commerceapplication.Data.DataSource

import com.example.kotline_commerceapplication.Domain.Models.CategoriesResponse
import retrofit2.http.GET

interface CategoriesApiService {

    @GET("categories")
    suspend fun getCategories(): CategoriesResponse
}