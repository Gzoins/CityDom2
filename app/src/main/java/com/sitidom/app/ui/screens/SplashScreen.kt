package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun SplashScreen(
    navController: NavHostController,
    userViewModel: UserViewModel? = null
) {
    // Проверяем соглашение
    val isAgreementAccepted = userViewModel?.isAgreementAccepted?.collectAsState(initialValue = false)?.value ?: false

    if (isAgreementAccepted) {
        // Проверяем авторизацию
        val currentUser = userViewModel?.currentUser?.collectAsState(initialValue = null)?.value
        if (currentUser != null) {
            navController.navigate("main")
        } else {
            navController.navigate("login")
        }
        return
    } else {
        navController.navigate("agreement")
        return
    }

    // Если соглашение не проверено, показываем сплеш
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "СитиДом",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Загрузка...",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}