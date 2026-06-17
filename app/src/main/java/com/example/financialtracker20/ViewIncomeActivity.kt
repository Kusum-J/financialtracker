package com.example.financialtracker20

import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.financialtracker20.adapters.IncomeAdapter

class ViewIncomeActivity : AppCompatActivity() {

    private lateinit var incomeContainer: LinearLayout
    private var incomeList = mutableListOf<IncomeEntry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_income)

        incomeContainer = findViewById(R.id.incomeContainer)

        incomeList = IncomeStorage.loadIncome(this).toMutableList()

        // Initial population of income entries using IncomeAdapter
        populateIncomeList()

    }

    private fun populateIncomeList() {
        // Create a new adapter with updated income list
        val adapter = IncomeAdapter(incomeList, incomeContainer) { index ->

            incomeList.removeAt(index)

            IncomeStorage.saveAllIncome(this, incomeList)

            populateIncomeList()
        }

        incomeContainer.removeAllViews()


        adapter.updateIncomeList()
    }
}
