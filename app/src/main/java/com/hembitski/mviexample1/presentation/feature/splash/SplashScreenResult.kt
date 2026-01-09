package com.hembitski.mviexample1.presentation.feature.splash

sealed class SplashScreenResult {
    data object FirstStart : SplashScreenResult()
    data object RegularStart : SplashScreenResult()
    data object SomeSpecialStart : SplashScreenResult()
}