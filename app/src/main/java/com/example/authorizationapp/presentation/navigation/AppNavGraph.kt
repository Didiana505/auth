package com.example.authorizationapp.presentation.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.authorizationapp.data.AppModule
import com.example.authorizationapp.domain.usecase.LogoutUseCase
import com.example.authorizationapp.presentation.detail.UserDetailScreen
import com.example.authorizationapp.presentation.login.LoginScreen
import com.example.authorizationapp.presentation.users.UsersListScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable(route = "login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("users") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(route = "users") {
            UsersListScreen(
                onUserClick = { userId ->
                    navController.navigate("user_detail/$userId")
                },
                onLogoutClick = {
                    logoutAndOpenLogin(
                        context = context,
                        onFinished = {
                            navController.navigate("login") {
                                popUpTo("users") {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }
            )
        }

        composable(
            route = "user_detail/{userId}",
            arguments = listOf(
                navArgument("userId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: 0

            UserDetailScreen(
                userId = userId,
                onBackClick = {
                    navController.popBackStack()
                },
                onLogoutSuccess = {
                    navController.navigate("login") {
                        popUpTo("users") {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

private fun logoutAndOpenLogin(
    context: Context,
    onFinished: () -> Unit
) {
    CoroutineScope(Dispatchers.Main).launch {
        val authRepository = AppModule.provideAuthRepository(context)
        val logoutUseCase = LogoutUseCase(authRepository)

        logoutUseCase()
        onFinished()
    }
}