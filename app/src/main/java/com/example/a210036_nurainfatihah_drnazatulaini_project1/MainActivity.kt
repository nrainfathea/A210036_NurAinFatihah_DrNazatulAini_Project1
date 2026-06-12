package com.example.a210036_nurainfatihah_drnazatulaini_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a210036_nurainfatihah_drnazatulaini_project1.TheaPantryApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheaPantryApp()
        }
    }
}