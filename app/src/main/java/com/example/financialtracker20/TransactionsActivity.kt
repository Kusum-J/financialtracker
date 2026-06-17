package com.example.financialtracker20

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.ItemTouchHelper
import com.example.financialtracker20.adapters.TransactionAdapter
import com.example.financialtracker20.storage.TransactionStorage

class TransactionsActivity : AppCompatActivity() {

    private lateinit var transactionsRecyclerView: RecyclerView
    private lateinit var addTransactionButton: Button
    private lateinit var adapter: TransactionAdapter
    private lateinit var transactions: MutableList<Transaction>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transactions)

        transactionsRecyclerView = findViewById(R.id.transactionsRecyclerView)
        addTransactionButton = findViewById(R.id.btnAddTransaction)

        transactionsRecyclerView.layoutManager = LinearLayoutManager(this)

        transactions = TransactionStorage.loadTransactions(this).toMutableList()

        adapter = TransactionAdapter(transactions) { transaction ->
            val intent = Intent(this, AddTransactionActivity::class.java)
            intent.putExtra("transaction_id", transaction.id) // Pass ID to the edit screen
            startActivity(intent)
        }
        transactionsRecyclerView.adapter = adapter

        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder
            ): Boolean {
                return false // We don't need move functionality
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val transaction = transactions[position]

                // Remove item from the list
                transactions.removeAt(position)
                adapter.notifyItemRemoved(position)

                // Save updated list to SharedPreferences
                TransactionStorage.saveTransactions(this@TransactionsActivity, transactions)

                Toast.makeText(this@TransactionsActivity, "${transaction.name} deleted", Toast.LENGTH_SHORT).show()
            }
        }

        val itemTouchHelper = ItemTouchHelper(itemTouchHelperCallback)
        itemTouchHelper.attachToRecyclerView(transactionsRecyclerView)

        addTransactionButton.setOnClickListener {
            val intent = Intent(this, AddTransactionActivity::class.java)
            startActivity(intent)
        }
    }
}
