package com.pal.tweetzy

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pal.tweetzy.screens.CategoryScreen
import com.pal.tweetzy.screens.LoginScreen
import com.pal.tweetzy.screens.SocialLoginScreen
import com.pal.tweetzy.screens.TweetsListScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text("Tweetzy")
                        }, colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Black, titleContentColor = Color.White
                        )
                    )
                }
            ) {
                Box(modifier = Modifier.padding(it)) {
                    AppRoute()
                }
            }
        }
    }

    @Composable
    fun AppRoute() {
        val navController = rememberNavController()
        val mContext = LocalContext.current
        NavHost(navController, startDestination = "login") {
            composable("login") {
                LoginScreen {
                    if (it == 0)
                        navController.navigate("category")
                    else
                        navController.navigate("social")
                }
            }

            composable("social") {
                SocialLoginScreen {
                    when (it) {
                        1 -> navController.navigate("login")
                        2 -> navController.navigate("category")
                        3 -> {
                            Toast.makeText(
                                mContext,
                                "Sign up form under progress",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }

            composable("category") {
                CategoryScreen {
                    navController.navigate("tweets/$it")
                }
            }

            composable(
                "tweets/{category}", arguments = listOf(
                    navArgument("category") {
                        type = NavType.StringType
                    }
                )) {
                TweetsListScreen()
            }
        }
    }
}