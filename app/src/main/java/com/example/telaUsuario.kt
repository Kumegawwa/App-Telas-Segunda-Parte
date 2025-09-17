package com.example.myapplication

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

data class Song(val title: String, val artist: String)
data class UserPlaylist(val title: String, val songCount: String, val icon: ImageVector)

val allSongs = listOf(
    Song("Good Morning", "Kanye West"),
    Song("Champion", "Kanye West"),
    Song("Stronger", "Kanye West"),
    Song("I Wonder", "Kanye West"),
    Song("Máquina do Tempo", "Matuê"),
    Song("Kenny G", "Matuê"),
    Song("777-666", "Matuê"),
    Song("Blonde", "Frank Ocean"),
    Song("IGOR'S THEME", "Tyler, The Creator"),
    Song("EARFQUAKE", "Tyler, The Creator"),
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilUsuarioTela(navController: NavHostController) {
    val userPlaylists = remember {
        mutableStateListOf(
            UserPlaylist("As melhores do Trap BR", "52 músicas", Icons.Default.Favorite),
            UserPlaylist("Indie para relaxar", "34 músicas", Icons.Default.Star)
        )
    }
    var showCreatePlaylistDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = listOf(Color(0xFF1E003D), Color(0xFF131313))))
    ) {
        Scaffold(
            topBar = { SubScreenTopBar(navController = navController, "Meu Perfil") },
            bottomBar = { AppBottomBar() },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .background(Color(0xFF131313).copy(alpha = 0.25f), shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.AccountCircle, "Avatar", tint = Color.LightGray, modifier = Modifier.size(100.dp))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Lucas K", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("@kumegawa_lucas", color = Color.LightGray, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    EstatisticaItem("12", "Playlists")
                    EstatisticaItem("142", "Seguidores")
                    EstatisticaItem("89", "Seguindo")
                }
                Spacer(modifier = Modifier.height(32.dp))
                Text("Playlists Públicas", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                CreatePlaylistItem {
                    showCreatePlaylistDialog = true
                }

                userPlaylists.forEach { playlist ->
                    PlaylistItemUsuario(titulo = playlist.title, musicas = playlist.songCount, icon = playlist.icon)
                }
            }
        }
    }

    if (showCreatePlaylistDialog) {
        CreatePlaylistDialog(
            onDismiss = { showCreatePlaylistDialog = false },
            onCreate = { newPlaylist ->
                userPlaylists.add(newPlaylist)
                showCreatePlaylistDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePlaylistDialog(onDismiss: () -> Unit, onCreate: (UserPlaylist) -> Unit) {
    var playlistName by remember { mutableStateOf("") }
    val selectedSongs = remember { mutableStateListOf<Song>() }
    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Criar Nova Playlist", color = Color.White) },
        text = {
            Column(modifier = Modifier.fillMaxHeight(0.7f)) {
                OutlinedTextField(
                    value = playlistName,
                    onValueChange = { playlistName = it },
                    label = { Text("Nome da Playlist") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = Color.White,
                        cursorColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.Gray,
                        placeholderColor = Color.LightGray
                    )
                )


                Spacer(modifier = Modifier.height(16.dp))
                Text("Selecione as músicas:", color = Color.LightGray)
                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(allSongs) { song ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (selectedSongs.contains(song)) {
                                        selectedSongs.remove(song)
                                    } else {
                                        selectedSongs.add(song)
                                    }
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Checkbox(
                                checked = selectedSongs.contains(song),
                                onCheckedChange = {
                                    if (selectedSongs.contains(song)) {
                                        selectedSongs.remove(song)
                                    } else {
                                        selectedSongs.add(song)
                                    }
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(song.title, color = Color.White)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (playlistName.isNotBlank()) {
                        val newPlaylist = UserPlaylist(
                            title = playlistName,
                            songCount = "${selectedSongs.size} músicas",
                            icon = Icons.Default.ShoppingCart
                        )
                        onCreate(newPlaylist)
                    } else {
                        Toast.makeText(context, "O nome da playlist não pode estar vazio.", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("Criar")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
        containerColor = Color(0xFF222222)
    )
}


@Composable
fun EstatisticaItem(numero: String, rotulo: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(numero, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(rotulo, color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable
fun CreatePlaylistItem(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .border(2.dp, Color.Transparent, shape = RoundedCornerShape(12.dp))
                .background(Color.DarkGray, shape = RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = "Criar Playlist", tint = Color.White, modifier = Modifier.size(30.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "Criar playlist", color = Color.White, fontSize = 16.sp)
        }
    }
}


@Composable
fun PlaylistItemUsuario(titulo: String, musicas: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .border(2.dp, Color.Transparent, shape = RoundedCornerShape(12.dp))
                .background(Color(0xFF6C1A9E), shape = RoundedCornerShape(12.dp))
                .clickable { /* ação da playlist */ }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = Color.Magenta, modifier = Modifier.size(30.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titulo, color = Color.White, fontSize = 16.sp)
            Text(text = musicas, color = Color.Gray, fontSize = 12.sp)
        }
        Icon(Icons.Default.MoreVert, "Opções", tint = Color.White)
    }
}