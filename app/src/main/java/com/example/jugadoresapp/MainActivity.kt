package com.example.jugadoresapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jugadoresapp.ui.theme.JugadoresAppTheme
import kotlinx.serialization.json.Json

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JugadoresAppTheme {
                var showPlayers by remember { mutableStateOf(true) }
                val players = remember { loadPlayersFromAssets(this) }
                val teams = remember { loadTeamsFromAssets(this) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text(if (showPlayers) "Jugadores" else "Equipos") }
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = showPlayers,
                                onClick = { showPlayers = true },
                                icon = { Text("🏃") },
                                label = { Text("Jugadores") }
                            )
                            NavigationBarItem(
                                selected = !showPlayers,
                                onClick = { showPlayers = false },
                                icon = { Text("🛡️") },
                                label = { Text("Equipos") }
                            )
                        }
                    }
                ) { innerPadding ->
                    if (showPlayers) {
                        PlayerList(players = players, modifier = Modifier.padding(innerPadding))
                    } else {
                        TeamList(teams = teams, modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }

    private fun loadPlayersFromAssets(context: Context): List<Player> {
        return try {
            val jsonString = context.assets.open("players.json").bufferedReader().use { it.readText() }
            Json.decodeFromString<List<Player>>(jsonString)
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun loadTeamsFromAssets(context: Context): List<Team> {
        return try {
            val jsonString = context.assets.open("teams.json").bufferedReader().use { it.readText() }
            Json.decodeFromString<List<Team>>(jsonString)
        } catch (e: Exception) {
            emptyList()
        }
    }
}

@Composable
fun PlayerList(players: List<Player>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(players) { player ->
            PlayerCard(player)
        }
    }
}

@Composable
fun PlayerCard(player: Player) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = player.nombre, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(text = "${player.equipo} | ${player.posicion}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Goles: ${player.goles} | Asist: ${player.asistencias}", style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun TeamList(teams: List<Team>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(teams) { team ->
            TeamCard(team)
        }
    }
}

@Composable
fun TeamCard(team: Team) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = team.nombre, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(text = "${team.ciudad}, ${team.pais}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Estadio: ${team.estadio}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Entrenador: ${team.entrenador}", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = team.descripcion, style = MaterialTheme.typography.labelSmall, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
        }
    }
}
