package com.example.fish_pendapat.data.api

import com.example.fish_pendapat.data.model.ModelImgResponse
import retrofit2.http.GET

interface ApiServiceImg {
    @GET("?key=53360793-082798ea0b112b42bb2ea7620&q=digital+payment&image_type=photo")
    suspend fun getPhotos(): ModelImgResponse
}
