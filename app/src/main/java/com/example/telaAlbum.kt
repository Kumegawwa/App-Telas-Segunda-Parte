package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubScreenTopBar(navController: NavHostController, title: String? = null) {
    TopAppBar(
        title = {
            if (title != null) {
                Text(text = title, color = Color.White)
            }
        },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowLeft,
                    contentDescription = "Voltar",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.Transparent
        )
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SegundaTela(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = listOf(Color(0xFF1E003D), Color(0xFF131313))))
    ) {
        Scaffold(
            topBar = { SubScreenTopBar(navController = navController) },
            bottomBar = { AppBottomBar() },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CapasPlaylist()
                Spacer(modifier = Modifier.height(24.dp))
                BodyPlaylistContent()
                Spacer(modifier = Modifier.height(16.dp))

                MusicaItem("Good Morning", "Kanye West")
                MusicaItem("Champion", "Kanye West")
                MusicaItem("Stronger", "Kanye West")
                MusicaItem("I Wonder", "Kanye West")
                MusicaItem("Good Life", "Kanye West, T-Pain")
                MusicaItem(titulo = "Can't Tell Me Nothing", artista = "Kanye West")
                MusicaItem(titulo = "Barry Bonds", artista = "Kanye West, Lil Wayne")
                MusicaItem(titulo = "Drunk and Hot Girls", artista = "Kanye West, Mos Def")
                MusicaItem(titulo = "Flashing Lights", artista = "Kanye West, Dwele")
                MusicaItem(titulo = "Everything I Am", artista = "DJ Premiere")
                MusicaItem(titulo = "Glory", artista = "Kanye West")
                MusicaItem(titulo = "Homecoming", artista = "Kanye West")
                MusicaItem(titulo = "Big Brother", artista = "Kanye West")

                Spacer(modifier = Modifier.height(40.dp))
                DetalhesAlbum()
                Spacer(modifier = Modifier.height(40.dp))
                recomendados()
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun CapasPlaylist() {
    val roxo = Color(0xFF512F7B)
    val laranja = Color(0xFFD78C64)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(250.dp)
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(8.dp))
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(roxo, laranja),
                    )
                )
        )
        Text(
            text = "Graduation",
            color = Color.White,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(text = "Kanye West", color = Color.White, style = MaterialTheme.typography.bodyMedium)
        Text(text = "Álbum • 11 de set. de 2007", color = Color.LightGray, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun BodyPlaylistContent() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.AddCircle,
            contentDescription = "Adicionar",
            tint = Color.White,
            modifier = Modifier
                .size(40.dp)
                .clickable { /* ação futura */ }
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = "Download",
            tint = Color.White,
            modifier = Modifier
                .size(40.dp)
                .clickable { /* ação futura */ }
        )
        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = "Mais opções",
            tint = Color.White,
            modifier = Modifier
                .size(40.dp)
                .clickable { /* ação futura */ }
        )
        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "Atualizar",
            tint = Color.White,
            modifier = Modifier
                .size(40.dp)
                .clickable { /* ação futura */ }
        )
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Tocar",
            tint = Color(0xFF1DD760),
            modifier = Modifier
                .size(60.dp)
                .clickable { /* ação futura */ }
        )
    }
}

@Composable
fun MusicaItem(titulo: String, artista: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titulo, color = Color.White, fontSize = 16.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                Text(modifier = Modifier.padding(start = 5.dp), text = artista, color = Color.Gray, fontSize = 14.sp)
            }
        }
        Icon(Icons.Default.MoreVert, contentDescription = "Mais opções", tint = Color.White)
    }
}

@Composable
fun DetalhesAlbum() {
    val roxo = Color(0xFF512F7B)
    val laranja = Color(0xFFD78C64)
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(roxo, laranja),
                    )
                )
                .padding(16.dp)
        ) {
            Text(
                text = "Graduation é o terceiro álbum de estúdio do rapper estadunidense Kanye West. O seu lançamento ocorreu em 10 de setembro de 2007...",
                color = Color.White,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

data class AlbumRecomendado(
    val titulo: String,
    val artista: String,
    val corGradiente1: Color,
    val corGradiente2: Color
)

@Composable
fun recomendados() {
    val listaRecomendados = listOf(
        AlbumRecomendado("The Life Of Pablo", "Kanye West", Color(0xFFF98F34), Color(0xFFB1D4E0)),
        AlbumRecomendado("My Beautiful Da...", "Kanye West", Color(0xFFC00000), Color(0xFF000000)),
        AlbumRecomendado("808s & Heartbreak", "Kanye West", Color(0xFF8A8A8A), Color(0xFFE57777)),
        AlbumRecomendado("IGOR", "Tyler, The Creator", Color(0xFFF5A9B8), Color(0xFF965F6E)),
        AlbumRecomendado("Blonde", "Frank Ocean", Color(0xFFEAE7E2), Color(0xFF9C9A99))
    )
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = "Recomendado para você",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(items = listaRecomendados) { album ->
                AlbumCard(
                    titulo = album.titulo,
                    subTitulo = album.artista,
                    onClick = { /* Ação futura */ },
                    gradientStartColor = album.corGradiente1,
                    gradientEndColor = album.corGradiente2
                )
            }
        }
    }
}