package com.example.myapplication.domain

import com.example.myapplication.data.CustomerRepository

class CustomerInteractor(
    private val repository: CustomerRepository
) {
    fun loadCustomers(): List<Customer> = repository.customers()

    fun addCustomer(name: String): List<Customer> =
        repository.addCustomer(name)
}
