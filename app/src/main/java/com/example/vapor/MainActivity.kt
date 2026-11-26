
package com.example.vapor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.vapor.ui.theme.VaporTheme
import com.example.vapor.GameListScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VaporTheme {
                GameListScreen()
            }
        }
    }
}
