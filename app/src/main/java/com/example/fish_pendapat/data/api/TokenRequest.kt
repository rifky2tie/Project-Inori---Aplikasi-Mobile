package com.example.fish_pendapat.data.model

import com.google.gson.annotations.SerializedName

data class TokenRequest(
    @SerializedName("meter")
    val meter: String,

    @SerializedName("customer_name")
    val customer_name: String = "",

    @SerializedName("tarif_daya")
    val tarif_daya: String = "",

    @SerializedName("token")
    val token: String = "",

    @SerializedName("kwh")
    val kwh: String = "",

    @SerializedName("nominal")
    val nominal: Int
)