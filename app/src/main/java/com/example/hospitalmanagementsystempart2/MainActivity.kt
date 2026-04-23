package com.example.hospitalmanagementsystempart2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hospitalmanagementsystempart2.ui.theme.HospitalManagementSystemPart2Theme
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.hospitalmanagementsystempart2.data.AppNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        // ✅ Install splash BEFORE super.onCreate()
        installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HospitalManagementSystemPart2Theme {
                AppNavHost()
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    HospitalManagementSystemPart2Theme {
        Greeting("Android")
    }
}
