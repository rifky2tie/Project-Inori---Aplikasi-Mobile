package com.example.fish_pendapat.data.model

data class TicketRequest(
    val transaction_id: String,
    val bank_name: String,
    val account_number: String,
    val recipient_name: String,
    val nominal: Double,
    val status: String = "SUCCESS"
)