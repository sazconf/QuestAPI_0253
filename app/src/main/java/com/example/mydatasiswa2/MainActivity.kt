package com.example.mydatasiswa2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.mydatasiswa2.ui.theme.MyDataSiswa2Theme
import com.example.mydatasiswa2.uicontroller.route.DataSiswaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyDataSiswa2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DataSiswaApp(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
