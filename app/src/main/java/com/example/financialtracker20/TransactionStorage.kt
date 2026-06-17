package com.example.financialtracker20.storage

import android.content.Context
import com.example.financialtracker20.Transaction
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object TransactionStorage {

    fun saveTransactions(context: Context, transactions: List<Transaction>) {
        val sharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        val json = Gson().toJson(transactions)
        editor.putString("transactions", json)
        editor.apply()
    }

    fun loadTransactions(context: Context): List<Transaction> {
        val sharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        val json = sharedPreferences.getString("transactions", null)
        return if (json != null) {
            val type = object : TypeToken<List<Transaction>>() {}.type
            Gson().fromJson(json, type)
        } else {
            emptyList()
        }
    }
}
