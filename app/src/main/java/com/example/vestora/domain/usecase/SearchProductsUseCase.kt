package com.example.vestora.domain.usecase

import com.example.vestora.data.remote.model.Product
import com.example.vestora.domain.repositories.ProductRepository
import com.example.vestora.domain.util.Result
import javax.inject.Inject

class SearchProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String): Result<List<Product>> {
        return if (query.isBlank()) {
            // If query is empty, return all products
            repository.getProducts()
        } else {
            // Otherwise, search with the query
            repository.searchProducts(query)
        }
    }
}
