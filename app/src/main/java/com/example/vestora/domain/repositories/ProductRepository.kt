package com.example.vestora.domain.repositories


import com.example.vestora.domain.model.CategoryItem
import com.example.vestora.domain.model.Product
import com.example.vestora.domain.util.Result


interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
    suspend fun searchProducts(query: String): Result<List<Product>>
    suspend fun getCategories(): Result<List<CategoryItem>>
    suspend fun getProductsByCategory(category: String): Result<List<Product>>
}
