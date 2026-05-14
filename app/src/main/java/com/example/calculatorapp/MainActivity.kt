package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var num1 by remember { mutableStateOf("") }
            var num2 by remember { mutableStateOf("") }
            var result by remember { mutableStateOf("") }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {

                OutlinedTextField(
                    value = num1,
                    onValueChange = { num1 = it },
                    label = { Text("First Number") }
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = num2,
                    onValueChange = { num2 = it },
                    label = { Text("Second Number") }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {

                    val answer =
                        num1.toDouble() + num2.toDouble()

                    result = "Answer: $answer"

                }) {
                    Text("Add Numbers")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = result,
                    fontSize = 24.sp
                )
            }
        }
    }
}