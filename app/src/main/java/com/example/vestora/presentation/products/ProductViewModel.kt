package com.example.vestora.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vestora.data.remote.model.Product
import com.example.vestora.data.remote.model.CategoryItem
import com.example.vestora.domain.usecase.GetCategoriesUseCase
import com.example.vestora.domain.usecase.GetProductsByCategoryUseCase
import com.example.vestora.domain.usecase.GetProductsUseCase
import com.example.vestora.domain.usecase.SearchProductsUseCase
import com.example.vestora.domain.util.Result as CustomResult
import com.example.vestora.domain.util.onFailure
import com.example.vestora.domain.util.onSuccess
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getProductsByCategoryUseCase: GetProductsByCategoryUseCase,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _productsState = MutableStateFlow<CustomResult<List<Product>>>(CustomResult.Idle)
    val productsState: StateFlow<CustomResult<List<Product>>> = _productsState.asStateFlow()

    private val _categoriesState = MutableStateFlow<CustomResult<List<CategoryItem>>>(CustomResult.Idle)
    val categoriesState: StateFlow<CustomResult<List<CategoryItem>>> = _categoriesState.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _profilePhotoUrl = MutableStateFlow<String?>(null)
    val profilePhotoUrl: StateFlow<String?> = _profilePhotoUrl.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadProducts()
        loadCategories()
        loadUserProfilePhoto()
    }

    private fun loadUserProfilePhoto() {
        val currentUser = firebaseAuth.currentUser
        _profilePhotoUrl.value = currentUser?.photoUrl?.toString()
    }

    fun loadProducts() {
        _productsState.value = CustomResult.Loading
        viewModelScope.launch {
            getProductsUseCase()
                .onSuccess { list ->
                    _productsState.value = CustomResult.Success(list)
                }
                .onFailure { exception ->
                    _productsState.value = CustomResult.Failure(exception.message ?: "Unknown error")
                }
        }
    }

    fun retryLoading() {
        loadProducts()
    }

    fun searchProducts(query: String) {
        searchJob?.cancel()
        _selectedCategory.value = null

        searchJob = viewModelScope.launch {
            delay(300)
            _productsState.value = CustomResult.Loading
            searchProductsUseCase(query)
                .onSuccess { list ->
                    _productsState.value = CustomResult.Success(list)
                }
                .onFailure { exception ->
                    _productsState.value = CustomResult.Failure(exception.message ?: "Unknown error")
                }
        }
    }

    private fun loadCategories() {
        _categoriesState.value = CustomResult.Loading
        viewModelScope.launch {
            getCategoriesUseCase()
                .onSuccess { list ->
                    _categoriesState.value = CustomResult.Success(list)
                }
                .onFailure { exception ->
                    _categoriesState.value = CustomResult.Failure(exception.message ?: "Unknown error")
                }
        }
    }

    fun filterByCategory(categorySlug: String) {
        _selectedCategory.value = categorySlug
        _productsState.value = CustomResult.Loading
        viewModelScope.launch {
            getProductsByCategoryUseCase(categorySlug)
                .onSuccess { list ->
                    _productsState.value = CustomResult.Success(list)
                }
                .onFailure { exception ->
                    _productsState.value = CustomResult.Failure(exception.message ?: "Unknown error")
                }
        }
    }

    fun clearCategoryFilter() {
        _selectedCategory.value = null
        loadProducts()
    }
}