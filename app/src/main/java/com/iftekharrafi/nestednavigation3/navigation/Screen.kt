package com.iftekharrafi.nestednavigation3.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    data object Auth : Screen
    @Serializable
    data object BottomNav : Screen
}