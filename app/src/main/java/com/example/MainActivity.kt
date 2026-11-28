package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.AgroDatabase
import com.example.data.local.FarmerPreferences
import com.example.data.repository.AgroRepository
import com.example.ui.AgroViewModel
import com.example.ui.navigation.AgroSathiRoot
import com.example.ui.theme.AgroSathiTheme

class MainActivity : ComponentActivity() {

    private val repository by lazy {
        val db = AgroDatabase.getInstance(applicationContext)
        val prefs = FarmerPreferences(applicationContext)
        AgroRepository(db.enquiryDao(), prefs)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgroSathiTheme {
                val agroViewModel: AgroViewModel = viewModel(
                    factory = AgroViewModel.Factory(repository)
                )
                AgroSathiRoot(viewModel = agroViewModel)
            }
        }
    }
}
