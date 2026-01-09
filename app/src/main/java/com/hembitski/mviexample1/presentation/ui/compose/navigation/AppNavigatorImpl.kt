package com.hembitski.mviexample1.presentation.ui.compose.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.hembitski.mviexample1.presentation.feature.main.MainScreenResult
import com.hembitski.mviexample1.presentation.feature.onboarding.OnboardingScreenResult
import com.hembitski.mviexample1.presentation.feature.splash.SplashScreenResult

class AppNavigatorImpl(
    private val backstack: NavBackStack<NavKey>
) : AppNavigator {

    fun pop() {
        if (backstack.isNotEmpty()) {
            backstack.removeLastOrNull()
        }
    }

    override fun handle(result: SplashScreenResult) {
        when(result) {
            SplashScreenResult.FirstStart -> replaceLast(Route.Onboarding)
            SplashScreenResult.RegularStart -> replaceLast(Route.Main)
            SplashScreenResult.SomeSpecialStart -> TODO()
        }
    }

    override fun handle(result: OnboardingScreenResult) {
        TODO()
    }

    override fun handle(result: MainScreenResult) {
        TODO()
    }

    private fun replaceLast(navKey: NavKey) {
        if (backstack.isNotEmpty()) {
            backstack.removeLastOrNull()
        }
        backstack.add(navKey)
    }

    private fun add(navKey: NavKey) {
        backstack.add(navKey)
    }
}