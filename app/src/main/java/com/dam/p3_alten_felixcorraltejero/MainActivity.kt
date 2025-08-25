package com.dam.p3_alten_felixcorraltejero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dam.p3_alten_felixcorraltejero.ui.navigation.AppNavigation
import com.dam.p3_alten_felixcorraltejero.ui.theme.P3_alten_felixcorraltejeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P3_alten_felixcorraltejeroTheme {
                AppNavigation()
            }
        }
    }
}