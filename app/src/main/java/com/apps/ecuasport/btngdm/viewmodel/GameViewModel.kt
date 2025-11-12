package com.apps.ecuasport.btngdm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apps.ecuasport.btngdm.data.PreferencesManager
import com.apps.ecuasport.btngdm.model.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel(private val preferencesManager: PreferencesManager) : ViewModel() {
    
    private val _currentSport = MutableStateFlow<SportType?>(null)
    val currentSport: StateFlow<SportType?> = _currentSport
    
    private val _selectedLeague = MutableStateFlow<League?>(null)
    val selectedLeague: StateFlow<League?> = _selectedLeague
    
    private val _team1 = MutableStateFlow<Team?>(null)
    val team1: StateFlow<Team?> = _team1
    
    private val _team2 = MutableStateFlow<Team?>(null)
    val team2: StateFlow<Team?> = _team2
    
    private val _team1Score = MutableStateFlow(0)
    val team1Score: StateFlow<Int> = _team1Score
    
    private val _team2Score = MutableStateFlow(0)
    val team2Score: StateFlow<Int> = _team2Score
    
    private val _currentPeriod = MutableStateFlow(1)
    val currentPeriod: StateFlow<Int> = _currentPeriod
    
    private val _timeRemaining = MutableStateFlow(0)
    val timeRemaining: StateFlow<Int> = _timeRemaining
    
    private val _isSimulating = MutableStateFlow(false)
    val isSimulating: StateFlow<Boolean> = _isSimulating
    
    private val _showPeriodBreak = MutableStateFlow(false)
    val showPeriodBreak: StateFlow<Boolean> = _showPeriodBreak
    
    private val _periodScores = MutableStateFlow<List<PeriodScore>>(emptyList())
    val periodScores: StateFlow<List<PeriodScore>> = _periodScores
    
    private val _matchFinished = MutableStateFlow(false)
    val matchFinished: StateFlow<Boolean> = _matchFinished
    
    val matchHistory: StateFlow<List<MatchResult>> = preferencesManager.matchHistory
    
    private var simulationJob: Job? = null
    
    fun selectSport(sportType: SportType) {
        _currentSport.value = sportType
        loadSavedLeague(sportType)
    }
    
    private fun loadSavedLeague(sportType: SportType) {
        val savedLeagueId = preferencesManager.getSelectedLeague(sportType)
        if (savedLeagueId != null) {
            val leagues = if (sportType == SportType.FOOTBALL) 
                Leagues.footballLeagues else Leagues.basketballLeagues
            _selectedLeague.value = leagues.find { it.id == savedLeagueId }
        }
    }
    
    fun selectLeague(league: League) {
        _selectedLeague.value = league
        _currentSport.value?.let {
            preferencesManager.saveSelectedLeague(it, league.id)
        }
    }
    
    fun selectTeam1(team: Team) {
        _team1.value = team
    }
    
    fun selectTeam2(team: Team) {
        _team2.value = team
    }
    
    fun startSimulation() {
        resetMatch()
        _isSimulating.value = true
        simulateMatch()
    }
    
    private fun resetMatch() {
        _team1Score.value = 0
        _team2Score.value = 0
        _currentPeriod.value = 1
        _periodScores.value = emptyList()
        _matchFinished.value = false
        _showPeriodBreak.value = false
    }
    
    private fun simulateMatch() {
        val sport = _currentSport.value ?: return
        
        val (periodDuration, totalPeriods) = when (sport) {
            SportType.FOOTBALL -> Pair(45 * 60, 2)
            SportType.BASKETBALL -> Pair(12 * 60, 4)
        }
        
        simulationJob = viewModelScope.launch {
            for (period in 1..totalPeriods) {
                _currentPeriod.value = period
                _timeRemaining.value = periodDuration
                
                val team1PeriodStart = _team1Score.value
                val team2PeriodStart = _team2Score.value
                
                val delayTime = when (sport) {
                    SportType.FOOTBALL -> 4L
                    SportType.BASKETBALL -> 20L
                }
                
                while (_timeRemaining.value > 0) {
                    delay(delayTime)
                    _timeRemaining.value -= 1
                    
                    if (sport == SportType.FOOTBALL) {
                        if (Random.nextInt(900) < 1) {
                            if (Random.nextBoolean()) {
                                _team1Score.value += 1
                            } else {
                                _team2Score.value += 1
                            }
                        }
                    } else {
                        if (Random.nextInt(30) < 1) {
                            val points = if (Random.nextInt(10) < 3) 3 else 2
                            if (Random.nextBoolean()) {
                                _team1Score.value += points
                            } else {
                                _team2Score.value += points
                            }
                        }
                    }
                }
                
                val periodScore = PeriodScore(
                    period,
                    _team1Score.value - team1PeriodStart,
                    _team2Score.value - team2PeriodStart
                )
                _periodScores.value = _periodScores.value + periodScore
                
                if (period < totalPeriods) {
                    _showPeriodBreak.value = true
                    delay(3000)
                    _showPeriodBreak.value = false
                }
            }
            
            _isSimulating.value = false
            _matchFinished.value = true
            saveMatchResult()
        }
    }
    
    private fun saveMatchResult() {
        val sport = _currentSport.value ?: return
        val league = _selectedLeague.value ?: return
        val t1 = _team1.value ?: return
        val t2 = _team2.value ?: return
        
        val result = MatchResult(
            id = System.currentTimeMillis().toString(),
            sportType = sport,
            leagueName = league.name,
            team1 = t1,
            team2 = t2,
            team1Score = _team1Score.value,
            team2Score = _team2Score.value,
            date = System.currentTimeMillis(),
            periods = _periodScores.value
        )
        
        preferencesManager.saveMatchResult(result)
    }
    
    fun resetGame() {
        _team1.value = null
        _team2.value = null
        _team1Score.value = 0
        _team2Score.value = 0
        _currentPeriod.value = 1
        _timeRemaining.value = 0
        _isSimulating.value = false
        _showPeriodBreak.value = false
        _periodScores.value = emptyList()
        _matchFinished.value = false
    }
    
    fun backToMainMenu() {
        resetGame()
        _selectedLeague.value = null
        _currentSport.value = null
    }
    
    override fun onCleared() {
        super.onCleared()
        simulationJob?.cancel()
    }
}

