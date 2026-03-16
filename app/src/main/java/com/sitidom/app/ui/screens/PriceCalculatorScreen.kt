package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PriceCalculatorScreen() {
    var waterUsage by remember { mutableStateOf("") }
    var electricityUsage by remember { mutableStateOf("") }
    var gasUsage by remember { mutableStateOf("") }
    var calculatedPrice by remember { mutableStateOf("0 ₽") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "Калькулятор цен", style = MaterialTheme.typography.headlineSmall)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Поля ввода показаний
        OutlinedTextField(
            value = waterUsage,
            onValueChange = { waterUsage = it },
            label = { Text("Показания воды") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = electricityUsage,
            onValueChange = { electricityUsage = it },
            label = { Text("Показания электричества") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = gasUsage,
            onValueChange = { gasUsage = it },
            label = { Text("Показания газа") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = {
                // Логика расчета стоимости
                val water = waterUsage.toDoubleOrNull() ?: 0.0
                val electricity = electricityUsage.toDoubleOrNull() ?: 0.0
                val gas = gasUsage.toDoubleOrNull() ?: 0.0
                
                val price = water * 30 + electricity * 5 + gas * 7
                calculatedPrice = "${price.toInt()} ₽"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Рассчитать")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Итоговая стоимость: $calculatedPrice",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}
