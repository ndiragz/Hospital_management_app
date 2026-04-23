package com.example.hospitalmanagementsystempart2.data


import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_DASHBOARD
import com.example.hospitalmanagementsystempart2.models.PatientModel
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_ADD_PATIENT
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_LOGIN
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_REGISTER
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_UPDATE_PATIENT
import com.example.hospitalmanagementsystempart2.navigation.ROUTE_VIEW_PATIENT
import com.example.hospitalmanagementsystempart2.ui.theme.screens.dashboard.DashboardScreen
import com.example.hospitalmanagementsystempart2.ui.theme.screens.login.LoginScreen
import com.example.hospitalmanagementsystempart2.ui.theme.screens.patient.AddPatientScreen
import com.example.hospitalmanagementsystempart2.ui.theme.screens.patient.PatientListScreen
import com.example.hospitalmanagementsystempart2.ui.theme.screens.patient.UpdatePatientScreen
import com.example.hospitalmanagementsystempart2.ui.theme.screens.register.RegisterScreen
import com.google.firebase.auth.FirebaseAuth

import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_ADD_PATIENT){
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_REGISTER) { RegisterScreen(navController) }
        composable(ROUTE_LOGIN) { LoginScreen(navController) }
        composable(ROUTE_DASHBOARD) { DashboardScreen(navController) }
        composable(ROUTE_ADD_PATIENT) { AddPatientScreen(navController) }
        composable(ROUTE_VIEW_PATIENT) { PatientListScreen(navController) }
        composable(ROUTE_UPDATE_PATIENT,
            arguments = listOf(
                navArgument("patientId")
                {type = NavType.StringType})) {
            backStackEntry ->
            val patientId = backStackEntry.arguments?.getString("patientId")!!
            UpdatePatientScreen(navController,patientId)
        }

    }
}
