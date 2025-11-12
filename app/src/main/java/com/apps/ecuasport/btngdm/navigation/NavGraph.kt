package com.apps.ecuasport.btngdm.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.apps.ecuasport.btngdm.data.PreferencesManager
import com.apps.ecuasport.btngdm.model.Leagues
import com.apps.ecuasport.btngdm.model.SportType
import com.apps.ecuasport.btngdm.ui.screens.*
import com.apps.ecuasport.btngdm.viewmodel.GameViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: GameViewModel,
    preferencesManager: PreferencesManager,
    savedBrowserState: android.os.Bundle? = null,
    onSaveBrowserState: ((android.os.Bundle) -> Unit)? = null,
    startDestination: String = Screen.MainMenu.route,
    onHighScoreBackPressed: (((() -> Boolean) -> Unit)?) = null
) {
    val currentSport by viewModel.currentSport.collectAsState()
    val selectedLeague by viewModel.selectedLeague.collectAsState()
    val team1 by viewModel.team1.collectAsState()
    val team2 by viewModel.team2.collectAsState()
    val team1Score by viewModel.team1Score.collectAsState()
    val team2Score by viewModel.team2Score.collectAsState()
    val currentPeriod by viewModel.currentPeriod.collectAsState()
    val timeRemaining by viewModel.timeRemaining.collectAsState()
    val showPeriodBreak by viewModel.showPeriodBreak.collectAsState()
    val periodScores by viewModel.periodScores.collectAsState()
    val matchFinished by viewModel.matchFinished.collectAsState()
    val matchHistory by viewModel.matchHistory.collectAsState()
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Loading.route) {
            LoadingScreen(
                onNavigateToHighScore = {
                    navController.navigate(Screen.HighScore.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToMainMenu = {
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.MainMenu.route) {
            MainMenuScreen(
                onSportSelected = { sport ->
                    viewModel.selectSport(sport)
                    navController.navigate(Screen.SportMenu.route)
                }
            )
        }
        
        composable(Screen.SportMenu.route) {
            currentSport?.let { sport ->
                SportMenuScreen(
                    sportType = sport,
                    onStartSimulation = {
                        if (selectedLeague != null) {
                            navController.navigate(Screen.TeamSelection.route)
                        } else {
                            navController.navigate(Screen.Settings.route)
                        }
                    },
                    onSettings = {
                        navController.navigate(Screen.Settings.route)
                    },
                    onStatistics = {
                        navController.navigate(Screen.Statistics.route)
                    },
                    onBack = {
                        viewModel.backToMainMenu()
                        navController.popBackStack()
                    }
                )
            }
        }
        
        composable(Screen.Settings.route) {
            currentSport?.let { sport ->
                SettingsScreen(
                    sportType = sport,
                    currentLeague = selectedLeague,
                    onLeagueSelected = { league ->
                        viewModel.selectLeague(league)
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        composable(Screen.TeamSelection.route) {
            selectedLeague?.let { league ->
                TeamSelectionScreen(
                    league = league,
                    selectedTeam1 = team1,
                    selectedTeam2 = team2,
                    onTeam1Selected = { team ->
                        viewModel.selectTeam1(team)
                    },
                    onTeam2Selected = { team ->
                        viewModel.selectTeam2(team)
                    },
                    onStartMatch = {
                        viewModel.startSimulation()
                        navController.navigate(Screen.Simulation.route) {
                            popUpTo(Screen.TeamSelection.route) { inclusive = false }
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        composable(Screen.Simulation.route) {
            currentSport?.let { sport ->
                team1?.let { t1 ->
                    team2?.let { t2 ->
                        SimulationScreen(
                            sportType = sport,
                            team1 = t1,
                            team2 = t2,
                            team1Score = team1Score,
                            team2Score = team2Score,
                            currentPeriod = currentPeriod,
                            timeRemaining = timeRemaining,
                            showPeriodBreak = showPeriodBreak,
                            matchFinished = matchFinished,
                            periodScores = periodScores,
                            onBackToMenu = {
                                viewModel.resetGame()
                                navController.navigate(Screen.SportMenu.route) {
                                    popUpTo(Screen.SportMenu.route) { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
        
        composable(Screen.Statistics.route) {
            StatisticsScreen(
                matchHistory = matchHistory,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.HighScore.route) {
            val serverLink = preferencesManager.getServerLink() ?: ""
            HighScoreScreen(
                link = serverLink, 
                savedState = savedBrowserState,
                onSaveState = onSaveBrowserState,
                onBackPressed = { handler ->
                    onHighScoreBackPressed?.invoke(handler)
                }
            )
        }
    }
}

