package com.example.labreposicin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.labreposicin.ui.theme.LabReposiciónTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LabReposiciónTheme {
                CampusCircularScreen()
            }
        }
    }
}