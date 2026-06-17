package com.example.financialtracker20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditTransactionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_transaction)

        val titleEditText = findViewById<EditText>(R.id.editTitle)
        val amountEditText = findViewById<EditText>(R.id.editAmount)


        val transactionTitle = intent.getStringExtra("transaction_title") ?: ""
        val transactionAmount = intent.getDoubleExtra("transaction_amount", 0.0)
        val transactionDate = intent.getStringExtra("transaction_date") ?: ""
        val transactionPosition = intent.getIntExtra("transaction_position", -1)


        titleEditText.setText(transactionTitle)
        amountEditText.setText(transactionAmount.toString())

        val updateButton = findViewById<Button>(R.id.btnUpdateTransaction)
        updateButton.setOnClickListener {
            val updatedTitle = titleEditText.text.toString()
            val updatedAmount = amountEditText.text.toString().toDoubleOrNull() ?: transactionAmount


            val resultIntent = Intent().apply {
                putExtra("updated_title", updatedTitle)
                putExtra("updated_amount", updatedAmount)
                putExtra("transaction_position", transactionPosition)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
