// view/LoginScreen.kt
package com.example.projeto.view

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.viewModel.ClienteViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: ClienteViewModel) {
    var username by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {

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

            Text(
                text = "Login",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .padding(top = 65.dp)
            )

            Spacer(modifier = Modifier.height(75.dp))

            OutlinedTextField(
                value = username,
                onValueChange = {
                    username = it
                    loginError = false
                },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = senha,
                onValueChange = {
                    senha = it
                    loginError = false
                },
                label = { Text("Senha") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            if (loginError) {
                Text(
                    text = "Credenciais inválidas",
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .width(240.dp)
                        .height(60.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.botao_avancar),
                        contentDescription = "Botão Entrar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.FillBounds
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable {
                                if (username.isBlank() || senha.isBlank()) {
                                    loginError = true
                                    return@clickable
                                }

                                viewModel.login(username, senha) { sucesso ->
                                    if (sucesso) {
                                        val cliente = viewModel.cliente.value
                                        if (cliente != null) {
                                            navController.navigate("main/${cliente.id}") {
                                                popUpTo("login") { inclusive = true }
                                            }
                                        }
                                    } else {
                                        loginError = true
                                        Toast.makeText(
                                            context,
                                            "Credenciais inválidas",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                TextButton(
                    onClick = { navController.navigate("register") },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(
                        "Criar conta",
                        color = Color.White,
                        style = TextStyle(textDecoration = TextDecoration.Underline)
                    )
                }

                TextButton(
                    onClick = { navController.navigate("recover") },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(
                        "Esqueci a minha senha!",
                        color = Color.White,
                        style = TextStyle(textDecoration = TextDecoration.Underline)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start
        ) {
            Image(
                painter = painterResource(id = R.drawable.botao_voltar),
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