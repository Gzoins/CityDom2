package com.sitidom.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import com.sitidom.app.data.SessionManager
import com.sitidom.app.navigation.AppNavigation
import com.sitidom.app.ui.theme.SitiDomTheme
import com.sitidom.app.ui.theme.AppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val sessionManager = SessionManager(this)
            val selectedTheme = sessionManager.selectedTheme.collectAsState(initialValue = 0)
            
            val theme = when (selectedTheme.value) {
                0 -> AppTheme.LIGHT
                1 -> AppTheme.DARK
                else -> AppTheme.SYSTEM
            }
            
            SitiDomTheme(
                darkTheme = theme == AppTheme.DARK,
                content = {
                    val sessionManager = SessionManager(this)
                    AppNavigation(sessionManager = sessionManager)
                }
            )
        }
    }
}
