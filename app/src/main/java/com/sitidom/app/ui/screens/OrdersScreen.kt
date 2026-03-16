package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sitidom.app.data.model.OrderItem
import com.sitidom.app.viewmodel.OrdersViewModel

@Composable
fun OrdersScreen(viewModel: OrdersViewModel) {
    val ordersState by viewModel.ordersState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "Заявки", style = MaterialTheme.typography.headlineSmall)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        when (ordersState) {
            is com.sitidom.app.viewmodel.OrdersState.Loading -> {
                Text("Загрузка заявок...")
            }
            is com.sitidom.app.viewmodel.OrdersState.Success -> {
                val orders = (ordersState as com.sitidom.app.viewmodel.OrdersState.Success).orders
                LazyColumn {
                    items(orders) { order ->
                        OrderCard(order = order)
                    }
                }
            }
            is com.sitidom.app.viewmodel.OrdersState.Error -> {
                Text(text = "Ошибка: ${(ordersState as com.sitidom.app.viewmodel.OrdersState.Error).message}")
            }
            else -> {}
        }
    }
}

@Composable
fun OrderCard(order: OrderItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = order.service,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Дата: ${order.date}",
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Статус: ${order.status}",
                style = MaterialTheme.typography.bodySmall
            )
            order.comment?.let {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Комментарий: $it",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            order.cancelReason?.let {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Причина отмены: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = androidx.compose.ui.graphics.Color.Red
                )
            }
        }
    }
}
