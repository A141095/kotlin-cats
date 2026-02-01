package com.example.kotlincats.domain

import com.example.kotlincats.common.Callback
import com.example.kotlincats.data.OwnerRepository
import com.example.kotlincats.data.model.Owner

class  MainUseCases(private val ownerRepository: OwnerRepository): MainFacade {
    override fun loadGroupedCats(callback: Callback<Any>) {
        ownerRepository.get(object: Callback<List<Owner>> {
            override fun onSuccess(data: List<Owner>) {
                // TODO: manipulate data as appropriate and feed into callback
                callback.onSuccess(data)
            }

            override fun onError(error: Throwable) {
                callback.onError(error)
            }
        })
    }
}
