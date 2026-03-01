package com.example.csce546_examples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

@Serializable
data class RandomUserResponse(
    val results: List<NetworkUser>
)

@Serializable
data class NetworkUser(
    val name: UserName,
    val email: String,
    val picture: UserPicture
)

@Serializable
data class UserName(
    val first: String,
    val last: String
)

@Serializable
data class UserPicture(
    val large: String
)


interface UserApiService {
    @GET("api/")
    suspend fun getRandomUser(): RandomUserResponse
}

class LiveUserRepository(private val apiService: UserApiService) {
    suspend fun fetchUser(): NetworkUser {
        return apiService.getRandomUser().results.first()
    }
}

sealed interface UserUiState {
    data object Idle : UserUiState
    data object Loading : UserUiState
    data class Success(val user: NetworkUser) : UserUiState
    data class Error(val message: String) : UserUiState
}

class UserViewModel(private val repository: LiveUserRepository) : ViewModel() {
    var uiState: UserUiState by mutableStateOf(UserUiState.Idle)
        private set

    fun loadNewUser() {
        uiState = UserUiState.Loading
        viewModelScope.launch {
            try {
                val user = repository.fetchUser()
                uiState = UserUiState.Success(user)
            } catch (e: Exception) {
                uiState = UserUiState.Error(e.message?: "Unknown Internet Error")
            }
        }
    }

    companion object {
        val Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val networkJson = Json { ignoreUnknownKeys = true }

                val retrofit = Retrofit.Builder()
                    .baseUrl("https://randomuser.me/")
                    .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType()))
                    .build()

                val apiService = retrofit.create(UserApiService::class.java)
                val repository = LiveUserRepository(apiService)

                return UserViewModel(repository) as T
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModel: UserViewModel = viewModel(factory = UserViewModel.Factory)
                    RandomUserScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun RandomUserScreen(viewModel: UserViewModel) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (val state = viewModel.uiState) {
            is UserUiState.Idle -> Text("Press the button to get a random person")
            is UserUiState.Loading -> CircularProgressIndicator()
            is UserUiState.Error -> Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
            is UserUiState.Success -> {
                UserUICard(state.user)
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = { viewModel.loadNewUser() },
            enabled = viewModel.uiState !is UserUiState.Loading
        ) {
            Text("Get New Person")
        }
    }
}

@Composable
fun UserUICard(user: NetworkUser) {
    AsyncImage(
        model = user.picture.large,
        contentDescription = "Profile Picture",
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape)
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = "${user.name.first} ${user.name.last}",
        style = MaterialTheme.typography.headlineMedium
    )
    Text(
        text = user.email,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.secondary
    )
}