package com.example.financialtracker20

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

class LineChartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_line_chart)

        val chart = findViewById<LineChart>(R.id.lineChart)

        val entries = arrayListOf(
            Entry(1f, 5000f),
            Entry(2f, 5500f),
            Entry(3f, 4800f),
            Entry(4f, 6200f)
        )

        val lineDataSet = LineDataSet(entries, "Spending vs Income")
        val data = LineData(lineDataSet)
        chart.data = data

        val desc = Description()
        desc.text = "Monthly Comparison"
        chart.description = desc

        chart.invalidate()
    }
}
