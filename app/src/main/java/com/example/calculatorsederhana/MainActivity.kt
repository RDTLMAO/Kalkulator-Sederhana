package com.example.calculatorsederhana

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var tvDisplay: TextView
    private var currentNumber = ""
    private var operator = ""
    private var firstNumber = ""
    private var isNewCalculation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setNumberButtonListeners()
        setOperatorButtonListeners()
    }

    private fun initializeViews() {
        tvDisplay = findViewById(R.id.tvDisplay)
    }

    private fun setNumberButtonListeners() {
        val numberButtonIds = arrayOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        val numberClickListener = { button: Button ->
            val number = button.text.toString()

            if (isNewCalculation) {
                currentNumber = number
                isNewCalculation = false
            } else {
                currentNumber += number
            }

            tvDisplay.text = currentNumber
        }

        numberButtonIds.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                numberClickListener(it as Button)
            }
        }

        // Dot button
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            if (!currentNumber.contains(".")) {
                currentNumber = if (currentNumber.isEmpty()) {
                    "0."
                } else {
                    "$currentNumber."
                }
                tvDisplay.text = currentNumber
                isNewCalculation = false
            }
        }
    }

    private fun setOperatorButtonListeners() {
        // Clear button
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            clear()
        }

        // Operator buttons
        val operatorClickListener = { button: Button ->
            val newOperator = button.text.toString()

            if (currentNumber.isNotEmpty()) {
                if (operator.isNotEmpty() && !isNewCalculation) {
                    calculateResult()
                }

                firstNumber = currentNumber
                operator = newOperator
                isNewCalculation = true
            }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            operatorClickListener(it as Button)
        }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener {
            operatorClickListener(it as Button)
        }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            operatorClickListener(it as Button)
        }
        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            operatorClickListener(it as Button)
        }


        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            if (operator.isNotEmpty() && currentNumber.isNotEmpty()) {
                calculateResult()
                operator = ""
                firstNumber = ""
                isNewCalculation = true
            }
        }
    }

    private fun calculateResult() {
        try {
            val num1 = firstNumber.toDouble()
            val num2 = currentNumber.toDouble()

            val result = when (operator) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "×" -> num1 * num2
                "÷" -> {
                    if (num2 != 0.0) {
                        num1 / num2
                    } else {
                        tvDisplay.text = "Error"
                        return
                    }
                }
                else -> 0.0
            }


            currentNumber = if (result == result.toLong().toDouble()) {
                result.toLong().toString()
            } else {
                result.toString()
            }

            tvDisplay.text = currentNumber

        } catch (e: NumberFormatException) {
            tvDisplay.text = "Error"
            clear()
        }
    }

    private fun clear() {
        currentNumber = ""
        operator = ""
        firstNumber = ""
        isNewCalculation = true
        tvDisplay.text = "0"
    }
}