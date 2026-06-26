package com.olashile.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    modifier: Modifier = Modifier,
    buttonSpacing: Dp = 8.dp,
    onAction: (CalculatorAction) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            Text(
                text = (state.number1.ifEmpty { "0" }) + (state.operation?.symbol ?: "") + state.number2,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                fontWeight = FontWeight.Light,
                fontSize = 50.sp,
                color = Color.White,
                maxLines = 2,
                lineHeight = 60.sp
            )
            
            // Row 1: Scientific (sin, cos, tan, log)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "sin", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Sin)) }
                CalculatorButton(symbol = "cos", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Cos)) }
                CalculatorButton(symbol = "tan", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Tan)) }
                CalculatorButton(symbol = "log", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Log)) }
            }

            // Row 2: Scientific (sinh, cosh, tanh, √)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "sinh", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Sinh)) }
                CalculatorButton(symbol = "cosh", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Cosh)) }
                CalculatorButton(symbol = "tanh", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Tanh)) }
                CalculatorButton(symbol = "√", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Sqrt)) }
            }

            // Row 3: Utility & Basic
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "AC", modifier = Modifier.weight(1f), color = Color.Gray) { onAction(CalculatorAction.Clear) }
                CalculatorButton(symbol = "Del", modifier = Modifier.weight(1f), color = Color.Gray) { onAction(CalculatorAction.Delete) }
                CalculatorButton(symbol = "n!", modifier = Modifier.weight(1f), color = Color.DarkGray) { onAction(CalculatorAction.ScientificAction(ScientificOperation.Factorial)) }
                CalculatorButton(symbol = "/", modifier = Modifier.weight(1f), color = Color(0xFFFF9800)) { onAction(CalculatorAction.Operation(CalculatorOperation.Divide)) }
            }

            // Row 4: Numbers & Multiply
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "7", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(7)) }
                CalculatorButton(symbol = "8", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(8)) }
                CalculatorButton(symbol = "9", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(9)) }
                CalculatorButton(symbol = "x", modifier = Modifier.weight(1f), color = Color(0xFFFF9800)) { onAction(CalculatorAction.Operation(CalculatorOperation.Multiply)) }
            }

            // Row 5: Numbers & Subtract
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "4", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(4)) }
                CalculatorButton(symbol = "5", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(5)) }
                CalculatorButton(symbol = "6", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(6)) }
                CalculatorButton(symbol = "-", modifier = Modifier.weight(1f), color = Color(0xFFFF9800)) { onAction(CalculatorAction.Operation(CalculatorOperation.Subtract)) }
            }

            // Row 6: Numbers & Add
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "1", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(1)) }
                CalculatorButton(symbol = "2", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(2)) }
                CalculatorButton(symbol = "3", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(3)) }
                CalculatorButton(symbol = "+", modifier = Modifier.weight(1f), color = Color(0xFFFF9800)) { onAction(CalculatorAction.Operation(CalculatorOperation.Add)) }
            }

            // Row 7: Zero, Decimal, Equals
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(symbol = "0", modifier = Modifier.weight(2f)) { onAction(CalculatorAction.Number(0)) }
                CalculatorButton(symbol = ".", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Decimal) }
                CalculatorButton(symbol = "=", modifier = Modifier.weight(1f), color = Color(0xFFFF9800)) { onAction(CalculatorAction.Calculate) }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier,
    color: Color = Color(0xFF2E2E2E),
    onClick: () -> Unit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(if (symbol == "0") 2f else 1f) // Make '0' wider if it takes weight 2
            .clip(CircleShape)
            .background(color)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            fontSize = 20.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@androidx.compose.ui.tooling.preview.Preview
@Composable
fun CalculatorPreview() {
    CalculatorScreen(
        state = CalculatorState(
            number1 = "123",
            operation = CalculatorOperation.Add,
            number2 = "456"
        ),
        onAction = {}
    )
}
