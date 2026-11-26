
package com.example.vaporfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.vaporfinal.ui.theme.VaporTheme
import com.example.vaporfinal.GameListScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VaporFinalTheme {
                GameListScreen()
            }
        }
    }
}
