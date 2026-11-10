package com.example.jetpackcomposecountryselector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcomposecountryselector.ui.screen.MainScreen
import com.example.jetpackcomposecountryselector.ui.theme.JetpackComposeCountrySelectorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeCountrySelectorTheme {
                MainScreen()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DropDownMenuWithSearchPreview() {
    JetpackComposeCountrySelectorTheme {}
}