package com.example.travelapp

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerCategory: Spinner
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var etInputValue: EditText
    private lateinit var btnConvert: Button
    private lateinit var btnSwap: Button
    private lateinit var btnClear: Button
    private lateinit var tvResult: TextView

    private val categories = arrayOf("💱 Currency", "⛽ Fuel", "🌡️ Temperature")

    private val currencyUnits = arrayOf("USD", "AUD", "EUR", "JPY", "GBP")
    private val fuelUnits = arrayOf("mpg", "km/L", "Gallon", "Liter", "Nautical Mile", "Kilometer")
    private val temperatureUnits = arrayOf("Celsius", "Fahrenheit", "Kelvin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        etInputValue = findViewById(R.id.etInputValue)
        btnConvert = findViewById(R.id.btnConvert)
        btnSwap = findViewById(R.id.btnSwap)
        btnClear = findViewById(R.id.btnClear)
        tvResult = findViewById(R.id.tvResult)

        setupCategorySpinner()

        btnConvert.setOnClickListener {
            val inputText = etInputValue.text.toString().trim()

            if (inputText.isEmpty()) {
                etInputValue.error = "Please enter a value"
                return@setOnClickListener
            }

            val inputValue = inputText.toDoubleOrNull()
            if (inputValue == null) {
                etInputValue.error = "Please enter a valid number"
                return@setOnClickListener
            }

            val displayCategory = spinnerCategory.selectedItem.toString()
            val category = getPlainCategory(displayCategory)
            val from = spinnerFrom.selectedItem.toString()
            val to = spinnerTo.selectedItem.toString()

            if (from == to) {
                tvResult.text = "${formatInput(inputValue)} $from = ${formatResult(inputValue)} $to"
                Toast.makeText(this, "Identity conversion selected", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (category == "Fuel" && inputValue < 0) {
                etInputValue.error = "Fuel and distance values cannot be negative"
                return@setOnClickListener
            }

            if (category == "Temperature" && from == "Kelvin" && inputValue < 0) {
                etInputValue.error = "Kelvin cannot be negative"
                return@setOnClickListener
            }

            val result = convertValue(category, from, to, inputValue)
            tvResult.text = "${formatInput(inputValue)} $from = ${formatResult(result)} $to"
        }

        btnSwap.setOnClickListener {
            val fromPosition = spinnerFrom.selectedItemPosition
            val toPosition = spinnerTo.selectedItemPosition

            spinnerFrom.setSelection(toPosition)
            spinnerTo.setSelection(fromPosition)
        }

        btnClear.setOnClickListener {
            etInputValue.text.clear()
            etInputValue.error = null
            tvResult.text = "Result will appear here"
            spinnerCategory.setSelection(0)
            spinnerFrom.setSelection(0)
            spinnerTo.setSelection(0)
        }
    }

    private fun setupCategorySpinner() {
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = categoryAdapter

        spinnerCategory.setSelection(0)
        updateUnitSpinners("Currency")

        spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val selectedCategory = getPlainCategory(categories[position])
                updateUnitSpinners(selectedCategory)
                tvResult.text = "Result will appear here"
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun getPlainCategory(displayCategory: String): String {
        return when {
            displayCategory.contains("Currency") -> "Currency"
            displayCategory.contains("Fuel") -> "Fuel"
            displayCategory.contains("Temperature") -> "Temperature"
            else -> "Currency"
        }
    }

    private fun updateUnitSpinners(category: String) {
        val units = when (category) {
            "Currency" -> currencyUnits
            "Fuel" -> fuelUnits
            "Temperature" -> temperatureUnits
            else -> arrayOf()
        }

        val unitAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = unitAdapter
        spinnerTo.adapter = unitAdapter

        if (units.size > 1) {
            spinnerFrom.setSelection(0)
            spinnerTo.setSelection(1)
        }
    }

    private fun convertValue(category: String, from: String, to: String, value: Double): Double {
        return when (category) {
            "Currency" -> convertCurrency(from, to, value)
            "Fuel" -> convertFuelDistance(from, to, value)
            "Temperature" -> convertTemperature(from, to, value)
            else -> value
        }
    }

    private fun convertCurrency(from: String, to: String, value: Double): Double {
        val usdValue = when (from) {
            "USD" -> value
            "AUD" -> value / 1.55
            "EUR" -> value / 0.92
            "JPY" -> value / 148.50
            "GBP" -> value / 0.78
            else -> value
        }

        return when (to) {
            "USD" -> usdValue
            "AUD" -> usdValue * 1.55
            "EUR" -> usdValue * 0.92
            "JPY" -> usdValue * 148.50
            "GBP" -> usdValue * 0.78
            else -> usdValue
        }
    }

    private fun convertFuelDistance(from: String, to: String, value: Double): Double {
        val baseValue = when (from) {
            "mpg" -> value * 0.425
            "km/L" -> value
            "Gallon" -> value * 3.785
            "Liter" -> value
            "Nautical Mile" -> value * 1.852
            "Kilometer" -> value
            else -> value
        }

        return when (to) {
            "mpg" -> baseValue / 0.425
            "km/L" -> baseValue
            "Gallon" -> baseValue / 3.785
            "Liter" -> baseValue
            "Nautical Mile" -> baseValue / 1.852
            "Kilometer" -> baseValue
            else -> baseValue
        }
    }

    private fun convertTemperature(from: String, to: String, value: Double): Double {
        val celsius = when (from) {
            "Celsius" -> value
            "Fahrenheit" -> (value - 32) / 1.8
            "Kelvin" -> value - 273.15
            else -> value
        }

        return when (to) {
            "Celsius" -> celsius
            "Fahrenheit" -> (celsius * 1.8) + 32
            "Kelvin" -> celsius + 273.15
            else -> celsius
        }
    }

    private fun formatResult(value: Double): String {
        return String.format("%.2f", value)
    }

    private fun formatInput(value: Double): String {
        return if (value % 1.0 == 0.0) {
            value.toInt().toString()
        } else {
            String.format("%.2f", value)
        }
    }
}