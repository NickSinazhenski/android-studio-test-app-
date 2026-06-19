package com.example.myapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.presentation.MainContract.Effect
import com.example.myapplication.presentation.MainContract.Intent
import com.example.myapplication.presentation.MainContract.State
import com.example.myapplication.presentation.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels {
        (application as CustomersApplication).appContainer.mainViewModelFactory
    }

    private lateinit var adapter: CustomerAdapter
    private lateinit var btnAdd: Button
    private lateinit var etName: EditText
    private lateinit var btnOk: Button
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("LIFECYCLE", "MainActivity onCreate")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnAdd = findViewById(R.id.btnAdd)
        etName = findViewById(R.id.etName)
        btnOk = findViewById(R.id.btnOk)
        statusTextView = findViewById(R.id.statusTextView)

        val usersRecyclerView = findViewById<RecyclerView>(R.id.usersRecyclerView)
        usersRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CustomerAdapter()
        usersRecyclerView.adapter = adapter

        bindClicks()
        observeMvi()
    }

    private fun bindClicks() {
        etName.doAfterTextChanged { text ->
            viewModel.accept(Intent.NameChanged(text?.toString().orEmpty()))
        }

        btnAdd.setOnClickListener {
            viewModel.accept(Intent.AddClicked)
        }

        btnOk.setOnClickListener {
            viewModel.accept(Intent.OkClicked)
        }
    }

    private fun observeMvi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collect(::render)
                }
                launch {
                    viewModel.effect.collect(::handleEffect)
                }
            }
        }
    }

    private fun render(state: State) {
        statusTextView.text = state.statusText
        btnAdd.visibility = if (state.isAdding) View.GONE else View.VISIBLE
        etName.visibility = if (state.isAdding) View.VISIBLE else View.GONE
        btnOk.visibility = if (state.isAdding) View.VISIBLE else View.GONE

        if (etName.text.toString() != state.nameInput) {
            etName.setText(state.nameInput)
            etName.setSelection(etName.text.length)
        }

        if (state.isAdding) {
            etName.requestFocus()
        }

        adapter.submitList(state.customers)
    }

    private fun handleEffect(effect: Effect) {
        when (effect) {
            is Effect.ShowMessage -> Toast.makeText(this, effect.text, Toast.LENGTH_SHORT).show()
        }
    }
}
