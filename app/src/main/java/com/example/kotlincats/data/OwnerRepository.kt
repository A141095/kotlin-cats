package com.example.kotlincats.data

import com.example.kotlincats.common.Callback
import com.example.kotlincats.data.model.Owner

interface OwnerRepository {
    fun get(callback: Callback<List<Owner>>)
}