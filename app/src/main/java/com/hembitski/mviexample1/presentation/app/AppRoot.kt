package com.hembitski.mviexample1.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hembitski.mviexample1.presentation.ui.compose.navigation.AppNavigatorImpl
import com.hembitski.mviexample1.presentation.ui.compose.navigation.Route
import com.hembitski.mviexample1.presentation.ui.compose.navigation.appEntryProvider

@Composable
fun AppRoot(viewModel: AppViewModel) {
    AppRootContent()
}

@Composable
private fun AppRootContent() {
    val stack = rememberNavBackStack(Route.Splash)
    val navigator = remember(stack) { AppNavigatorImpl(stack) }

    NavDisplay(
        backStack = stack,
        onBack = { navigator.pop() },
        entryProvider = appEntryProvider(navigator = navigator),
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        )
    )
}
