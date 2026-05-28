package com.example.fish_pendapat.data.model



data class ModelImg(
    val id: Int,
    val user: String,
    val webformatURL: String
)
data class ModelImgResponse(
    val hits: List<ModelImg>
)