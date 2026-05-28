package com.example.fish_pendapat.utils

object TransactionUtil {

    fun generateTransactionId(): String {
        return "TXN-${System.currentTimeMillis()}"
    }
}