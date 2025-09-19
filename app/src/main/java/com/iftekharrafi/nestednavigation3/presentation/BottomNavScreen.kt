package com.iftekharrafi.nestednavigation3.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.iftekharrafi.nestednavigation3.navigation.BottomBarScreen
import com.iftekharrafi.nestednavigation3.navigation.BottomBarScreenSaver
import com.iftekharrafi.nestednavigation3.navigation.bottomBarItems

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun BottomNavScreen() {
    val backStack = rememberNavBackStack<BottomBarScreen>(BottomBarScreen.Home)

    var currentBottomBarScreen: BottomBarScreen by rememberSaveable(
        stateSaver = BottomBarScreenSaver
    ) { mutableStateOf(BottomBarScreen.Home) }


    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomBarItems.forEach { destination ->
                    NavigationBarItem(
                        selected = currentBottomBarScreen == destination,
                        label = {
                            Text(text = destination.title)
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentBottomBarScreen == destination) destination.selectedItem else destination.unSelectedItem ,
                                contentDescription = destination.title
                            )
                        }, onClick = {
                            if (backStack.lastOrNull() != destination) {
                                if (backStack.lastOrNull() in bottomBarItems) {
                                    backStack.removeAt(backStack.lastIndex)
                                }
                                backStack.add(destination)
                                currentBottomBarScreen = destination
                            }
                        }
                    )
                }
            }
        }
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = {backStack.removeLastOrNull()},
            entryDecorators = listOf(
                rememberSavedStateNavEntryDecorator(),
            ),
            entryProvider = entryProvider {

                entry(BottomBarScreen.Home){
                    SampleScreen(screenName = "Home")
                }
                entry(BottomBarScreen.Account){
                    SampleScreen(screenName = "Account")
                }
                entry(BottomBarScreen.Settings){
                    SampleScreen(screenName = "Settings")
                }
            }
        )

    }

}

@Composable
fun SampleScreen(modifier: Modifier = Modifier,screenName : String) {

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = screenName)
    }

}

