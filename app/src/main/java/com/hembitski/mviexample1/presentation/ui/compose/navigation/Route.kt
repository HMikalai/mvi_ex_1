package com.hembitski.mviexample1.presentation.ui.compose.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Route : NavKey {
    @Serializable
    data object Splash : Route()

    @Serializable
    data object Onboarding : Route()

    @Serializable
    data object Main : Route()
}