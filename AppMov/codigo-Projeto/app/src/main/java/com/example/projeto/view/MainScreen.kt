// view/MainScreen.kt
package com.example.projeto.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projeto.R

@Composable
fun MainScreen(navController: NavController, idCliente: Int) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Imagem de fundo (mantida igual)
        Image(
            painter = painterResource(id = R.drawable.fundo),
            contentDescription = "Fundo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            // Título (mantido igual)
            Text(
                text = "Menu Principal",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .padding(top = 65.dp)
            )

            Spacer(modifier = Modifier.height(75.dp))

            // Botão 1 - Fazer Encomenda (imagem)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp) // Ajuste conforme sua imagem
                    .clickable { navController.navigate("placeOrder/$idCliente") }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_fazer_encomenda),
                    contentDescription = "Fazer Encomenda",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(45.dp))

            // Botão 2 - Remover Encomenda (imagem)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp)
                    .clickable { navController.navigate("removeOrder/$idCliente") }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_remover_encomenda),
                    contentDescription = "Remover Encomenda",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(45.dp))

            // Botão 3 - Visualizar Encomenda (imagem)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp)
                    .clickable { navController.navigate("viewOrder/$idCliente") }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_visualizar_encomenda),
                    contentDescription = "Visualizar Encomenda",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(45.dp))

            // Botão 4 - Finalizar Encomenda (imagem)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp)
                    .clickable { navController.navigate("finishOrder/$idCliente") }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_finalizar_encomenda),
                    contentDescription = "Finalizar Encomenda",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }
        }

        // Botão Voltar
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start
        ) {
            // Botão Voltar como imagem
            Image(
                painter = painterResource(id = R.drawable.botao_log_off),
                contentDescription = "Voltar",
                modifier = Modifier
                    .size(180.dp)
                    .padding(top = 85.dp)
                    .clickable { navController.popBackStack() },
                contentScale = ContentScale.Fit
            )
        }
    }
}