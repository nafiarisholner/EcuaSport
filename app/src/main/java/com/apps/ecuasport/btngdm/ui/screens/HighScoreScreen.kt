package com.apps.ecuasport.btngdm.ui.screens

import android.os.Bundle
import android.webkit.WebView as ContentView
import android.webkit.WebViewClient as BrowserClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver

@Composable
fun HighScoreScreen(
    link: String, 
    savedState: Bundle? = null,
    onSaveState: ((Bundle) -> Unit)? = null,
    onBackPressed: ((() -> Boolean) -> Unit)? = null
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    var isLoading by remember { mutableStateOf(savedState == null) }
    var isInitialLoad by remember { mutableStateOf(savedState == null) }
    var contentViewRef by remember { mutableStateOf<ContentView?>(null) }
    
    val onSaveStateUpdated = rememberUpdatedState(onSaveState)
    val onBackPressedUpdated = rememberUpdatedState(onBackPressed)
    
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                contentViewRef?.let { contentView ->
                    val state = Bundle()
                    contentView.saveState(state)
                    onSaveStateUpdated.value?.invoke(state)
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
    
    LaunchedEffect(contentViewRef) {
        contentViewRef?.let {
            val backHandler: () -> Boolean = {
                contentViewRef?.let { contentView ->
                    if (contentView.canGoBack()) {
                        contentView.goBack()
                        true
                    } else {
                        false
                    }
                } ?: false
            }
            onBackPressedUpdated.value?.invoke(backHandler)
        }
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                ContentView(ctx).apply {
                    contentViewRef = this
                    webViewClient = object : BrowserClient() {
                        override fun onPageFinished(view: ContentView?, address: String?) {
                            if (isInitialLoad) {
                                isLoading = false
                                isInitialLoad = false
                            }
                            super.onPageFinished(view, address)
                        }
                    }
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    
                    if (savedState != null) {
                        restoreState(savedState)
                        isLoading = false
                        isInitialLoad = false
                    } else {
                        loadUrl(link)
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )
        
        if (isLoading && isInitialLoad) {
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
    }
}


