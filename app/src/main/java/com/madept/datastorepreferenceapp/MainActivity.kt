package com.madept.datastorepreferenceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.madept.datastorepreferenceapp.ui.screen.EditProfileScreen
import com.madept.datastorepreferenceapp.ui.screen.UserProfileScreen
import com.madept.datastorepreferenceapp.ui.theme.DataStorePreferenceAppTheme
import com.madept.datastorepreferenceapp.ui.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStorePreferenceAppTheme {
                val navController = rememberNavController()
                val viewModel: UserViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "profile"
                ) {
                    composable("profile") {
                        UserProfileScreen(
                            viewModel = viewModel,
                            onEditClick = { navController.navigate("edit_profile") }
                        )
                    }
                    composable("edit_profile") {
                        EditProfileScreen(
                            viewModel = viewModel,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

