package com.hembitski.mviexample1.presentation.ui.compose.navigation

import com.hembitski.mviexample1.presentation.feature.main.MainScreenResult
import com.hembitski.mviexample1.presentation.feature.onboarding.OnboardingScreenResult
import com.hembitski.mviexample1.presentation.feature.splash.SplashScreenResult

interface AppNavigator {
    fun handle(result: SplashScreenResult)
    fun handle(result: OnboardingScreenResult)
    fun handle(result: MainScreenResult)
}