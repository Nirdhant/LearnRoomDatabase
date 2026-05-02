package com.example.learnroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.Room
import com.example.learnroom.screen.ContactScreen
import com.example.learnroom.ui.theme.LearnRoomTheme

class MainActivity : ComponentActivity(){
private val db by lazy {
    Room.databaseBuilder(
        applicationContext,
        ContactDatabase::class.java,
        "contacts.db"
    ).build()
}
// implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.x"

    private val viewModel by viewModels<ContactViewModel>(
        factoryProducer = {
            viewModelFactory {
                initializer {
                    ContactViewModel(db.dao)
                }
            }
        }
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnRoomTheme {
                val state = viewModel.state.collectAsState()
                ContactScreen(state = state.value, onEvent = viewModel::onEvent)
            }
        }
    }
}

