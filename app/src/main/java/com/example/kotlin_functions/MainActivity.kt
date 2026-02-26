package com.example.kotlin_functions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_functions.ui.theme.Kotlin_FunctionsTheme

// 1. EXTENSION FUNCTION
fun String.toHeader(): String = ">> $this <<"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Kotlin_FunctionsTheme {
                var isActive by remember { mutableStateOf(false) }
                val backgroundColor = if (isActive) Color(0xFFBBDEFB) else Color.White

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = backgroundColor
                ) {
                    // 2. HIGHER-ORDER FUNCTION
                    MainScreen(name = "Ruthvik") {
                        isActive = !isActive
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen(name: String, onToggle: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally, // Centers items horizontally
        verticalArrangement = Arrangement.Center           // Centers items vertically
    ) {
        // Aligned and styled text as requested
        Text(
            text = "Welcome ${name.toHeader()} Click the Button To change Background Color",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 34.sp,
            textAlign = TextAlign.Center, // Ensures multi-line text is centered
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onToggle() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BCD4))
        ) {
            Text("Trigger Lambda Reveal", color = Color.White)
        }
    }
}

// --- PREVIEW SECTION ---
@Preview(showBackground = true)
@Composable
fun CleanPreview() {
    Kotlin_FunctionsTheme {
        MainScreen(name = "Ruthvik", onToggle = {})
    }
}