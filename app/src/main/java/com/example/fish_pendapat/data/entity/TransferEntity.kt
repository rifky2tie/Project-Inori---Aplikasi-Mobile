package com.example.fish_pendapat.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transfers")
data class TransferEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val transactionId: String, //bukti transaksi
    val bankName: String,
    val accountNumber: String,
    val nominal: Double,
    val recipientName: String,
    val createdAt: Long,
    val qrData: String //data yang di-encode ke QR
)