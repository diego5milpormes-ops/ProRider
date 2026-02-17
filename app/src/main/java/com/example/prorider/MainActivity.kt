package com.prorider

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.prorider.ui.navigation.ProRiderApp
import com.prorider.ui.theme.ProRiderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProRiderTheme {
                Surface {
                    ProRiderApp()
                }
            }
        }
    }
}
