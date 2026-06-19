package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.CustomerInteractor
import com.example.myapplication.presentation.MainContract.Effect
import com.example.myapplication.presentation.MainContract.Intent
import com.example.myapplication.presentation.MainContract.State
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val customerInteractor: CustomerInteractor
) : ViewModel() {

    private val intents = Channel<Intent>(Channel.UNLIMITED)

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    init {
        viewModelScope.launch {
            intents.receiveAsFlow().collect(::handleIntent)
        }

        accept(Intent.Load)
    }

    fun accept(intent: Intent) {
        viewModelScope.launch {
            intents.send(intent)
        }
    }

    private suspend fun handleIntent(intent: Intent) {
        when (intent) {
            Intent.Load -> loadCustomers()
            Intent.AddClicked -> {
                _state.value = MainReducer.addClicked(_state.value)
            }
            is Intent.NameChanged -> {
                _state.value = MainReducer.nameChanged(_state.value, intent.value)
            }
            Intent.OkClicked -> addCustomer()
        }
    }

    private fun loadCustomers() {
        _state.value = MainReducer.customersLoaded(
            previous = _state.value,
            customers = customerInteractor.loadCustomers()
        )
    }

    private suspend fun addCustomer() {
        val name = _state.value.nameInput.trim()
        if (name.isEmpty()) {
            _effect.emit(Effect.ShowMessage("Enter customer name"))
            return
        }

        val customers = customerInteractor.addCustomer(name)
        _state.value = MainReducer.customerAdded(_state.value, customers)
        _effect.emit(Effect.ShowMessage("Customer added"))
    }
}
