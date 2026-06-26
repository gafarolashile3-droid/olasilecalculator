package com.olashile.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.*

class CalculatorViewModel : ViewModel() {

    var state by mutableStateOf(CalculatorState())
        private set

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Decimal -> enterDecimal()
            is CalculatorAction.Clear -> state = CalculatorState()
            is CalculatorAction.Operation -> enterOperation(action.operation)
            is CalculatorAction.Calculate -> performCalculation()
            is CalculatorAction.Delete -> performDeletion()
            is CalculatorAction.ScientificAction -> performScientificOperation(action.operation)
        }
    }

    private fun performScientificOperation(operation: ScientificOperation) {
        // Apply scientific operation to the current active number
        val currentNum = if (state.number2.isNotEmpty()) state.number2 else state.number1
        val number = currentNum.toDoubleOrNull() ?: return
        
        val result = when (operation) {
            ScientificOperation.Sin -> sin(Math.toRadians(number))
            ScientificOperation.Cos -> cos(Math.toRadians(number))
            ScientificOperation.Tan -> tan(Math.toRadians(number))
            ScientificOperation.Sinh -> sinh(number)
            ScientificOperation.Cosh -> cosh(number)
            ScientificOperation.Tanh -> tanh(number)
            ScientificOperation.Log -> log10(number)
            ScientificOperation.Sqrt -> sqrt(number)
            ScientificOperation.Factorial -> factorial(number.toInt()).toDouble()
        }
        
        val formattedResult = formatResult(result)
        
        if (state.number2.isNotEmpty()) {
            state = state.copy(number2 = formattedResult)
        } else {
            state = state.copy(number1 = formattedResult)
        }
    }

    private fun factorial(n: Int): Long {
        if (n < 0) return 0
        if (n > 20) return Long.MAX_VALUE
        var result = 1L
        for (i in 1..n) {
            result *= i
        }
        return result
    }

    private fun performDeletion() {
        if (state.number2.isNotBlank()) {
            state = state.copy(number2 = state.number2.dropLast(1))
        } else if (state.operation != null) {
            state = state.copy(operation = null)
        } else if (state.number1.isNotBlank()) {
            state = state.copy(number1 = state.number1.dropLast(1))
        }
    }

    private fun performCalculation() {
        val number1 = state.number1.toDoubleOrNull()
        val number2 = state.number2.toDoubleOrNull()
        if (number1 != null && number2 != null) {
            val result = when (state.operation) {
                CalculatorOperation.Add -> number1 + number2
                CalculatorOperation.Subtract -> number1 - number2
                CalculatorOperation.Multiply -> number1 * number2
                CalculatorOperation.Divide -> number1 / number2
                null -> return
            }
            state = state.copy(
                number1 = formatResult(result),
                number2 = "",
                operation = null
            )
        }
    }

    private fun enterOperation(operation: CalculatorOperation) {
        if (state.number1.isNotBlank()) {
            if (state.number2.isNotBlank()) {
                performCalculation()
            }
            state = state.copy(operation = operation)
        }
    }

    private fun enterDecimal() {
        if (state.operation == null) {
            if (!state.number1.contains(".") && state.number1.isNotBlank()) {
                state = state.copy(number1 = state.number1 + ".")
            } else if (state.number1.isEmpty()) {
                state = state.copy(number1 = "0.")
            }
            return
        }
        if (!state.number2.contains(".") && state.number2.isNotBlank()) {
            state = state.copy(number2 = state.number2 + ".")
        } else if (state.number2.isEmpty()) {
            state = state.copy(number2 = "0.")
        }
    }

    private fun enterNumber(number: Int) {
        if (state.operation == null) {
            if (state.number1.length >= 10) return
            state = state.copy(number1 = state.number1 + number)
            return
        }
        if (state.number2.length >= 10) return
        state = state.copy(number2 = state.number2 + number)
    }

    private fun formatResult(result: Double): String {
        return if (result % 1.0 == 0.0) {
            result.toLong().toString()
        } else {
            result.toString().take(15)
        }
    }
}

data class CalculatorState(
    val number1: String = "",
    val number2: String = "",
    val operation: CalculatorOperation? = null
)

sealed class CalculatorAction {
    data class Number(val number: Int) : CalculatorAction()
    object Clear : CalculatorAction()
    object Delete : CalculatorAction()
    object Decimal : CalculatorAction()
    object Calculate : CalculatorAction()
    data class Operation(val operation: CalculatorOperation) : CalculatorAction()
    data class ScientificAction(val operation: ScientificOperation) : CalculatorAction()
}

sealed class CalculatorOperation(val symbol: String) {
    object Add : CalculatorOperation("+")
    object Subtract : CalculatorOperation("-")
    object Multiply : CalculatorOperation("x")
    object Divide : CalculatorOperation("/")
}

sealed class ScientificOperation(val symbol: String) {
    object Sin : ScientificOperation("sin")
    object Cos : ScientificOperation("cos")
    object Tan : ScientificOperation("tan")
    object Sinh : ScientificOperation("sinh")
    object Cosh : ScientificOperation("cosh")
    object Tanh : ScientificOperation("tanh")
    object Log : ScientificOperation("log")
    object Sqrt : ScientificOperation("√")
    object Factorial : ScientificOperation("n!")
}
