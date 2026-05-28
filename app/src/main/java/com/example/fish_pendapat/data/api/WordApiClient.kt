package com.example.fish_pendapat.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object WordApiClient {

    private const val BASE_URL = "https://yedvsftqdrygqlijozri.supabase.co/rest/v1/"
    private const val API_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InllZHZzZnRxZHJ5Z3FsaWpvenJpIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjM3NzgyNjksImV4cCI6MjA3OTM1NDI2OX0.8e7QvqF9QCwQ7lngwd2btuSIq9epafn42oX8s8O78QQ"

    private val client = OkHttpClient.Builder().addInterceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("apikey", API_KEY)
            .addHeader("Authorization", "Bearer $API_KEY")
            .addHeader("Content-Type", "application/json")

            .addHeader("Cache-Control", "no-cache")
            .addHeader("Prefer", "count=exact")
            .build()
        chain.proceed(request)
    }.addInterceptor(HttpLoggingInterceptor().apply {
        setLevel(HttpLoggingInterceptor.Level.BODY)
    }).build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: ApiServiceWord = retrofit.create(ApiServiceWord::class.java)
}
