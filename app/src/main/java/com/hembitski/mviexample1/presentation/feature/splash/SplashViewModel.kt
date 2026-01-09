package com.hembitski.mviexample1.presentation.feature.splash

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hembitski.mviexample1.domain.entry.StartTypeEntry
import com.hembitski.mviexample1.domain.usecase.FetchStartTypeUseCase
import com.hembitski.mviexample1.domain.usecase.call
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val fetchStartTypeUseCase: FetchStartTypeUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<SplashContract.State>(SplashContract.State.Progress)
    val uiState: StateFlow<SplashContract.State> = _uiState

    private val _uiEffect = MutableStateFlow<SplashContract.Effect?>(null)
    val uiEffect: StateFlow<SplashContract.Effect?> = _uiEffect

    init {
        viewModelScope.launch {
            val startType = fetchStartTypeUseCase.call()
            when (startType) {
                StartTypeEntry.FirstStart -> _uiState.value = SplashContract.State.FirstStart
                StartTypeEntry.RegularStart -> _uiEffect.value = SplashContract.Effect.RegularStart
                StartTypeEntry.SomeSpecialStart -> _uiEffect.value = SplashContract.Effect.SomeSpecialStart
            }
        }
    }

    fun onEffectHandled() {
        _uiEffect.value = null
    }

    fun onIntent(intent: SplashContract.Intent) {
        when (intent) {
            SplashContract.Intent.ContinueFirstStart -> onContinueFirstStart()
            SplashContract.Intent.Interrupt -> interruptTest()
            SplashContract.Intent.Test_1_Start -> startTest()
        }
    }

    private fun onContinueFirstStart() {
        viewModelScope.launch {
            //log action or some other work here
            _uiEffect.value = SplashContract.Effect.FirstStart
        }
    }
    //////
    private var scope: CoroutineScope? = null
    private var counter = 0

    private fun startTest() {
        Log.d("HMfilterOkHttp", "startTest")
        scope?.cancel()
        scope = CoroutineScope(Dispatchers.Default)
        counter = 0

        scope?.launch {
            while (true) {
                log(counter++)
            }
        }
    }

    private suspend fun log(i: Int) {
//        Log.d("HMfilterOkHttp", "next i: $i isActive - $isActive")
        var a = 0
        for (i in 0..100_000_000) {
            a++
        }
    }

    private suspend fun log1(i: Int) {
        Log.d("HMfilterOkHttp", "next i: $i")
        delay(300)
    }

    private fun interruptTest() {
        Log.d("HMfilterOkHttp", "interruptTest")
        scope?.cancel()
        scope = null
    }
}