package com.example.fish_pendapat

import java.util.Date

data class TransactionModel(
    val title: String, // Nama penerima/pengirim (misal: Junaedi)
    val description: String, // Jenis transaksi (misal: QR Payment, Bank Transfer)
    val date: String, // Tanggal (misal: 5 Jul 2023)
    val amount: String, // Jumlah uang (misal: -Rp75.000, +Rp345.000)
    val status: String, // Status (misal: Success, Failed)
    val iconResId: Int // Resource ID untuk ikon (misal: R.drawable.transfer_icon)
)
