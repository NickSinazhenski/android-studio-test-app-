package com.example.myapplication.data

import com.example.myapplication.domain.Customer

interface CustomerRepository {
    fun customers(): List<Customer>
    fun addCustomer(name: String): List<Customer>
}
