package com.example.financialtracker20.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.financialtracker20.R
import com.example.financialtracker20.Transaction

class TransactionAdapter(
    private val transactions: List<Transaction>,
    private val onItemClick: (Transaction) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]

        holder.nameTextView.text = transaction.name
        holder.dateTextView.text = transaction.date
        holder.categoryTextView.text = transaction.category

        val amountText = "₹${transaction.amount}"
        holder.amountTextView.text = amountText

        if (transaction.amount >= 0) {
            holder.amountTextView.setTextColor(Color.parseColor("#4CAF50")) // green
        } else {
            holder.amountTextView.setTextColor(Color.parseColor("#F44336")) // red
        }

        holder.itemView.setOnClickListener {
            onItemClick(transaction)
        }
    }

    override fun getItemCount(): Int = transactions.size

    class TransactionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.transaction_name)
        val amountTextView: TextView = itemView.findViewById(R.id.transaction_amount)
        val dateTextView: TextView = itemView.findViewById(R.id.transaction_date)
        val categoryTextView: TextView = itemView.findViewById(R.id.transaction_category)
    }
}
