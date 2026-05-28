package com.example.fish_pendapat.data.api
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object imgApiClient {
    private const val BASE_URL = "https://pixabay.com/api/"

    val apiService: ApiServiceImg by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiServiceImg::class.java)
    }
}
