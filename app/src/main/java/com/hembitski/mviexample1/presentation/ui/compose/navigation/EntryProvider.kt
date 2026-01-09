package com.hembitski.mviexample1.presentation.ui.compose.navigation

import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import com.hembitski.mviexample1.presentation.feature.main.MainScreen
import com.hembitski.mviexample1.presentation.feature.onboarding.OnboardingScreen
import com.hembitski.mviexample1.presentation.feature.splash.SplashScreen

fun appEntryProvider(navigator: AppNavigator) = entryProvider<NavKey> {
    entry<Route.Splash>(metadata = NavigationAnimationUtils.none) {
        SplashScreen { navigator.handle(it) }
    }

    entry<Route.Onboarding>(metadata = NavigationAnimationUtils.none) {
        OnboardingScreen { navigator.handle(it) }
    }

    entry<Route.Main>(metadata = NavigationAnimationUtils.none) {
        MainScreen { navigator.handle(it) }
    }
}