package com.example.vestora.data.repositoryimplementation

import com.example.vestora.domain.model.Product
import com.example.vestora.data.local.dao.WishlistDao
import com.example.vestora.domain.repositories.WishlistRepository
import kotlinx.coroutines.flow.Flow

class WishlistRepositoryImpl(
    private val wishlistDao: WishlistDao
) : WishlistRepository {
    
    override fun getWishlistProducts(): Flow<List<Product>> {
        return wishlistDao.getAllWishlistItems()
    }

    override suspend fun addToWishlist(product: com.example.vestora.domain.model.Product) {
        wishlistDao.insertWishlistItem(product)
    }

    
    override suspend fun removeFromWishlist(productId: Int) {
        wishlistDao.deleteWishlistItem(productId)
    }
    
    override suspend fun isInWishlist(productId: Int): Boolean {
        return wishlistDao.isInWishlist(productId)
    }
    
    override suspend fun clearWishlist() {
        wishlistDao.clearWishlist()
    }
}
