package com.example.apppersonagens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apppersonagens.ui.theme.AppPersonagensTheme

data class Personagem(
    val nome: String,
    val especie: String,
    val classe: String,
    val level: Int
)

val listaPersonagens = listOf(
    Personagem("Legolas", "Elfo", "Ranger", 12),
    Personagem("Gandalf", "Humano (Maiar)", "Mago", 20),
    Personagem("Aragorn", "Humano", "Guerreiro", 15),
    Personagem("Frodo", "Hobbit", "Ladino", 4),
    Personagem("Gimli", "Anão", "Guerreiro", 11)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppPersonagensTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "listaPersonagens") {
        composable(route = "listaPersonagens") {
            ListaPersonagensScreen(navController = navController)
        }

        composable(route = "detalhesPersonagem/{nomePersonagem}") { backStackEntry ->
            val nomePersonagem = backStackEntry.arguments?.getString("nomePersonagem")
            DetalhesPersonagemScreen(navController = navController, nomePersonagem = nomePersonagem)
        }
    }
}

@Composable
fun ListaPersonagensScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Personagens",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(listaPersonagens) { personagem ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            navController.navigate("detalhesPersonagem/${personagem.nome}")
                        },
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "${personagem.nome} (${personagem.especie})",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DetalhesPersonagemScreen(navController: NavController, nomePersonagem: String?) {
    val personagem = listaPersonagens.find { it.nome == nomePersonagem }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (personagem != null) {
            Text("Nome: ${personagem.nome}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Espécie: ${personagem.especie}", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Classe: ${personagem.classe}", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Level: ${personagem.level}", fontSize = 20.sp)
        } else {
            Text("Personagem não encontrado.", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Voltar")
        }
    }
}