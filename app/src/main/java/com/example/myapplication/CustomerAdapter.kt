package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.presentation.MainContract.CustomerUi

class CustomerAdapter : ListAdapter<CustomerUi, CustomerAdapter.CustomerViewHolder>(CustomerDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return CustomerViewHolder(view)
    }

    override fun onBindViewHolder(holder: CustomerViewHolder, position: Int) {
        val customer = getItem(position)
        holder.bind(customer)
    }

    class CustomerViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {
        private val userIdTextView = itemView.findViewById<TextView>(R.id.userIdTextView)
        private val userNameTextView = itemView.findViewById<TextView>(R.id.userNameTextView)

        fun bind(customer: CustomerUi) {
            userIdTextView.text = itemView.context.getString(R.string.user_id_format, customer.id)
            userNameTextView.text = customer.name
        }
    }
}

private class CustomerDiffCallback : DiffUtil.ItemCallback<CustomerUi>() {

    override fun areItemsTheSame(oldItem: CustomerUi, newItem: CustomerUi): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: CustomerUi, newItem: CustomerUi): Boolean {
        return oldItem == newItem
    }
}
