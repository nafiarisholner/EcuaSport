package com.apps.ecuasport.btngdm

import android.content.pm.ActivityInfo
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.apps.ecuasport.btngdm.data.PreferencesManager
import com.apps.ecuasport.btngdm.navigation.NavGraph
import com.apps.ecuasport.btngdm.navigation.Screen
import com.apps.ecuasport.btngdm.ui.theme.EcuaSportTheme
import com.apps.ecuasport.btngdm.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    
    private lateinit var viewModel: GameViewModel
    private var browserState: Bundle? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        if (savedInstanceState != null) {
            browserState = savedInstanceState.getBundle("browser_state")
        }
        
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        val preferencesManager = PreferencesManager(this)
        viewModel = GameViewModel(preferencesManager)
        
        enableEdgeToEdge()
        setContent {
            EcuaSportTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val backStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = backStackEntry?.destination?.route
                    val tokenInitial = preferencesManager.getToken()
                    var browserStateToSave by remember { mutableStateOf<Bundle?>(null) }
                    var browserBackHandler by remember { mutableStateOf<(() -> Boolean)?>(null) }
                    
                    val startDest = if (tokenInitial != null) Screen.HighScore.route else Screen.Loading.route
                    
                    LaunchedEffect(currentRoute) {
                        if (currentRoute == Screen.HighScore.route) {
                            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR
                        } else {
                            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                        }
                    }
                    
                    LaunchedEffect(browserStateToSave) {
                        browserStateToSave?.let { 
                            browserState = it
                        }
                    }
                    
                    BackHandler(enabled = true) {
                        when (currentRoute) {
                            Screen.Loading.route -> {
                            }
                            Screen.HighScore.route -> {
                                val handled = browserBackHandler?.invoke() ?: false
                                if (!handled) {
                                }
                            }
                            Screen.MainMenu.route -> {
                            }
                            else -> {
                                if (navController.previousBackStackEntry != null) {
                                    navController.popBackStack()
                                }
                            }
                        }
                    }
                    
                    NavGraph(
                        navController = navController,
                        viewModel = viewModel,
                        preferencesManager = preferencesManager,
                        savedBrowserState = browserState,
                        onSaveBrowserState = { state ->
                            browserStateToSave = state
                        },
                        startDestination = startDest,
                        onHighScoreBackPressed = { handler ->
                            browserBackHandler = handler
                        }
                    )
                }
            }
        }
        
        window.decorView.post {
            hideSystemUI()
        }
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        browserState?.let {
            outState.putBundle("browser_state", it)
        }
    }
    
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        browserState = savedInstanceState.getBundle("browser_state")
    }
    
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            hideSystemUI()
        }
    }
    
    private fun hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.insetsController?.let { controller ->
                controller.hide(WindowInsets.Type.statusBars() or WindowInsets.Type.navigationBars())
                controller.systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )
        }
    }
}