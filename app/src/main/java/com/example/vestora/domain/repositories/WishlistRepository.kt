package com.example.vestora.domain.repositories


import kotlinx.coroutines.flow.Flow

interface WishlistRepository {
    fun getWishlistProducts(): Flow<List<com.example.vestora.domain.model.Product>>
    suspend fun addToWishlist(product: com.example.vestora.domain.model.Product)
    suspend fun removeFromWishlist(productId: Int)
    suspend fun isInWishlist(productId: Int): Boolean
    suspend fun clearWishlist()
}
