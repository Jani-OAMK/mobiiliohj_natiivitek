package com.example.vt4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.vt4.ui.screens.ScaffoldApp
import com.example.vt4.ui.theme.VT4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VT4Theme {
                ScaffoldApp()
            }
        }
    }
}