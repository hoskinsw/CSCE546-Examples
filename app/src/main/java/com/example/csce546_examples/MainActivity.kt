package com.example.csce546_examples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PlayerCardScreen()
                }
            }
        }
    }
}

@Composable
fun PlayerCardScreen() {
    // Column: Arranges items vertically
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Modifier Order:
        //  Note the difference between the two examples
        //  Text 1 has the background first, then padding
        //  This causes it to draw the background and then push the border outward, away from the text
        Text(
            text = "Player 1",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
        )

        // Spacer: Adds vertical space
        Spacer(modifier = Modifier.height(24.dp))

        // Modifier order #2:
        //  This one creates the padding first, then the background, then the padding again
        //  This creates an invisible "wall" around the text first, then draws the background, then
        //  pushes that background out from the text

        // I have included this same text with each combination of the paddings to show what I mean
        Row(
            modifier = Modifier
                .padding(16.dp)
                .background(Color.Cyan)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Level: 42", fontWeight = FontWeight.SemiBold)
            Text("Class: Mage", fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .padding(16.dp)
                .background(Color.Cyan),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Level: 42", fontWeight = FontWeight.SemiBold)
            Text("Class: Mage", fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .background(Color.Cyan)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Level: 42", fontWeight = FontWeight.SemiBold)
            Text("Class: Mage", fontWeight = FontWeight.SemiBold)
        }

        // The last one looks the same as the first, but it doesn't have quite as much invisible
        // border around it
    }
}