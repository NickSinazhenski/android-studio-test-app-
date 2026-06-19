package com.example.myapplication

import android.app.Application
import com.example.myapplication.di.AppContainer

class CustomersApplication : Application() {
    val appContainer = AppContainer()
}
