package com.iftekharrafi.nestednavigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.iftekharrafi.nestednavigation3.navigation.RootGraph
import com.iftekharrafi.nestednavigation3.ui.theme.NestedNavigation3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NestedNavigation3Theme {
                RootGraph()
            }
        }
    }
}

