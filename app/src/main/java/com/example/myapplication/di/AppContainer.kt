package com.example.myapplication.di

import com.example.myapplication.data.CustomerRepository
import com.example.myapplication.data.InMemoryCustomerRepository
import com.example.myapplication.domain.CustomerInteractor
import com.example.myapplication.presentation.MainViewModelFactory

class AppContainer {
    private val customerRepository: CustomerRepository = InMemoryCustomerRepository()
    private val customerInteractor = CustomerInteractor(customerRepository)

    val mainViewModelFactory = MainViewModelFactory(customerInteractor)
}
