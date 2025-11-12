package com.apps.ecuasport.btngdm.navigation

sealed class Screen(val route: String) {
    object Loading : Screen("loading")
    object MainMenu : Screen("main_menu")
    object SportMenu : Screen("sport_menu")
    object Settings : Screen("settings")
    object TeamSelection : Screen("team_selection")
    object Simulation : Screen("simulation")
    object Statistics : Screen("statistics")
    object HighScore : Screen("high_score")
}

