package com.example.complaintapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.complaintapp.data.FirebaseRepository
import com.example.complaintapp.models.Complaint
import com.example.complaintapp.models.getInitialComplaints
import com.example.complaintapp.ui.screens.ComplaintDetailScreen
import com.example.complaintapp.ui.screens.ComplaintFormScreen
import com.example.complaintapp.ui.screens.ComplaintListScreen
import com.example.complaintapp.ui.screens.SplashScreen
import com.example.complaintapp.ui.screens.SuccessScreen
import com.example.complaintapp.ui.theme.ComplaintAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComplaintAppTheme {
                val navController = rememberNavController()
                var complaints by remember { mutableStateOf(getInitialComplaints()) }
                var selectedComplaint by remember { mutableStateOf<Complaint?>(null) }
                var successTitle by remember { mutableStateOf("") }
                val firebaseRepository = remember { FirebaseRepository() }

                LaunchedEffect(Unit) {
                    val firebaseComplaints = firebaseRepository.getComplaints()
                    if (firebaseComplaints.isNotEmpty()) {
                        complaints = firebaseComplaints
                    }
                }

                NavHost(navController = navController, startDestination = "splash") {
                    composable("splash") {
                        SplashScreen(
                            onNavigateToList = {
                                navController.navigate("list") {
                                    popUpTo("splash") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("list") {
                        ComplaintListScreen(
                            complaints = complaints,
                            onComplaintClick = { complaint ->
                                selectedComplaint = complaint
                                navController.navigate("detail")
                            },
                            onFabClick = {
                                navController.navigate("form")
                            }
                        )
                    }

                    composable("form") {
                        ComplaintFormScreen(
                            onNavigateBack = {
                                navController.popBackStack()
                            },
                            onSubmitSuccess = { newComplaint ->
                                complaints = listOf(newComplaint) + complaints
                                successTitle = newComplaint.title

                                // Upload to Firebase
                                kotlinx.coroutines.GlobalScope.launch {
                                    firebaseRepository.addComplaint(newComplaint)
                                }

                                navController.navigate("success") {
                                    popUpTo("form") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("detail") {
                        selectedComplaint?.let { complaint ->
                            ComplaintDetailScreen(
                                complaint = complaint,
                                onNavigateBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }

                    composable("success") {
                        SuccessScreen(
                            complaintTitle = successTitle,
                            onNavigateToList = {
                                navController.navigate("list") {
                                    popUpTo("success") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
