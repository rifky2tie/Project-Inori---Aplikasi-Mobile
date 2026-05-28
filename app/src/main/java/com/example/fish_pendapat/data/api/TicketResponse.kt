package com.example.fish_pendapat.data.api

data class TicketResponse(
    val transactionId: String,
    val recipient_name: String,
    val nominal: Double,
    val status: String
)
