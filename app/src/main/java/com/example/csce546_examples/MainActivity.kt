package com.example.csce546_examples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CoinFlipperScreen()
                }
            }
        }
    }
}

@Composable
fun CoinFlipperScreen() {
    // Here we are handling 3 variables, the total amount of each flip and the display text

    // remember: This will maintain state even when the composable updates
    //  it will not remember if the screen is rotated
    var currentSide by remember { mutableStateOf("Press Flip!") }

    // rememberSaveable: Maintains the value, even on rotation
    //  Note: The warning here is fine, it should be mutableIntStateOf since it is an int
    //      but I wanted to just show the basic mutableStateOf here
    var headsCount by rememberSaveable { mutableStateOf(0) }
    var tailsCount by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Text showing the current side of the coin, or instructions if the app just opened or
        // screen is rotated
        Text(
            text = currentSide,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Flip coin button
        Button(
            onClick = {
                val isHeads = Random.nextBoolean()
                if (isHeads) {
                    currentSide = "Heads"
                    // headsCount is a mutableState, so when it changes a recomposition is triggered
                    headsCount++
                } else {
                    currentSide = "Tails"
                    // Same thing as the headsCount
                    tailsCount++
                }
            },
            modifier = Modifier.size(width = 150.dp, height = 60.dp)
        ) {
            Text("Flip Coin", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Displays the count of heads and tails
        Row(
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            Text("Heads: $headsCount", fontSize = 24.sp)
            Text("Tails: $tailsCount", fontSize = 24.sp)
        }
    }
}