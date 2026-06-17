package com.example.financialtracker20.adapters

import android.view.LayoutInflater
import android.widget.TextView
import android.widget.LinearLayout
import com.example.financialtracker20.R
import com.example.financialtracker20.IncomeEntry

class IncomeAdapter(
    private val incomeEntries: List<IncomeEntry>,
    private val container: LinearLayout,
    private val onDelete: (Int) -> Unit
) {

    fun updateIncomeList() {
        container.removeAllViews()

        for ((index, incomeEntry) in incomeEntries.withIndex()) {
            val incomeView = LayoutInflater.from(container.context)
                .inflate(R.layout.item_income, container, false)

            val monthTextView: TextView = incomeView.findViewById(R.id.monthTextView)
            val fixedIncomeTextView: TextView = incomeView.findViewById(R.id.fixedIncomeTextView)
            val variableIncomeTextView: TextView = incomeView.findViewById(R.id.variableIncomeTextView)
            val totalIncomeTextView: TextView = incomeView.findViewById(R.id.totalIncomeTextView)

            monthTextView.text = "Month: ${incomeEntry.month}"
            fixedIncomeTextView.text = "Fixed Income: ${incomeEntry.fixedIncome}"
            variableIncomeTextView.text = "Variable Income: ${incomeEntry.variableIncome}"
            totalIncomeTextView.text = "Total Income: ${incomeEntry.totalIncome}"

            incomeView.setOnLongClickListener {
                onDelete(index)
                true
            }

            container.addView(incomeView)
        }
    }
}
