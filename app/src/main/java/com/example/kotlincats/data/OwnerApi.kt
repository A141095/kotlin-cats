package com.example.kotlincats.data

import com.example.kotlincats.data.model.Owner
import retrofit2.Call
import retrofit2.http.GET

interface OwnerApi {
    @GET("people.json")
    fun getOwners(): Call<List<Owner>>
}