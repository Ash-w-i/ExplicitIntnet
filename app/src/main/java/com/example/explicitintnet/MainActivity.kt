package com.example.explicitintnet

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
// Call MainScreen and pass the instructions for the buttons
            MainScreen(
                onGoToA = { context.startActivity(Intent(context, ActivityA::class.java)) },
                onGoToB = { context.startActivity(Intent(context, ActivityB::class.java)) }
            )
        }
    }


    @Composable
    fun MainScreen(
        onGoToA: () -> Unit = {}, // Default empty lambda for Preview
        onGoToB: () -> Unit = {} // Default empty lambda for Preview
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onGoToA, // Call the passed function

                modifier = Modifier.padding(16.dp)
            ) {
                Text("Go to Activity A")
            }

            Button(
                onClick = onGoToB, // Call the passed function
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Go to Activity B")
            }
        }
    }

    // --- The Preview Function ---
    @Preview(showBackground = true)
    @Composable
    fun MainScreenPreview() {
        MainScreen()
    }}

