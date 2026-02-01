package com.example.kotlincats.domain

import com.example.kotlincats.common.Callback

interface MainFacade {
    fun loadGroupedCats(callback: Callback<Any>)
}