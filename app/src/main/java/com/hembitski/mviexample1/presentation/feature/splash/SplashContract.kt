package com.hembitski.mviexample1.presentation.feature.splash

object SplashContract {

    sealed interface Intent {
        data object ContinueFirstStart : Intent
        data object Test_1_Start : Intent
        data object Interrupt : Intent
    }

    sealed interface Effect {
        data object FirstStart : Effect
        data object RegularStart : Effect
        data object SomeSpecialStart : Effect
    }

    sealed class State {
        data object Progress : State()
        data object FirstStart : State()
        data object Regular : State()
    }
}