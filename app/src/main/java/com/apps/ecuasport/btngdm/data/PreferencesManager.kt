package com.apps.ecuasport.btngdm.data

import android.content.Context
import android.content.SharedPreferences
import com.apps.ecuasport.btngdm.model.MatchResult
import com.apps.ecuasport.btngdm.model.PeriodScore
import com.apps.ecuasport.btngdm.model.SportType
import com.apps.ecuasport.btngdm.model.Team
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ecuasport_prefs", Context.MODE_PRIVATE)
    
    private val _matchHistory = MutableStateFlow<List<MatchResult>>(emptyList())
    val matchHistory: StateFlow<List<MatchResult>> = _matchHistory
    
    init {
        _matchHistory.value = loadMatchHistory()
    }
    
    fun saveSelectedLeague(sportType: SportType, leagueId: String) {
        prefs.edit().putString("league_${sportType.name}", leagueId).apply()
    }
    
    fun getSelectedLeague(sportType: SportType): String? {
        return prefs.getString("league_${sportType.name}", null)
    }
    
    fun saveMatchResult(matchResult: MatchResult) {
        val history = _matchHistory.value.toMutableList()
        history.add(0, matchResult)
        _matchHistory.value = history
        saveMatchHistory(history)
    }
    
    fun clearHistory() {
        _matchHistory.value = emptyList()
        prefs.edit().remove("match_history").apply()
    }
    
    fun saveToken(token: String) {
        prefs.edit().putString("server_token", token).apply()
    }
    
    fun getToken(): String? {
        return prefs.getString("server_token", null)
    }
    
    fun saveServerLink(link: String) {
        prefs.edit().putString("server_link", link).apply()
    }
    
    fun getServerLink(): String? {
        return prefs.getString("server_link", null)
    }
    
    fun clearServerData() {
        prefs.edit().remove("server_token").remove("server_link").apply()
    }
    
    private fun saveMatchHistory(history: List<MatchResult>) {
        val serialized = history.joinToString("|||") { match ->
            val periods = match.periods.joinToString(";") { period ->
                "${period.periodNumber},${period.team1Score},${period.team2Score}"
            }
            "${match.id}|${match.sportType.name}|${match.leagueName}|${match.team1.id}|${match.team1.name}|${match.team2.id}|${match.team2.name}|${match.team1Score}|${match.team2Score}|${match.date}|$periods"
        }
        prefs.edit().putString("match_history", serialized).apply()
    }
    
    private fun loadMatchHistory(): List<MatchResult> {
        val serialized = prefs.getString("match_history", null) ?: return emptyList()
        if (serialized.isEmpty()) return emptyList()
        
        return try {
            serialized.split("|||").mapNotNull { matchStr ->
                val parts = matchStr.split("|")
                if (parts.size < 11) return@mapNotNull null
                
                val id = parts[0]
                val sportType = SportType.valueOf(parts[1])
                val leagueName = parts[2]
                val team1 = Team(parts[3], parts[4])
                val team2 = Team(parts[5], parts[6])
                val team1Score = parts[7].toIntOrNull() ?: return@mapNotNull null
                val team2Score = parts[8].toIntOrNull() ?: return@mapNotNull null
                val date = parts[9].toLongOrNull() ?: return@mapNotNull null
                
                val periodsStr = parts.getOrNull(10) ?: ""
                val periods = if (periodsStr.isNotEmpty()) {
                    periodsStr.split(";").mapNotNull { periodStr ->
                        val periodParts = periodStr.split(",")
                        if (periodParts.size == 3) {
                            val periodNum = periodParts[0].toIntOrNull() ?: return@mapNotNull null
                            val p1Score = periodParts[1].toIntOrNull() ?: return@mapNotNull null
                            val p2Score = periodParts[2].toIntOrNull() ?: return@mapNotNull null
                            PeriodScore(periodNum, p1Score, p2Score)
                        } else null
                    }
                } else emptyList()
                
                MatchResult(id, sportType, leagueName, team1, team2, team1Score, team2Score, date, periods)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}

