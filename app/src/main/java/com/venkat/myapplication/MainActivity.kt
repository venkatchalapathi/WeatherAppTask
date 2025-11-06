package com.venkat.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.venkat.myapplication.ui.theme.MyApplicationTheme
import com.venkat.myapplication.viewmodel.LocationViewModel
import com.venkat.myapplication.viewmodel.UiState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier,viewModel: LocationViewModel = viewModel()) {

    val uiState by viewModel.uistate.collectAsState()

    when(uiState){
        is UiState.Loading -> {
            Text(text = "Loading...", modifier = modifier)
        }
        is UiState.Success -> {
            val data = (uiState as UiState.Success).data
            Text(text = "Location: ${data.location.name}, ${data.location.region}, ${data.location.country}", modifier = modifier)
        }
        is UiState.Error -> {
            val message = (uiState as UiState.Error).message
            Text(text = "Error: $message", modifier = modifier)
        }
    }
}

