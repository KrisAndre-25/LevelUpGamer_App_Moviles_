package com.example.levelupgamer_.data

import androidx.room.*
import com.example.levelupgamer_.model.CartItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items")
    fun getAllItems(): Flow<List<CartItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartItem)

    @Update
    suspend fun update(item: CartItem)

    @Query("DELETE FROM cart_items WHERE id = :itemId")
    suspend fun delete(itemId: String)

    @Query("DELETE FROM cart_items")
    suspend fun deleteAll()

    @Query("SELECT * FROM cart_items WHERE id = :itemId")
    suspend fun getItem(itemId: String): CartItem?
}
