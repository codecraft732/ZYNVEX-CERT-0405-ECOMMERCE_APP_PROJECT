package com.example.vestora.domain.usecase

import com.example.vestora.data.remote.model.CategoryItem
import com.example.vestora.domain.repositories.ProductRepository
import com.example.vestora.domain.util.Result
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Result<List<CategoryItem>> {
        return repository.getCategories()
    }
}
