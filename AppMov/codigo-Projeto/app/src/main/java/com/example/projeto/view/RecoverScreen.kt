// view/RecoverScreen.kt
package com.example.projeto.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.viewModel.ClienteViewModel

@Composable
fun RecoverScreen(navController: NavController, viewModel: ClienteViewModel) {

    var codigo by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var novaSenha by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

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
                .padding(32.dp)
        ) {

            Text(
                text = "Recuperação de Senha",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(top = 68.dp, bottom = 16.dp)
                    .align(Alignment.Start)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(bottom = 240.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                OutlinedTextField(
                    value = codigo,
                    onValueChange = { codigo = it },
                    label = { Text("Código de Recuperação") },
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
                    value = username,
                    onValueChange = { username = it },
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
                    value = novaSenha,
                    onValueChange = { novaSenha = it },
                    label = { Text("Nova Senha") },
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

                if (mensagem.isNotEmpty()) {
                    Text(
                        text = mensagem,
                        color = if (isError) Color.Red else Color.Green,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Botão Confirmar
                Box(
                    modifier = Modifier
                        .width(240.dp)
                        .height(60.dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.botao_confirmar),
                        contentDescription = "Confirmar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.FillBounds
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable {
                                if (codigo.isEmpty() || username.isEmpty() || novaSenha.isEmpty()) {
                                    mensagem = "Preencha todos os campos"
                                    isError = true
                                    return@clickable
                                }

                                isLoading = true

                                viewModel.recover(username, codigo, novaSenha) { sucesso ->
                                    isLoading = false

                                    if (sucesso) {
                                        mensagem = "Senha alterada com sucesso!"
                                        isError = false
                                    } else {
                                        mensagem = "Código ou username inválidos"
                                        isError = true
                                    }
                                }
                            }
                    )
                }

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(top = 16.dp),
                        color = Color.White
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


