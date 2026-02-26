package com.example.csce546_examples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

// ViewModel: Separates data and business logic from the UI.
// This splits the data saving logic from the UI, making it maintain screen rotations
class ShoppingViewModel : ViewModel() {
    // mutableStateListOf tells Compose to redraw the list when items are added or removed
    // Made list long enough to have it go off of the screen to show the scrolling
    val shoppingList = mutableStateListOf(
        "Apples",
        "Milk",
        "Bread",
        "Apples",
        "Milk",
        "Bread",
        "Apples",
        "Milk",
        "Bread",
        "Apples",
        "Milk",
        "Bread",
        "Apples",
        "Milk",
        "Bread"
    )

    // Generic add and remove functions, I don't think I need to explain these
    fun addItem(item: String) {
        if (item.isNotBlank()) {
            shoppingList.add(item)
        }
    }

    fun removeItem(item: String) {
        shoppingList.remove(item)
    }
}

class MainActivity : ComponentActivity() {
    // Create the viewModel in the activity, not the composable
    // This links the viewModel to the activity, which isn't destroyed on rotations
    private val viewModel by viewModels<ShoppingViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ShoppingListScreen(viewModel)
                }
            }
        }
    }
}

// Nothing super special here, the composable takes in the viewModel as an argument
// This allows it to call functions from the viewModel and access data inside of it
@Composable
fun ShoppingListScreen(viewModel: ShoppingViewModel) {
    var inputText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                label = { Text("Add an item") }
            )
            Spacer(modifier = Modifier.width(8.dp))

            // Notice the button here, it calls the add item function, passing in the remembered text from the top of the composable
            Button(
                onClick = {
                    viewModel.addItem(inputText)
                    inputText = ""
                }
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // This column updates when something in the list changes

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(viewModel.shoppingList) { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = item, style = MaterialTheme.typography.bodyLarge)

                    IconButton(onClick = { viewModel.removeItem(item) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete Item")
                    }
                }
                HorizontalDivider()
            }
        }
    }
}