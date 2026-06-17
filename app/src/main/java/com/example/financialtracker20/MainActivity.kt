package com.example.financialtracker20

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.example.financialtracker20.R

import com.example.financialtracker20.TransactionsActivity
import com.example.financialtracker20.IncomeTrackerActivity
import com.example.financialtracker20.SpendingTrendsActivity
import com.example.financialtracker20.BudgetGoalsActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnTransactions).setOnClickListener {
            startActivity(Intent(this, TransactionsActivity::class.java))
        }

        findViewById<Button>(R.id.btnIncome).setOnClickListener {
            startActivity(Intent(this, IncomeTrackerActivity::class.java))
        }

        findViewById<Button>(R.id.btnTrends).setOnClickListener {
            startActivity(Intent(this, SpendingTrendsActivity::class.java))
        }


    }
}
