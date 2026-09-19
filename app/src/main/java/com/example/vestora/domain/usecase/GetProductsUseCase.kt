package com.example.vestora.domain.usecase


import com.example.vestora.data.remote.model.Product
import com.example.vestora.domain.repositories.ProductRepository
import com.example.vestora.domain.util.Result
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Result<List<Product>> {
        return repository.getProducts()
    }
}
