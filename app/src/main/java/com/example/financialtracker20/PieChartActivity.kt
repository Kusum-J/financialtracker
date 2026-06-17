package com.example.financialtracker20

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.*

class PieChartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pie_chart)

        val chart = findViewById<PieChart>(R.id.pieChart)

        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(40f, "Food"))
        entries.add(PieEntry(20f, "Transport"))
        entries.add(PieEntry(15f, "Bills"))
        entries.add(PieEntry(25f, "Other"))

        val dataSet = PieDataSet(entries, "Spending Categories")
        dataSet.setColors(
            resources.getColor(R.color.purple_200),
            resources.getColor(R.color.purple_500),
            resources.getColor(R.color.teal_200),
            resources.getColor(R.color.black)
        )

        val data = PieData(dataSet)
        chart.data = data
        chart.invalidate()
    }
}
