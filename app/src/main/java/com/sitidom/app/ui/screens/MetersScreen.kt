package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sitidom.app.viewmodel.MeterViewModel
import kotlinx.coroutines.launch

@Composable
fun MetersScreen(
    navController: NavController,
    viewModel: MeterViewModel = hiltViewModel()
) {
    val meters by viewModel.meters.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val showAddDialog by viewModel.showAddDialog.collectAsState()
    
    val userId = 1L // В реальном приложении получать из viewModel.currentUser
    
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        viewModel.loadMeters(userId)
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Счётчики",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Управление показаниями счётчиков",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(meters) { meter ->
                    MeterItemCard(
                        meter = meter,
                        onDelete = {
                            viewModel.deleteMeter(meter)
                        }
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = {
                viewModel.showAddDialog()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Добавить показание")
        }
        
        if (showAddDialog) {
            MeterAddDialog(
                onAdd = { type, value ->
                    viewModel.addMeter(userId, type, value)
                },
                onDismiss = {
                    viewModel.hideAddDialog()
                }
            )
        }
    }
}

@Composable
fun MeterItemCard(
    meter: Meter,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        onClick = {}
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = meter.type,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )
                
                IconButton(
                    onClick = onDelete
                ) {
                    Icon(
                        imageVector = androidx.compose.material3.icons.Icons.Default.Delete,
                        contentDescription = "Удалить"
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Значение: ${meter.value}",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Дата: ${meter.date}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MeterAddDialog(
    onAdd: (String, Double) -> Unit,
    onDismiss: () -> Unit
) {
    var type by remember { mutableStateOf("Электричество") }
    var value by remember { mutableStateOf("") }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Добавить показание") },
        text = {
            Column(
                modifier = Modifier.padding(vertical = 16.dp)
            ) {
                DropdownMenu(
                    expanded = true,
                    value = type,
                    onValueChange = { type = it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    DropdownMenuItem("Электричество")
                    DropdownMenuItem("Вода")
                    DropdownMenuItem("Газ")
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it },
                    label = { Text("Значение") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (value.isNotEmpty()) {
                        onAdd(type, value.toDouble())
                        onDismiss()
                    }
                }
            ) {
                Text("Добавить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}