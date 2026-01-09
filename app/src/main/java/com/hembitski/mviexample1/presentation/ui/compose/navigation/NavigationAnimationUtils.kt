package com.hembitski.mviexample1.presentation.ui.compose.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import androidx.navigation3.ui.NavDisplay

object NavigationAnimationUtils {
    private val noneAndNone: ContentTransform = EnterTransition.None togetherWith ExitTransition.None
    val none =
        NavDisplay.transitionSpec { noneAndNone } + NavDisplay.popTransitionSpec { noneAndNone }
}