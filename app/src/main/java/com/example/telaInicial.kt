package com.example.myapplication

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun primeiraTela(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = listOf(Color(0xFF1E003D), Color(0xFF131313))))
    ) {
        Scaffold(
            topBar = { MainTopBar(navController = navController) },
            bottomBar = { AppBottomBar() },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Playlists",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(10.dp))
                playlistsComIcones()
                Spacer(Modifier.height(10.dp))
                playlistsComIcones()
                Spacer(Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recentes",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Mostrar tudo",
                        color = Color.LightGray,
                        fontSize = 14.sp
                    )
                }

                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(modifier = Modifier.clickable {
                        navController.navigate(AppRoutes.createArtistProfileRoute("Matue"))
                    }) {
                        ArtistasRecentes("Matue", "Artista")
                    }
                    Column (modifier = Modifier.clickable {}){
                        ArtistasRecentes("Alee", "Artista")
                    }
                    PlaylistRecente("So As Braba", "Playlist - vihhz")
                }

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Álbuns de artistas que você segue",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AlbumCard("333", "Matue", onClick = {
                    })
                    AlbumCard("Meu Amigo Diario...", "Yunk Vinno", onClick = {})
                    val roxo = Color(0xFF1E003D).copy(alpha = 0.65f)
                    val laranja = Color(0xFFD78C64)
                    AlbumCard(
                        titulo = "Graduation",
                        subTitulo = "Kanye West",
                        onClick = { navController.navigate(AppRoutes.TELA_GRADUATION) },
                        gradientStartColor = roxo,
                        gradientEndColor = laranja
                    )
                }

                Spacer(Modifier.height(10.dp))
                escolhido()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(navController: NavHostController) {
    val context = LocalContext.current
    TopAppBar(
        title = { Text("My Music", color = Color.White) },
        navigationIcon = {
            IconButton(onClick = {
                Toast.makeText(context, "Função ainda não desenvolvida.", Toast.LENGTH_SHORT).show()
            }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "header-menu",
                    tint = Color.White
                )
            }
        },
        actions = {
            IconButton(onClick = { navController.navigate(AppRoutes.TELA_PERFIL_USUARIO) }) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "header-perfil",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.Transparent
        )
    )
}

@Composable
fun AppBottomBar() {
    BottomAppBar(
        containerColor = Color(0xFF111111)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Home, contentDescription = "Home", tint = Color.White, modifier = Modifier.size(32.dp))
            Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = Color.White, modifier = Modifier.size(32.dp))
            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu", tint = Color.White, modifier = Modifier.size(32.dp))
            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Color.White, modifier = Modifier.size(32.dp))
            Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(32.dp))
        }
    }
}

// ========================================================================
// COMPONENTES DA TELA INICIAL E COMPONENTES COMPARTILHADOS
// ========================================================================

@Composable
fun AlbumCard(
    titulo: String,
    subTitulo: String,
    onClick: () -> Unit,
    gradientStartColor: Color? = null,
    gradientEndColor: Color? = null
) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .width(120.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    brush = if (gradientStartColor != null && gradientEndColor != null) {
                        Brush.linearGradient(
                            colors = listOf(gradientStartColor, gradientEndColor),
                            start = Offset(0f, 0f),
                            end = Offset(1000f, 1000f)
                        )
                    } else {
                        SolidColor(Color.Black)
                    },
                    shape = RoundedCornerShape(8.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (gradientStartColor == null && gradientEndColor == null) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.Magenta,
                    modifier = Modifier.size(40.dp)
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            titulo,
            color = Color.White,
            fontSize = 14.sp, maxLines = 1
        )
        Text(
            subTitulo,
            color = Color.Gray,
            fontSize = 12.sp, maxLines = 1
        )
    }
}

@Composable
fun playlistsComIcones() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconCard("sunshine", Icons.Default.Favorite)
            IconCard("flawless ️", Icons.Default.Star)
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconCard("Alee", Icons.Default.Favorite)
            IconCard("CAOS DLX", Icons.Default.Favorite)
        }
    }
}

@Composable
fun IconCard(title: String, icon: ImageVector) {
    Card(
        modifier = Modifier
            .width(170.dp)
            .height(100.dp)
            .clickable { /* ação da playlist */ },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF6C1A9E)),
        border = BorderStroke(2.dp, Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Black, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.Magenta,
                    modifier = Modifier.size(30.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = title,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ArtistasRecentes(titulo: String, subTitulo: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(100.dp)) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .border(2.dp, Color.Transparent, shape = RoundedCornerShape(12.dp))
                .background(Color(0xFF6C1A9E), shape = RoundedCornerShape(12.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center,

            ) {
            Icon(
                imageVector = Icons.Default.Face,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(50.dp)
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(titulo, color = Color.White, fontSize = 14.sp, maxLines = 1)
        Text(subTitulo, color = Color.Gray, fontSize = 12.sp, maxLines = 1)
    }
}

@Composable
fun PlaylistRecente(titulo: String, subTitulo: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(100.dp)) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .border(2.dp, Color.Transparent, shape = RoundedCornerShape(12.dp))
                .background(Color(0xFF6C1A9E), shape = RoundedCornerShape(12.dp))
                .clickable { /* ação da playlist */ }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = Color.Magenta,
                modifier = Modifier.size(40.dp)
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(titulo, color = Color.White, fontSize = 14.sp, maxLines = 1)
        Text(subTitulo, color = Color.Gray, fontSize = 12.sp, maxLines = 1)
    }
}

@Composable
fun escolhido(){
    Text(
        text = "Escolhido para você",
        color = Color.White,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(10.dp))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        colors = CardDefaults.cardColors(Color.DarkGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.Black, shape = RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.Magenta,
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(Modifier.width(10.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Álbum",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
                Text(
                    "Dias Antes Do Caos",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Alee",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
    Spacer(Modifier.height(10.dp))
}