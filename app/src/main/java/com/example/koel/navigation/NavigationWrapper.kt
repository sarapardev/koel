package com.example.koel.navigation
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.koel.navigation.Routes.*
import com.example.koel.screens.home.HomeScreen
import com.example.koel.screens.login.LoginScreen
import com.example.koel.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Routes.Login)
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<Routes.Login> {
                LoginScreen(loginViewModel = LoginViewModel(),
                    goToLogin = {
                        backStack.add(Home(
                            userName = it,
                            name = it
                        ))
                    }

                )
            }
            entry<Routes.Home> { key ->
                HomeScreen(key.name) {
                    backStack.removeLastOrNull() ?: Login
                }
            }
        }
    )
}