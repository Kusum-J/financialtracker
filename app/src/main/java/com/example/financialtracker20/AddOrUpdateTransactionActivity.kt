package com.example.financialtracker20

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.financialtracker20.Transaction
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.*

class AddOrUpdateTransactionActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAmount: EditText
    private lateinit var categorySpinner: Spinner
    private lateinit var btnSave: Button

    private var transactions = mutableListOf<Transaction>()
    private var editingTransactionId: String? = null
    private var isEditing = false

    private val sharedPrefsKey = "transactions_data"
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_or_update_transaction)

        etName = findViewById(R.id.etTransactionName)
        etAmount = findViewById(R.id.etTransactionAmount)
        categorySpinner = findViewById(R.id.spinnerCategory) // Spinner for category selection
        btnSave = findViewById(R.id.btnSaveTransaction)

        sharedPreferences = getSharedPreferences("FinancialTrackerPrefs", MODE_PRIVATE)

        loadTransactions()  // Load saved transactions

        editingTransactionId = intent.getStringExtra("transaction_id")
        isEditing = editingTransactionId != null

        // Categories array
        val categories = arrayOf("Household", "Entertainment", "Education", "Rent", "Other")

        if (isEditing) {
            val transaction = transactions.find { it.id == editingTransactionId }
            if (transaction != null) {
                etName.setText(transaction.name)
                etAmount.setText(transaction.amount.toString())

                // Find category index and set it in the spinner
                val categoryIndex = categories.indexOf(transaction.category)
                categorySpinner.setSelection(categoryIndex) // Set the selected category
            }
        }

        // Set up the Spinner with categories
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        categorySpinner.adapter = adapter

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val amount = etAmount.text.toString().toDoubleOrNull()
            val category = categorySpinner.selectedItem.toString()

            if (name.isEmpty() || amount == null) {
                Toast.makeText(this, "Please enter valid transaction details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val transaction = Transaction(
                id = editingTransactionId ?: UUID.randomUUID().toString(),
                name = name,
                amount = amount,
                date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
                category = category // Include the category
            )

            if (isEditing) {
                val index = transactions.indexOfFirst { it.id == editingTransactionId }
                if (index != -1) {
                    transactions[index] = transaction
                }
            } else {
                transactions.add(transaction)
            }

            saveTransactions()
            finish()  // Close the activity and return to the previous screen
        }
    }

    private fun loadTransactions() {
        val json = sharedPreferences.getString(sharedPrefsKey, null)
        if (!json.isNullOrEmpty()) {
            val type = object : TypeToken<List<Transaction>>() {}.type
            transactions = Gson().fromJson(json, type)
        }
    }

    private fun saveTransactions() {
        val editor = sharedPreferences.edit()
        val json = Gson().toJson(transactions)
        editor.putString(sharedPrefsKey, json)
        editor.apply()
    }
}
