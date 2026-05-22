package com.alansanchez.checkinescolar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.alansanchez.checkinescolar.navigation.CheckInApp
import com.alansanchez.checkinescolar.ui.theme.CheckInEscolarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CheckInEscolarTheme {
                CheckInApp()
            }
        }
    }
}
