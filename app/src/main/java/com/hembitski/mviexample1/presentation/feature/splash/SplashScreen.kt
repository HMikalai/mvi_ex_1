package com.hembitski.mviexample1.presentation.feature.splash

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hembitski.mviexample1.presentation.ui.compose.ScreenPreviewPhone
import com.hembitski.mviexample1.presentation.ui.compose.theme.AppTheme

@Composable
fun SplashScreen(onScreenResult: (SplashScreenResult) -> Unit) {
    val viewModel: SplashViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val uiEffect by viewModel.uiEffect.collectAsStateWithLifecycle()

    LaunchedEffect(uiEffect) {
        val effect = uiEffect ?: return@LaunchedEffect
        when (effect) {
            SplashContract.Effect.FirstStart -> onScreenResult(SplashScreenResult.FirstStart)
            SplashContract.Effect.RegularStart -> onScreenResult(SplashScreenResult.RegularStart)
            SplashContract.Effect.SomeSpecialStart -> onScreenResult(SplashScreenResult.SomeSpecialStart)
        }
        viewModel.onEffectHandled()
    }

    SplashScreenContent(state = state) { viewModel.onIntent(it) }
}

@Composable
private fun SplashScreenContent(
    state: SplashContract.State,
    onIntent: (SplashContract.Intent) -> Unit
) {
    when (state) {
        SplashContract.State.FirstStart -> FirstStartContent(onIntent = onIntent)
        SplashContract.State.Progress -> Unit
        SplashContract.State.Regular -> Unit
    }
}

@Composable
private fun FirstStartContent(onIntent: (SplashContract.Intent) -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.weight(1f))
        MainButton(text = "Start Test 1") { onIntent(SplashContract.Intent.Test_1_Start) }
        Spacer(modifier = Modifier.height(20.dp))
        MainButton(text = "Interrupt") { onIntent(SplashContract.Intent.Interrupt) }
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun MainButton(text: String, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = text)
    }
}

@ScreenPreviewPhone
@Composable
private fun SplashScreenContentPreview() {
    AppTheme() {
        SplashScreenContent(
            state = SplashContract.State.FirstStart
        ) {}
    }
}
