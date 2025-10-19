package com.example.calculatorapp

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var tvDisplay: TextView
    private var currentInput = "0"
    private var previousInput = ""
    private var operator = ""
    private var waitingForOperand = false
    private var isScientificMode = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        tvDisplay = findViewById(R.id.tvDisplay)
        setupButtonListeners()
    }
    
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        
        // Check if orientation changed
        if (newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            isScientificMode = true
            setContentView(R.layout.activity_main)
            tvDisplay = findViewById(R.id.tvDisplay)
            setupButtonListeners()
        } else {
            isScientificMode = false
            setContentView(R.layout.activity_main)
            tvDisplay = findViewById(R.id.tvDisplay)
            setupButtonListeners()
        }
        
        // Restore display state
        tvDisplay.text = currentInput
    }
    
    private fun setupButtonListeners() {
        // Number buttons
        findViewById<Button>(R.id.btn0)?.setOnClickListener { appendNumber("0") }
        findViewById<Button>(R.id.btn1)?.setOnClickListener { appendNumber("1") }
        findViewById<Button>(R.id.btn2)?.setOnClickListener { appendNumber("2") }
        findViewById<Button>(R.id.btn3)?.setOnClickListener { appendNumber("3") }
        findViewById<Button>(R.id.btn4)?.setOnClickListener { appendNumber("4") }
        findViewById<Button>(R.id.btn5)?.setOnClickListener { appendNumber("5") }
        findViewById<Button>(R.id.btn6)?.setOnClickListener { appendNumber("6") }
        findViewById<Button>(R.id.btn7)?.setOnClickListener { appendNumber("7") }
        findViewById<Button>(R.id.btn8)?.setOnClickListener { appendNumber("8") }
        findViewById<Button>(R.id.btn9)?.setOnClickListener { appendNumber("9") }
        
        // Basic operation buttons
        findViewById<Button>(R.id.btnAdd)?.setOnClickListener { setOperator("+") }
        findViewById<Button>(R.id.btnSubtract)?.setOnClickListener { setOperator("-") }
        findViewById<Button>(R.id.btnMultiply)?.setOnClickListener { setOperator("×") }
        findViewById<Button>(R.id.btnDiv)?.setOnClickListener { setOperator("÷") }
        findViewById<Button>(R.id.btnEqual)?.setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnClear)?.setOnClickListener { clear() }
        findViewById<Button>(R.id.btnDot)?.setOnClickListener { appendDecimal() }
        findViewById<Button>(R.id.btnPercent)?.setOnClickListener { percentage() }
        
        // Scientific function buttons (only available in landscape mode)
        if (isScientificMode) {
            findViewById<Button>(R.id.btnSin)?.setOnClickListener { scientificFunction("sin") }
            findViewById<Button>(R.id.btnCos)?.setOnClickListener { scientificFunction("cos") }
            findViewById<Button>(R.id.btnTan)?.setOnClickListener { scientificFunction("tan") }
            findViewById<Button>(R.id.btnLog)?.setOnClickListener { scientificFunction("log") }
            findViewById<Button>(R.id.btnLn)?.setOnClickListener { scientificFunction("ln") }
            findViewById<Button>(R.id.btnSqrt)?.setOnClickListener { scientificFunction("sqrt") }
            findViewById<Button>(R.id.btnPow)?.setOnClickListener { scientificFunction("pow2") }
            findViewById<Button>(R.id.btnPow3)?.setOnClickListener { scientificFunction("pow3") }
            findViewById<Button>(R.id.btnExp)?.setOnClickListener { scientificFunction("exp") }
            findViewById<Button>(R.id.btnPi)?.setOnClickListener { scientificFunction("pi") }
            findViewById<Button>(R.id.btnFactorial)?.setOnClickListener { scientificFunction("factorial") }
            findViewById<Button>(R.id.btnInverse)?.setOnClickListener { scientificFunction("inverse") }
            findViewById<Button>(R.id.btnBackspace)?.setOnClickListener { backspace() }
        }
    }
    
    private fun appendNumber(number: String) {
        if (waitingForOperand) {
            currentInput = number
            waitingForOperand = false
        } else {
            currentInput = if (currentInput == "0") number else currentInput + number
        }
        updateDisplay()
    }
    
    private fun appendDecimal() {
        if (waitingForOperand) {
            currentInput = "0."
            waitingForOperand = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        updateDisplay()
    }
    
    private fun setOperator(op: String) {
        if (operator.isNotEmpty() && !waitingForOperand) {
            calculate()
        }
        operator = op
        previousInput = currentInput
        waitingForOperand = true
    }
    
    private fun calculate() {
        if (operator.isNotEmpty() && previousInput.isNotEmpty()) {
            try {
                val prev = previousInput.toDouble()
                val curr = currentInput.toDouble()
                val result = when (operator) {
                    "+" -> prev + curr
                    "-" -> prev - curr
                    "×" -> prev * curr
                    "÷" -> if (curr != 0.0) prev / curr else Double.NaN
                    else -> curr
                }
                
                if (result.isNaN()) {
                    currentInput = "Error"
                } else {
                    currentInput = formatResult(result)
                }
                operator = ""
                previousInput = ""
                waitingForOperand = true
                updateDisplay()
            } catch (e: Exception) {
                currentInput = "Error"
                updateDisplay()
            }
        }
    }
    
    private fun scientificFunction(func: String) {
        try {
            val value = currentInput.toDouble()
            val result = when (func) {
                "sin" -> sin(Math.toRadians(value))
                "cos" -> cos(Math.toRadians(value))
                "tan" -> tan(Math.toRadians(value))
                "log" -> log10(value)
                "ln" -> ln(value)
                "sqrt" -> sqrt(value)
                "pow2" -> value * value
                "pow3" -> value * value * value
                "exp" -> exp(value)
                "pi" -> PI
                "factorial" -> factorial(value.toInt().toDouble())
                "inverse" -> if (value != 0.0) 1.0 / value else Double.NaN
                else -> value
            }
            
            if (result.isNaN() || result.isInfinite()) {
                currentInput = "Error"
            } else {
                currentInput = formatResult(result)
            }
            waitingForOperand = true
            updateDisplay()
        } catch (e: Exception) {
            currentInput = "Error"
            updateDisplay()
        }
    }
    
    private fun factorial(n: Double): Double {
        return if (n < 0) Double.NaN
        else if (n == 0.0 || n == 1.0) 1.0
        else n * factorial(n - 1)
    }
    
    private fun percentage() {
        try {
            val value = currentInput.toDouble()
            currentInput = formatResult(value / 100.0)
            waitingForOperand = true
            updateDisplay()
        } catch (e: Exception) {
            currentInput = "Error"
            updateDisplay()
        }
    }
    
    private fun backspace() {
        if (currentInput.length > 1) {
            currentInput = currentInput.dropLast(1)
        } else {
            currentInput = "0"
        }
        updateDisplay()
    }
    
    private fun clear() {
        currentInput = "0"
        previousInput = ""
        operator = ""
        waitingForOperand = false
        updateDisplay()
    }
    
    private fun formatResult(result: Double): String {
        return if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            String.format("%.10g", result).trimEnd('0').trimEnd('.')
        }
    }
    
    private fun updateDisplay() {
        tvDisplay.text = currentInput
    }
}