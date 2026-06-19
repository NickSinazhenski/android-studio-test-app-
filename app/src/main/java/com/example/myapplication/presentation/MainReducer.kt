package com.example.myapplication.presentation

import com.example.myapplication.domain.Customer
import com.example.myapplication.presentation.MainContract.CustomerUi
import com.example.myapplication.presentation.MainContract.State

object MainReducer {

    fun customersLoaded(previous: State, customers: List<Customer>): State =
        previous.copy(
            customers = customers.toUi(),
            statusText = statusFor(customers)
        )

    fun addClicked(previous: State): State =
        previous.copy(isAdding = true)

    fun nameChanged(previous: State, value: String): State =
        previous.copy(nameInput = value)

    fun customerAdded(previous: State, customers: List<Customer>): State =
        previous.copy(
            customers = customers.toUi(),
            nameInput = "",
            isAdding = false,
            statusText = statusFor(customers)
        )

    private fun List<Customer>.toUi(): List<CustomerUi> =
        map { customer ->
            CustomerUi(
                id = customer.id,
                name = customer.name
            )
        }

    private fun statusFor(customers: List<Customer>): String =
        if (customers.isEmpty()) {
            "Customers list is empty"
        } else {
            "Customers in list: ${customers.size}"
        }
}
