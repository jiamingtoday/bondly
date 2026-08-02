package com.bondly.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.bondly.app.ui.BondlyApp
import com.bondly.app.ui.theme.BondlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BondlyTheme {
                BondlyApp()
            }
        }
    }
}
