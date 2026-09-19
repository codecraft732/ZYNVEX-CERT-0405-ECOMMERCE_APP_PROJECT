package com.example.vestora.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.vestora.data.remote.model.Product
import com.example.vestora.data.local.converter.StringListConverter
import com.example.vestora.data.local.dao.WishlistDao

@Database(
    entities = [Product::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class EcoMartDatabase : RoomDatabase() {
    abstract fun wishlistDao(): WishlistDao
}
