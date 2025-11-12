package com.apps.ecuasport.btngdm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apps.ecuasport.btngdm.model.PeriodScore
import com.apps.ecuasport.btngdm.model.SportType
import com.apps.ecuasport.btngdm.model.Team

@Composable
fun SimulationScreen(
    sportType: SportType,
    team1: Team,
    team2: Team,
    team1Score: Int,
    team2Score: Int,
    currentPeriod: Int,
    timeRemaining: Int,
    showPeriodBreak: Boolean,
    matchFinished: Boolean,
    periodScores: List<PeriodScore>,
    onBackToMenu: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (matchFinished) {
            MatchFinishedScreen(
                sportType = sportType,
                team1 = team1,
                team2 = team2,
                team1Score = team1Score,
                team2Score = team2Score,
                periodScores = periodScores,
                onBackToMenu = onBackToMenu
            )
        } else if (showPeriodBreak) {
            PeriodBreakScreen(
                sportType = sportType,
                currentPeriod = currentPeriod,
                team1Score = team1Score,
                team2Score = team2Score
            )
        } else {
            MatchSimulationScreen(
                sportType = sportType,
                team1 = team1,
                team2 = team2,
                team1Score = team1Score,
                team2Score = team2Score,
                currentPeriod = currentPeriod,
                timeRemaining = timeRemaining
            )
        }
    }
}

@Composable
fun MatchSimulationScreen(
    sportType: SportType,
    team1: Team,
    team2: Team,
    team1Score: Int,
    team2Score: Int,
    currentPeriod: Int,
    timeRemaining: Int
) {
    val periodName = when (sportType) {
        SportType.FOOTBALL -> if (currentPeriod == 1) "1ST HALF" else "2ND HALF"
        SportType.BASKETBALL -> "${currentPeriod}${when(currentPeriod) { 1 -> "ST"; 2 -> "ND"; 3 -> "RD"; else -> "TH" }} QUARTER"
    }
    
    val minutes = timeRemaining / 60
    val seconds = timeRemaining % 60
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = periodName,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 48.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = team1.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp
                )
                Text(
                    text = team1Score.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 72.sp
                )
            }
            
            Text(
                text = ":",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 72.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = team2.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp
                )
                Text(
                    text = team2Score.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 72.sp
                )
            }
        }
        
        Text(
            text = "TIME",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = String.format("%02d:%02d", minutes, seconds),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontSize = 56.sp
        )
    }
}

@Composable
fun PeriodBreakScreen(
    sportType: SportType,
    currentPeriod: Int,
    team1Score: Int,
    team2Score: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "BREAK",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontSize = 48.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Text(
            text = "Intermediate Score",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "$team1Score : $team2Score",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            fontSize = 64.sp
        )
    }
}

@Composable
fun MatchFinishedScreen(
    sportType: SportType,
    team1: Team,
    team2: Team,
    team1Score: Int,
    team2Score: Int,
    periodScores: List<PeriodScore>,
    onBackToMenu: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "MATCH FINISHED",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = team1.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp
                )
                Text(
                    text = team1Score.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = if (team1Score > team2Score) 
                        MaterialTheme.colorScheme.tertiary 
                    else 
                        MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 64.sp
                )
            }
            
            Text(
                text = ":",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 64.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = team2.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp
                )
                Text(
                    text = team2Score.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = if (team2Score > team1Score) 
                        MaterialTheme.colorScheme.tertiary 
                    else 
                        MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 64.sp
                )
            }
        }
        
        Text(
            text = if (sportType == SportType.FOOTBALL) "By Halves:" else "By Quarters:",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        periodScores.forEach { periodScore ->
            Text(
                text = "${periodScore.periodNumber}. ${periodScore.team1Score} : ${periodScore.team2Score}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = onBackToMenu,
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = "BACK TO MENU",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

