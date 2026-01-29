// view/RegisterScreen.kt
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.viewModel.ClienteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController, viewModel: ClienteViewModel) {

    var username by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var morada by remember { mutableStateOf("") }
    var rua by remember { mutableStateOf("") }
    var moradaExpanded by remember { mutableStateOf(false) }
    var ruaExpanded by remember { mutableStateOf(false) }

    val cidades = listOf("Beja", "Faro", "Évora", "Lisboa")
    val ruas = listOf("a1", "a2", "a3", "b1", "b2", "b3", "c1", "c2", "c3")

    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fundo),
            contentDescription = "Fundo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Título
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Registo",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 685.dp)
            )
        }

        // Formulário
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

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
                value = senha,
                onValueChange = { senha = it },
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

            Spacer(modifier = Modifier.height(16.dp))

            // Dropdown Cidade
            ExposedDropdownMenuBox(
                expanded = moradaExpanded,
                onExpandedChange = { moradaExpanded = it }
            ) {
                OutlinedTextField(
                    value = morada,
                    onValueChange = {},
                    label = { Text("Cidade") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    readOnly = true,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = moradaExpanded)
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
                ExposedDropdownMenu(
                    expanded = moradaExpanded,
                    onDismissRequest = { moradaExpanded = false }
                ) {
                    cidades.forEach { cidade ->
                        DropdownMenuItem(
                            text = { Text(cidade) },
                            onClick = {
                                morada = cidade
                                moradaExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Dropdown Rua
            ExposedDropdownMenuBox(
                expanded = ruaExpanded,
                onExpandedChange = { ruaExpanded = it }
            ) {
                OutlinedTextField(
                    value = rua,
                    onValueChange = {},
                    label = { Text("Rua") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    readOnly = true,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = ruaExpanded)
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
                ExposedDropdownMenu(
                    expanded = ruaExpanded,
                    onDismissRequest = { ruaExpanded = false }
                ) {
                    ruas.forEach { ruaOpcao ->
                        DropdownMenuItem(
                            text = { Text(ruaOpcao) },
                            onClick = {
                                rua = ruaOpcao
                                ruaExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Botão Registar
            Box(
                modifier = Modifier
                    .width(180.dp)
                    .height(60.dp)
            ) {

                Button(
                    onClick = {
                        if (username.isNotEmpty() && senha.isNotEmpty() && morada.isNotEmpty() && rua.isNotEmpty()) {

                            val enderecoCompleto = "$morada, $rua"
                            val codigo = (100000..999999).random().toString()

                            val novoCliente = com.example.projeto.model.Cliente(
                                id = 0,
                                username = username,
                                senha = senha,
                                endereco = enderecoCompleto,
                                codigo = codigo
                            )

                            viewModel.register(novoCliente) { sucesso ->
                                if (sucesso) {
                                    navController.navigate("code/$codigo")
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Erro ao registar",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    )
                ) {}

                Image(
                    painter = painterResource(id = R.drawable.botao_registar),
                    contentDescription = "Registar",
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