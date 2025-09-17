package com.example.myapplication
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilArtistaTela(navController: NavHostController, artistName: String) {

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
                    .verticalScroll(rememberScrollState())
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(artistName, color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                    Text("15.3M ouvintes mensais", color = Color.LightGray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = { /* Ação de seguir */ },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Text("Seguir", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Icon(Icons.Default.MoreVert, "Opções", tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text("Popular", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    MusicaPopularItem("1", "Máquina do Tempo", "345.123.456")
                    MusicaPopularItem("2", "Kenny G", "289.789.123")
                    MusicaPopularItem("3", "777-666", "250.456.789")
                }

                Spacer(modifier = Modifier.height(32.dp))

                val albunsMatue = listOf(
                    AlbumRecomendado("Máquina do Tempo", "Matuê", Color(0xFF6A1B9A), Color(0xFFC2185B)),
                    AlbumRecomendado("333", "Matuê", Color(0xFF00695C), Color(0xFF00C853)),
                )
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "Discografia",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        items(items = albunsMatue) { album ->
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
        }
    }
}

@Composable
fun MusicaPopularItem(index: String, titulo: String, reproducoes: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = index, color = Color.White, fontSize = 16.sp, modifier = Modifier.width(24.dp))
        Box(modifier = Modifier
            .size(48.dp)
            .background(Color.Black, shape = RoundedCornerShape(4.dp)))
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titulo, color = Color.White, fontSize = 16.sp, maxLines = 1)
            Text(text = reproducoes, color = Color.Gray, fontSize = 12.sp)
        }
        Icon(Icons.Default.MoreVert, "Opções", tint = Color.White)
    }
}