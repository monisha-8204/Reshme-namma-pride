package com.reshmenammapride.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.reshmenammapride.presentation.navigation.ReshmeNavigation
import com.example.reshme_namma_pride.ui.theme.ReshmeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReshmeTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ReshmeNavigation()
                }
            }
        }
    }
}
