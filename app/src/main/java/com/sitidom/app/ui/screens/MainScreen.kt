package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sitidom.app.data.SessionManager
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    navController: NavController
) {
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        // Проверяем, если пользователь не авторизован, отправляем на экран входа
        navController.currentBackStackEntry?.arguments?.getString("userId")?.let { userId ->
            if (userId.isEmpty()) {
                navController.navigate("auth") {
                    popUpTo("main") { inclusive = true }
                }
            }
        }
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
            text = "СитиДом",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Управление ЖКХ услугами",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                FeatureCard(
                    title = "Новости",
                    icon = "news",
                    onClick = {
                        navController.navigate("news")
                    }
                )
            }
            item {
                FeatureCard(
                    title = "Счётчики",
                    icon = "meters",
                    onClick = {
                        navController.navigate("meters")
                    }
                )
            }
            item {
                FeatureCard(
                    title = "Оплата",
                    icon = "payments",
                    onClick = {
                        navController.navigate("payments")
                    }
                )
            }
            item {
                FeatureCard(
                    title = "Профиль",
                    icon = "profile",
                    onClick = {
                        navController.navigate("profile")
                    }
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    icon: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .aspectRatio(1f),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Здесь можно добавить иконку
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )
        }
    }
}