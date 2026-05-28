package com.example.fish_pendapat.data.api

import com.example.fish_pendapat.data.model.ModelWord
import com.example.fish_pendapat.data.model.TicketRequest
import com.example.fish_pendapat.data.model.TokenRequest
import retrofit2.Response
import retrofit2.http.*

interface ApiServiceWord {
    @GET("token")
    suspend fun getToken(): List<ModelWord>

    // GET dengan filter meter
    @GET("token")
    suspend fun getToken(
        @Query("meter") meter: String
    ): List<ModelWord>

    // POST: Menambahkan data token baru
    @Headers("Prefer: return=representation")
    @POST("token")
    suspend fun insertToken(
        @Body data: TokenRequest
    ): List<ModelWord>

    // PATCH: Update data token
    @Headers("Prefer: return=representation")
    @PATCH("token")
    suspend fun updateToken(
        @Query("meter") meter: String,
        @Body data: TokenRequest
    ): List<ModelWord>

    // DELETE: Hapus data token
    @DELETE("token")
    suspend fun deleteToken(
        @Query("meter") meter: String
    )

    @POST("tickets")
    suspend fun insertTicket(
        @Body ticket: TicketRequest
    ): Response<Unit>

    @GET("tickets")
    suspend fun checkTicket(
        @Query("transaction_id") transactionId: String,
        @Query("select") select: String = "*"
    ): Response<List<TicketResponse>>
}
