package com.example.kotline_commerceapplication.Data.DataSource

import com.example.kotline_commerceapplication.Domain.Models.ProductItem
import com.example.kotline_commerceapplication.Domain.Models.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Path


interface ProductsApiService {
    @GET("products")
    suspend fun getProducts(): ProductResponse


    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: String
    ): ProductItem

}