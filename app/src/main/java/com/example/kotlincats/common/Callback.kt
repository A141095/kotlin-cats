package com.example.kotlincats

interface Callback<T> {
    fun onSuccess(data: T)
    fun onError(error: Throwable)
}