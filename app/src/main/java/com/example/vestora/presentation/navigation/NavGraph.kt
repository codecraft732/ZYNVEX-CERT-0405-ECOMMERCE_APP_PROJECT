package com.example.vestora.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vestora.presentation.auth.forgot.ForgotScreen
import com.example.vestora.presentation.auth.forgot.ForgotViewModel
import com.example.vestora.presentation.auth.login.LogInScreen
import com.example.vestora.presentation.auth.login.LogInViewModel
import com.example.vestora.presentation.auth.signup.SignUpScreen
import com.example.vestora.presentation.auth.signup.SignUpViewModel
import com.example.vestora.presentation.onboardingscreens.FristInterScreen
import com.example.vestora.presentation.onboardingscreens.SecondInterScreen
import com.example.vestora.presentation.onboardingscreens.ThirdInterScreen
import com.example.vestora.presentation.splashscreen.SplashScreen
import com.example.vestora.presentation.userpref.UserPreferencesViewModel
import androidx.navigation.toRoute
import com.example.vestora.domain.usecase.GoogleSignInUseCase
import com.example.vestora.presentation.cart.CartScreen
import com.example.vestora.presentation.products.ProductDetailScreen
import com.example.vestora.presentation.products.ProductListScreen
import com.example.vestora.presentation.search.SearchScreen
import com.example.vestora.presentation.settings.SettingsScreen
import com.example.vestora.presentation.wishlist.WishlistScreen


@Composable
fun AppNavigation() {
    // Inside NavGraph / Screens
    val logInViewModel: LogInViewModel = hiltViewModel()
    val signUpViewModel: SignUpViewModel = hiltViewModel()
    val googleSignInUseCase: GoogleSignInUseCase
    val forgotViewModel: ForgotViewModel = hiltViewModel()
    val userPreferencesViewModel: UserPreferencesViewModel = hiltViewModel()

    // Observe user preferences state
    val userPreferencesState by userPreferencesViewModel.state.collectAsState()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SplashScreen
    ) {


        composable<Routes.SplashScreen> {
            SplashScreen(
                onFinish = {
                    val destination = when {
                        userPreferencesState.isLoggedIn -> Routes.ProductListScreen
                        userPreferencesState.isFirstTimeLogin -> Routes.OnboardingScreen1
                        else -> Routes.LoginScreen
                    }

                    navController.navigate(destination) {
                        popUpTo(Routes.SplashScreen) { inclusive = true }
                    }
                }
            )
        }
        // ---- Onboarding ----
        composable<Routes.OnboardingScreen1> {
            FristInterScreen(navController)
        }
        composable<Routes.OnboardingScreen2> {
            SecondInterScreen(navController)
        }
        composable<Routes.OnboardingScreen3> {
            ThirdInterScreen(navController)
        }


        composable<Routes.LoginScreen> {
            val logInViewModel: LogInViewModel = hiltViewModel()
            LogInScreen(
                logInViewModel = logInViewModel,
                onLogin = {
                    navController.navigate(Routes.ProductListScreen) {

                        popUpTo<Routes.OnboardingScreen1> {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onForgot = { navController.navigate(Routes.ForgetPasswordScreen) },
                onSignUp = { navController.navigate(Routes.SignUpScreen) },
                navHostController = navController
            )
        }

        // ---- Sign Up ----
        composable<Routes.SignUpScreen> {
            val signUpViewModel: SignUpViewModel = hiltViewModel()
            SignUpScreen(
                signUpViewModel = signUpViewModel,
                state = signUpViewModel.state,
                onLogIn = {
                    navController.navigate(Routes.LoginScreen) {
                        popUpTo(Routes.SignUpScreen) { inclusive = true }
                    }
                },
                onForgot = { navController.navigate(Routes.ForgetPasswordScreen) },
                onSignUp = {
//                    Routes.ProductListScreen
                    navController.navigate(Routes.LoginScreen) {
                        popUpTo(Routes.SignUpScreen) { inclusive = true }
                    }
                }
            )
        }

        // ---- Forgot Password ----
        composable<Routes.ForgetPasswordScreen> {
            val forgotViewModel: ForgotViewModel = hiltViewModel()
            ForgotScreen(
                forgotViewModel = forgotViewModel,
                onLogin = {
                    navController.navigate(Routes.LoginScreen) {
                        popUpTo(Routes.ForgetPasswordScreen) { inclusive = true }
                    }
                }
            )
        }



        composable<Routes.ProductListScreen> {
            ProductListScreen(
                navController = navController
            )
        }

        composable<Routes.ProductDetailScreen> { backStackEntry ->
            val args = backStackEntry.toRoute<Routes.ProductDetailScreen>() // it convert to object
            ProductDetailScreen(
                navController = navController,
                productId = args.productId
            )
        }


        composable<Routes.WishlistScreen> {
            WishlistScreen(
                navController = navController
            )
        }

        composable<Routes.CartScreen> {
            CartScreen(
                navController = navController
            )
        }

        composable<Routes.SearchScreen> {
            SearchScreen(
                navController = navController
            )
        }

        composable<Routes.SettingsScreen> {
            SettingsScreen(
                navController = navController
            )
        }
    }
}
