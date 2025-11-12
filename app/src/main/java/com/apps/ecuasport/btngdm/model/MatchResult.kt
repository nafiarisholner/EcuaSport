package com.apps.ecuasport.btngdm.model

import java.util.Date

data class MatchResult(
    val id: String,
    val sportType: SportType,
    val leagueName: String,
    val team1: Team,
    val team2: Team,
    val team1Score: Int,
    val team2Score: Int,
    val date: Long = System.currentTimeMillis(),
    val periods: List<PeriodScore>
)

data class PeriodScore(
    val periodNumber: Int,
    val team1Score: Int,
    val team2Score: Int
)

