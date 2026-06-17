package com.example.financialtracker20

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.financialtracker20.Transaction
import com.example.financialtracker20.storage.TransactionStorage
import java.text.SimpleDateFormat
import java.util.*

class AddTransactionActivity : AppCompatActivity() {

    private lateinit var titleEditText: EditText
    private lateinit var amountEditText: EditText
    private lateinit var dateEditText: EditText
    private lateinit var categorySpinner: Spinner
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_transaction)

        titleEditText = findViewById(R.id.etTransactionName)
        amountEditText = findViewById(R.id.etTransactionAmount)
        dateEditText = findViewById(R.id.etTransactionDate)
        categorySpinner = findViewById(R.id.spinnerCategory)
        saveButton = findViewById(R.id.btnSaveTransaction)

        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        dateEditText.setText(currentDate)

        val categories = arrayOf("Household", "Entertainment", "Education", "Rent", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        categorySpinner.adapter = adapter

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val amountText = amountEditText.text.toString()
            val date = dateEditText.text.toString()
            val category = categorySpinner.selectedItem.toString()

            if (title.isNotEmpty() && amountText.isNotEmpty() && date.isNotEmpty()) {
                val amount = amountText.toDouble()
                val newTransaction = Transaction(UUID.randomUUID().toString(), title, amount, date, category)

                // Load existing transactions or initialize an empty list if none exist
                val transactionList = TransactionStorage.loadTransactions(this).toMutableList()

                // Add the new transaction
                transactionList.add(newTransaction)

                // Save the updated list to SharedPreferences
                TransactionStorage.saveTransactions(this, transactionList)

                // Display a confirmation message
                Toast.makeText(this, "Transaction added successfully", Toast.LENGTH_SHORT).show()
                finish() // Close the activity after saving
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
