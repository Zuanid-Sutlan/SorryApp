package com.dreamcode.sorryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dreamcode.sorryapp.ui.theme.SorryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SorryAppTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    NavHost(navController = navController, startDestination = "intro") {
                        composable("intro") {
                            IntroScreen {
                                navController.navigate("apology")
                            }
                        }
                        composable("apology") {
                            SpecialApologyScreen {
                                navController.navigate("celebration")
                            }
                        }
                        composable("celebration") {
                            NameCelebrationScreen {
                                navController.navigate("ending")
                            }
                        }
                        composable("ending") {
                            UniverseRepairScreen()
                        }
                    }
                }
            }
        }
    }
}
