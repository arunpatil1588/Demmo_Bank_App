package com.example.bankapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bankapp.di.ViewModelFactory
import com.example.bankapp.ui.home.HomeViewModel
import com.example.bankapp.ui.login.LoginScreen
import com.example.bankapp.ui.login.LoginViewModel
import com.example.bankapp.ui.main.MainScreen
import com.example.bankapp.ui.main.MainViewModel
import com.example.bankapp.ui.splash.SplashScreen
import com.example.bankapp.ui.theme.BankAppTheme

class MainActivity : ComponentActivity() {

    private val viewModelFactory = ViewModelFactory()
    private val mainViewModel: MainViewModel by viewModels { viewModelFactory }
    private val loginViewModel: LoginViewModel by viewModels { viewModelFactory }
    private val homeViewModel: HomeViewModel by viewModels { viewModelFactory }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val isDarkTheme by mainViewModel.isDarkTheme.collectAsState()

            BankAppTheme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {
                    composable("splash") {
                        SplashScreen(
                            onSplashFinished = {
                                navController.navigate("login") {
                                    popUpTo("splash") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("login") {
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = {
                                mainViewModel.setLoggedIn(true)
                                navController.navigate("main") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("main") {
                        MainScreen(
                            homeViewModel = homeViewModel,
                            mainViewModel = mainViewModel,
                            onLogout = {
                                navController.navigate("login") {
                                    popUpTo("main") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
