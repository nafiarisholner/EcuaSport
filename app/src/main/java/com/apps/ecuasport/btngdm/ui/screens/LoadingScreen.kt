package com.apps.ecuasport.btngdm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.apps.ecuasport.btngdm.data.PreferencesManager
import com.apps.ecuasport.btngdm.network.ServerService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun LoadingScreen(
    onNavigateToHighScore: () -> Unit,
    onNavigateToMainMenu: () -> Unit
) {
    val context = LocalContext.current
    
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val preferencesManager = PreferencesManager(context)
            val serverService = ServerService(context)
            val response = serverService.fetchServerResponse()
            
            if (response != null && response.contains("#")) {
                val parts = response.split("#", limit = 2)
                if (parts.size == 2) {
                    val tokenPart = parts[0]
                    val linkPart = parts[1]
                    preferencesManager.saveToken(tokenPart)
                    preferencesManager.saveServerLink(linkPart)
                    withContext(Dispatchers.Main) {
                        onNavigateToHighScore()
                    }
                    return@withContext
                }
            }
            
            withContext(Dispatchers.Main) {
                onNavigateToMainMenu()
            }
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = Color(0xFFFFD700)
        )
    }
}

