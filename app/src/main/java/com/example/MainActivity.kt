package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                AppNavigationGraph()
            }
        }
    }
}

object AppRoutes {
    const val TELA_PRINCIPAL = "primeira_tela"
    const val TELA_GRADUATION = "segunda_tela"
    const val TELA_PERFIL_USUARIO = "perfil_usuario"
    const val TELA_PERFIL_ARTISTA = "perfil_artista/{artistName}"

    fun createArtistProfileRoute(artistName: String) = "perfil_artista/$artistName"
}

@Composable
fun AppNavigationGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AppRoutes.TELA_PRINCIPAL) {

        composable(AppRoutes.TELA_PRINCIPAL) {
            primeiraTela(navController = navController)
        }

        composable(AppRoutes.TELA_GRADUATION) {
            SegundaTela(navController = navController)
        }

        composable(AppRoutes.TELA_PERFIL_USUARIO) {
            PerfilUsuarioTela(navController = navController)
        }

        composable(AppRoutes.TELA_PERFIL_ARTISTA) { backStackEntry ->
            val artistName = backStackEntry.arguments?.getString("artistName") ?: "Artista Desconhecido"
            PerfilArtistaTela(navController = navController, artistName = artistName)
        }
    }
}