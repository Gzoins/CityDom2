package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sitidom.app.data.SessionManager
import kotlinx.coroutines.launch

@Composable
fun AgreementScreen(
    navController: NavController,
    sessionManager: SessionManager
) {
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        sessionManager.isLoggedIn.collect { loggedIn ->
            if (loggedIn) {
                navController.navigate("main") {
                    popUpTo("agreement") { inclusive = true }
                }
            }
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Пользовательское соглашение",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = """
                Добро пожаловать в приложение СитиДом!
                
                Используя это приложение, вы соглашаетесь со следующими условиями:
                
                1. Приложение предназначено для управления коммунальными услугами.
                
                2. Вы несете ответственность за точность предоставляемых показаний счётчиков.
                
                3. Данные пользователя хранятся в зашифрованном виде на устройстве.
                
                4. Приложение может требовать доступа к интернету для обновления данных.
                
                5. Мы уважаем вашу конфиденциальность и не передаём данные третьим лицам без вашего согласия.
                
                6. Приложение предоставляется "как есть", без каких-либо гарантий.
                
                7. Администрация оставляет за собой право изменить условия использования без уведомления.
                
                Нажимая "Принимаю", вы подтверждаете, что прочитали и согласны с условиями использования.
            """.trimIndent(),
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    // Закрыть приложение
                    // В реальном приложении здесь finishAffinity()
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Отказываюсь")
            }
            
            Button(
                onClick = {
                    scope.launch {
                        sessionManager.setAgreementAccepted(true)
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Принимаю")
            }
        }
    }
}