package com.example.myapplication.presentation

object MainContract {

    sealed interface Intent {
        data object Load : Intent
        data object AddClicked : Intent
        data class NameChanged(val value: String) : Intent
        data object OkClicked : Intent
    }

    data class State(
        val customers: List<CustomerUi> = emptyList(),
        val nameInput: String = "",
        val isAdding: Boolean = false,
        val statusText: String = "Customers list is empty"
    )

    data class CustomerUi(
        val id: Int,
        val name: String
    )

    sealed interface Effect {
        data class ShowMessage(val text: String) : Effect
    }
}
