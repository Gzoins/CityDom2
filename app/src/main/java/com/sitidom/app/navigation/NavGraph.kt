package com.sitidom.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sitidom.app.data.SessionManager
import com.sitidom.app.ui.screens.AgreementScreen
import com.sitidom.app.ui.screens.AuthScreen
import com.sitidom.app.ui.screens.MainScreen
import com.sitidom.app.ui.screens.NewsScreen
import com.sitidom.app.ui.screens.MetersScreen
import com.sitidom.app.ui.screens.PaymentsScreen
import com.sitidom.app.ui.screens.ProfileScreen
import com.sitidom.app.viewmodel.UserViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@Composable
fun AppNavigation(
    sessionManager: SessionManager,
    startDestination: String = "agreement"
) {
    val navController = rememberNavController()
    val isAgreementAccepted by sessionManager.isAgreementAccepted.collectAsState(initialValue = false)
    val isLoggedIn by sessionManager.isLoggedIn.collectAsState(initialValue = false)
    
    // Определяем начальный экран
    val actualStartDestination = when {
        !isAgreementAccepted -> "agreement"
        !isLoggedIn -> "auth"
        else -> "main"
    }
    
    NavHost(
        navController = navController,
        startDestination = actualStartDestination
    ) {
        composable("agreement") {
            AgreementScreen(navController = navController, sessionManager = sessionManager)
        }
        composable("auth") {
            AuthScreen(navController = navController)
        }
        composable("main") {
            MainScreen(navController = navController)
        }
        composable("news") {
            NewsScreen(navController = navController)
        }
        composable("meters") {
            MetersScreen(navController = navController)
        }
        composable("payments") {
            PaymentsScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController)
        }
        composable("settings") {
            SettingsScreen(navController = navController)
        }
        composable("news-detail") {
            NewsDetailScreen(navController = navController)
        }
        composable("meter-detail") {
            MeterDetailScreen(navController = navController)
        }
        composable("payment-detail") {
            PaymentDetailScreen(navController = navController)
        }
        composable("profile-detail") {
            ProfileDetailScreen(navController = navController)
        }
        composable("edit-profile") {
            EditProfileScreen(navController = navController)
        }
        composable("logout") {
            LogoutScreen(navController = navController)
        }
        composable("post-logout") {
            PostLogoutScreen(navController = navController)
        }
    }
}