package com.example.practice1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice1.ui.theme.Practice1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Practice1Theme {
                // Головний UI
                GreetingScreen()
            }
        }
    }
}

@Composable
fun GreetingScreen() {
    // стан введеного імені
    var name by remember { mutableStateOf("") }
    // стан чи потрібно показати привітання
    var showGreeting by remember { mutableStateOf(false) }

    // UI композиція
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Введіть ваше ім’я:",
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        TextField(
            value = name,
            onValueChange = { newName ->
                name = newName
                // якщо ім’я змінюється, ховаємо старе привітання
                showGreeting = false
            },
            placeholder = { Text(text = "Ваше ім'я") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.8f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                showGreeting = true
            },
            enabled = name.isNotBlank(),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "Привітати")
        }
        Spacer(modifier = Modifier.height(24.dp))
        if (showGreeting) {
            Text(
                text = "Привіт, $name!",
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}