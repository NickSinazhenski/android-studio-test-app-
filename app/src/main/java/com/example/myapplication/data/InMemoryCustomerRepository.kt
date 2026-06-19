package com.example.myapplication.data

import com.example.myapplication.domain.Customer

class InMemoryCustomerRepository : CustomerRepository {

    private var nextId = 1
    private val customers = mutableListOf<Customer>()

    override fun customers(): List<Customer> = customers.toList()

    override fun addCustomer(name: String): List<Customer> {
        customers += Customer(
            id = nextId++,
            name = name.trim()
        )
        return customers()
    }
}
