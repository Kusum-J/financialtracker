package com.example.financialtracker20

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object IncomeStorage {

    private const val PREFS_NAME = "IncomeData"
    private const val INCOME_KEY = "income_key"

    fun saveIncome(context: Context, incomeEntry: IncomeEntry) {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val incomeList = loadIncome(context).toMutableList()
        incomeList.add(incomeEntry)

        val gson = Gson()
        val json = gson.toJson(incomeList)
        sharedPreferences.edit().putString(INCOME_KEY, json).apply()
    }

    fun loadIncome(context: Context): List<IncomeEntry> {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = sharedPreferences.getString(INCOME_KEY, null)
        val type = object : TypeToken<List<IncomeEntry>>() {}.type
        return if (json != null) gson.fromJson(json, type) else emptyList()
    }

    fun saveAllIncome(context: Context, incomeList: List<IncomeEntry>) {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = gson.toJson(incomeList)
        sharedPreferences.edit().putString(INCOME_KEY, json).apply()
    }

}
