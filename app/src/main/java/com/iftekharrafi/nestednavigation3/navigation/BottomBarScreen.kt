package com.iftekharrafi.nestednavigation3.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.runtime.saveable.Saver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

val bottomBarItems = listOf<BottomBarScreen>(
    BottomBarScreen.Home,
    BottomBarScreen.Account,
    BottomBarScreen.Settings
)

@Serializable
sealed class BottomBarScreen(
    val title: String,
    @Contextual val selectedItem: ImageVector,
    @Contextual val unSelectedItem: ImageVector
) : NavKey {
    @Serializable
    data object Home : BottomBarScreen(
        title = "Home",
        selectedItem = Icons.Filled.Home,
        unSelectedItem = Icons.Outlined.Home
    )

    @Serializable
    data object Account : BottomBarScreen(
        title = "Account",
        selectedItem = Icons.Filled.Person,
        unSelectedItem = Icons.Outlined.Person
    )

    @Serializable
    data object Settings : BottomBarScreen(
        title = "Settings",
        selectedItem = Icons.Filled.Settings,
        unSelectedItem = Icons.Outlined.Settings
    )
}

val BottomBarScreenSaver = Saver<BottomBarScreen, String>(
    save = { it::class.simpleName ?: "Unknown" },
    restore = {
        when (it) {
            BottomBarScreen.Home::class.simpleName -> BottomBarScreen.Home
            BottomBarScreen.Account::class.simpleName -> BottomBarScreen.Account
            BottomBarScreen.Settings::class.simpleName -> BottomBarScreen.Settings
            else -> BottomBarScreen.Home
        }
    }
)
