// view/HomeScreen.kt
package com.example.projeto.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun HomeScreen(navController: NavController) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Imagem de fundo
        Image(
            painter = painterResource(id = R.drawable.fundo),
            contentDescription = "Fundo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Conteúdo principal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(100.dp))

            Text(
                text = "Bem-vindo ao HHFood!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(120.dp))

            // Botão Registar
            ImageButton(
                imageRes = R.drawable.botao_registo,
                contentDescription = "Registar",
                onClick = { navController.navigate("register") }
            )

            Spacer(modifier = Modifier.height(50.dp))

            // Botão Login
            ImageButton(
                imageRes = R.drawable.botao_login,
                contentDescription = "Login",
                onClick = { navController.navigate("login") }
            )
        }

        // Botão de limpeza (agora apenas decorativo ou com outra função)
        Image(
            painter = painterResource(id = R.drawable.caixa_texto),
            contentDescription = "Limpar registos",
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .size(60.dp)
                .clickable {
                    // Sem Room, este botão pode:
                    // - limpar SharedPreferences
                    // - limpar cache
                    // - ou simplesmente não fazer nada
                },
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
private fun ImageButton(
    imageRes: Int,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
        .height(85.dp)
        .width(300.dp)
) {
    Box(modifier = modifier) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Transparent
            ),
            contentPadding = PaddingValues(0.dp),
            elevation = null
        ) {}
    }
}