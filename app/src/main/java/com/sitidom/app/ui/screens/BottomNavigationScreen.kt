package com.sitidom.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.sitidom.app.R
import com.sitidom.app.viewmodel.MetersViewModel
import com.sitidom.app.viewmodel.NewsViewModel
import com.sitidom.app.viewmodel.PaymentsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavigationScreen(
    newsViewModel: NewsViewModel,
    metersViewModel: MetersViewModel,
    paymentsViewModel: PaymentsViewModel
) {
    val navItems = listOf(
        NavItem(
            title = "Новости",
            icon = ImageVector.vectorResource(R.drawable.ic_news),
            screen = { NewsScreen(viewModel = newsViewModel) }
        ),
        NavItem(
            title = "Счётчики",
            icon = ImageVector.vectorResource(R.drawable.ic_meter),
            screen = { MetersScreen(viewModel = metersViewModel, onAddReading = {}) }
        ),
        NavItem(
            title = "Оплата",
            icon = ImageVector.vectorResource(R.drawable.ic_payment),
            screen = { PaymentsScreen(viewModel = paymentsViewModel, onMakePayment = {}) }
        ),
        NavItem(
            title = "Профиль",
            icon = ImageVector.vectorResource(R.drawable.ic_profile),
            screen = { ProfileScreen() }
        )
    )
    
    var selectedItemIndex by remember { mutableStateOf(0) }
    
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.background,
                tonalElevation = 8.dp
            ) {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = selectedItemIndex == index,
                        onClick = { selectedItemIndex = index },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            navItems[selectedItemIndex].screen()
        }
    }
}

data class NavItem(
    val title: String,
    val icon: ImageVector,
    val screen: @Composable () -> Unit
)