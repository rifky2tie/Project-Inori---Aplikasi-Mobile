package com.example.fish_pendapat.data.dao

import androidx.room.*
import com.example.fish_pendapat.data.entity.TransferEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransferDao {
    @Insert
    suspend fun insert(transfer: TransferEntity)

    @Update
    suspend fun update(transfer: TransferEntity)

    @Delete
    suspend fun delete(transfer: TransferEntity)

    @Query("SELECT * FROM transfers ORDER BY createdAt DESC")
    fun getAllTransfers(): Flow<List<TransferEntity>>

    // Tambahkan ini untuk adapter
    @Query("SELECT * FROM transfers ORDER BY createdAt DESC")
    suspend fun getAllTransfersList(): List<TransferEntity>

    @Query("SELECT * FROM transfers WHERE id = :id")
    suspend fun getTransferById(id: Int): TransferEntity?
}