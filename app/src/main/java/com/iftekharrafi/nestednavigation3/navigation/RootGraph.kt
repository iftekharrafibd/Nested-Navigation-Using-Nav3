package com.iftekharrafi.nestednavigation3.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.iftekharrafi.nestednavigation3.presentation.AuthScreen
import com.iftekharrafi.nestednavigation3.presentation.BottomNavScreen

@Composable
fun RootGraph() {

    val backStack = rememberNavBackStack<Screen>(Screen.Auth)

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryDecorators = listOf(
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator ()
        ),
        entryProvider = entryProvider {

            entry(Screen.Auth) {
                AuthScreen(
                    backStack = backStack
                )
            }

            entry(Screen.BottomNav){
                BottomNavScreen()
            }

        }

    )

}