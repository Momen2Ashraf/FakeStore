package com.example.fakestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import com.example.fakestore.screens.DetailScreen
import com.example.fakestore.screens.MainScreen
import com.example.fakestore.ui.theme.FakeStoreTheme
import com.example.fakestore.viewmodel.ProductsViewModel
import kotlin.getValue

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FakeStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->}
            }
        }
    }
}
