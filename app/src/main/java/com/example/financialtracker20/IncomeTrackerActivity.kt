package com.example.financialtracker20

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class IncomeTrackerActivity : AppCompatActivity() {

    private lateinit var monthSpinner: Spinner
    private lateinit var fixedIncomeEditText: EditText
    private lateinit var variableIncomeEditText: EditText
    private lateinit var addIncomeButton: Button
    private lateinit var viewIncomeButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_income_tracker)

        monthSpinner = findViewById(R.id.monthSpinner)
        fixedIncomeEditText = findViewById(R.id.fixedIncomeEditText)
        variableIncomeEditText = findViewById(R.id.variableIncomeEditText)
        addIncomeButton = findViewById(R.id.btnAddIncome)
        viewIncomeButton = findViewById(R.id.btnViewIncome)

        val months = resources.getStringArray(R.array.months)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, months)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        monthSpinner.adapter = adapter

        addIncomeButton.setOnClickListener {
            val month = monthSpinner.selectedItem.toString()
            val fixedIncomeText = fixedIncomeEditText.text.toString()
            val variableIncomeText = variableIncomeEditText.text.toString()

            if (fixedIncomeText.isNotEmpty() && variableIncomeText.isNotEmpty()) {
                val fixedIncome = fixedIncomeText.toDouble()
                val variableIncome = variableIncomeText.toDouble()
                val totalIncome = fixedIncome + variableIncome

                val incomeEntry = IncomeEntry(totalIncome, fixedIncome, variableIncome, month)

                IncomeStorage.saveIncome(this, incomeEntry)

                Toast.makeText(this, "Income added for $month", Toast.LENGTH_SHORT).show()

                fixedIncomeEditText.text.clear()
                variableIncomeEditText.text.clear()
            } else {
                Toast.makeText(this, "Please fill in both income fields", Toast.LENGTH_SHORT).show()
            }
        }

        viewIncomeButton.setOnClickListener {
            val intent = Intent(this, ViewIncomeActivity::class.java)
            startActivity(intent)
        }
    }
}
