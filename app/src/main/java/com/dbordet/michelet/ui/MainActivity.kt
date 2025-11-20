package com.dbordet.michelet.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dbordet.michelet.ui.theme.MicheletTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MicheletTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val waitingTime = viewModel.state.collectAsStateWithLifecycle("Loading").value
                    Text(text = waitingTime, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
