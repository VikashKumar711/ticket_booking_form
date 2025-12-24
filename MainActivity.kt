package com.example.myapplication3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication3.ui.theme.MyApplication3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Implicit(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun Implicit(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var ticketPrice by remember { mutableStateOf("") }
    var numberOfSeats by remember { mutableStateOf("") }
    var amountPaid by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )
        TextField(
            value = ticketPrice,
            onValueChange = { ticketPrice = it },
            label = { Text("Ticket Price") }
        )
        TextField(
            value = numberOfSeats,
            onValueChange = { numberOfSeats = it },
            label = { Text("Number of Seats") }
        )
        TextField(
            value = amountPaid,
            onValueChange = { amountPaid = it },
            label = { Text("Amount Paid") }
        )

        Button(onClick = {
            val price = ticketPrice.toDoubleOrNull()
            val seats = numberOfSeats.toIntOrNull()
            val paid = amountPaid.toDoubleOrNull()

            if (name.isNotBlank() && price != null && seats != null && paid != null && paid == (price * seats)) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Ticket Details: Name=$name, Paid=$paid")
                }
                context.startActivity(intent)
            } else {
                Toast.makeText(context, "Invalid user name or amount", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Button")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplication3Theme {
        Implicit()
    }
}