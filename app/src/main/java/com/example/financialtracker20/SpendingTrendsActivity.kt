package com.example.financialtracker20

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate
import com.example.financialtracker20.storage.TransactionStorage
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class SpendingTrendsActivity : AppCompatActivity() {

    private lateinit var lineChart: LineChart
    private lateinit var pieChart: PieChart
    private lateinit var btnMonthlyTrends: Button
    private lateinit var btnCategoryDistribution: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_spending_trends)

        lineChart = findViewById(R.id.lineChart)
        pieChart = findViewById(R.id.pieChart)
        btnMonthlyTrends = findViewById(R.id.btnMonthlyTrends)
        btnCategoryDistribution = findViewById(R.id.btnCategoryDistribution)

        btnMonthlyTrends.setOnClickListener {
            pieChart.visibility = View.GONE
            lineChart.visibility = View.VISIBLE
            showLineChart()
        }

        btnCategoryDistribution.setOnClickListener {
            lineChart.visibility = View.GONE
            pieChart.visibility = View.VISIBLE
            showPieChart()
        }
    }

    private fun showLineChart() {
        val transactions = TransactionStorage.loadTransactions(this)
        val incomes = IncomeStorage.loadIncome(this)

        val monthFormatter = SimpleDateFormat("yyyy-MM", Locale.getDefault())
        val monthLabelFormatter = SimpleDateFormat("MMM yyyy", Locale.getDefault())

        val spendingByMonth = transactions.groupBy {
            monthFormatter.format(SimpleDateFormat("yyyy-MM-dd").parse(it.date)!!)
        }.mapValues { entry ->
            entry.value.sumOf { it.amount }
        }

        val incomeByMonth = incomes.groupBy { it.month }.mapValues { entry ->
            entry.value.sumOf { it.totalIncome }
        }

        val allMonths = (spendingByMonth.keys + incomeByMonth.keys).distinct().sorted()

        val incomeEntries = ArrayList<Entry>()
        val spendingEntries = ArrayList<Entry>()
        val monthLabels = ArrayList<String>()

        for ((index, monthKey) in allMonths.withIndex()) {
            val income = incomeByMonth[monthKey] ?: 0.0
            val spending = spendingByMonth[monthKey] ?: 0.0

            incomeEntries.add(Entry(index.toFloat(), income.toFloat()))
            spendingEntries.add(Entry(index.toFloat(), spending.toFloat()))

            val label = try {
                val date = SimpleDateFormat("MMMM", Locale.getDefault()).parse(monthKey)
                if (date != null) SimpleDateFormat("MMM", Locale.getDefault()).format(date) else monthKey
            } catch (e: Exception) {
                monthKey
            }
            monthLabels.add(label)

        }

        val incomeDataSet = LineDataSet(incomeEntries, "Income").apply {
            color = ColorTemplate.JOYFUL_COLORS[0]
            circleRadius = 5f
            setCircleColor(ColorTemplate.JOYFUL_COLORS[0])
            valueTextSize = 12f
            setDrawValues(true)
        }

        val spendingDataSet = LineDataSet(spendingEntries, "Spending").apply {
            color = ColorTemplate.JOYFUL_COLORS[1]
            circleRadius = 5f
            setCircleColor(ColorTemplate.JOYFUL_COLORS[1])
            valueTextSize = 12f
            setDrawValues(true)
        }

        val lineData = LineData(incomeDataSet, spendingDataSet)
        lineChart.data = lineData

        val xAxis = lineChart.xAxis
        xAxis.granularity = 1f
        xAxis.setDrawGridLines(false)
        xAxis.valueFormatter = IndexAxisValueFormatter(monthLabels)
        xAxis.labelRotationAngle = -45f
        xAxis.textSize = 12f
        xAxis.setDrawAxisLine(true)

        lineChart.axisRight.isEnabled = false
        lineChart.axisLeft.textSize = 12f

        lineChart.description = Description().apply { text = "Monthly Income vs Spending"; textSize = 14f }
        lineChart.setTouchEnabled(true)
        lineChart.setPinchZoom(true)
        lineChart.invalidate()
    }


    private fun showPieChart() {
        val transactions = TransactionStorage.loadTransactions(this)

        val categoryTotals = mutableMapOf<String, Float>()

        for (transaction in transactions) {
            val category = transaction.category
            val amount = transaction.amount.toFloat()
            categoryTotals[category] = categoryTotals.getOrDefault(category, 0f) + amount
        }

        val entries = ArrayList<PieEntry>()
        for ((category, total) in categoryTotals) {
            entries.add(PieEntry(total, category))
        }


        if (entries.isEmpty()) {
            entries.add(PieEntry(1f, "No Data"))
        }

        val pieDataSet = PieDataSet(entries, "Spending by Category").apply {
            colors = ColorTemplate.MATERIAL_COLORS.toList()
            valueTextSize = 14f
        }

        val pieData = PieData(pieDataSet)
        pieChart.data = pieData
        pieChart.description = Description().apply { text = "Spending Distribution by Category" }
        pieChart.invalidate()
    }


}
