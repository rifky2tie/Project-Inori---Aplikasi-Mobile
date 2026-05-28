package com.example.fish_pendapat.network

import com.example.fish_pendapat.data.model.TicketRequest
import com.example.fish_pendapat.data.api.TicketResponse
import retrofit2.http.*
import retrofit2.Response

interface SupabaseApi {

    @POST("rest/v1/tickets")
    suspend fun insertTicket(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Header("Content-Type") contentType: String = "application/json",
        @Body body: TicketRequest
    ): Response<Unit>

    @GET("rest/v1/tickets")
    suspend fun checkTicket(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("transaction_id") transactionId: String,
        @Query("select") select: String = "*"
    ): Response<List<TicketResponse>>
}
