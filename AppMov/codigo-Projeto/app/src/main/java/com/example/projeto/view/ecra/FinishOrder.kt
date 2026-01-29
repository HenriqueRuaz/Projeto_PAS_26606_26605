package com.example.projeto.view.ecra

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.viewModel.ClienteViewModel
import com.example.projeto.viewModel.EncomendaViewModel

@Composable
fun FinishOrder(navController: NavController, idCliente: Int) {

    println("ID RECEBIDO NO FINISHORDER = $idCliente")


    val clienteViewModel: ClienteViewModel = viewModel()
    val encomendaViewModel: EncomendaViewModel = viewModel()

    val cliente by clienteViewModel.cliente.collectAsState()
    val encomendas by encomendaViewModel.encomendas.collectAsState()

    // Rua só é calculada quando o cliente já existe
    val rua = cliente?.endereco?.let { extrairRua(it) } ?: ""

    LaunchedEffect(idCliente) {
        clienteViewModel.carregarCliente(idCliente)
        encomendaViewModel.carregarEncomendasDoCliente(idCliente)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fundo),
            contentDescription = "Fundo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = "Finalizar Encomenda",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 90.dp, bottom = 40.dp)
            )

            LazyColumn(modifier = Modifier.weight(1f)) {

                items(encomendas.filter { it.tempo_estimado.equals("pendente", ignoreCase = true) }) { encomenda ->

                    // Cálculo do tempo estimado
                    val tempoRua = calcularTempoRua(rua)
                    val tempoFinal = 3 + tempoRua
                    val tempoTexto = "$tempoFinal minutos"

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {

                                encomendaViewModel.definirTempo(
                                    encomenda.id,
                                    tempoTexto
                                ) { sucesso ->
                                    if (sucesso) {
                                        encomendaViewModel.carregarEncomendasDoCliente(idCliente)
                                        navController.popBackStack()
                                    }
                                }
                            },
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text("Encomenda #${encomenda.id}", fontWeight = FontWeight.Bold)
                            Text("Total: ${"%.2f".format(encomenda.total)}€")

                            Text("Endereço: ${cliente?.endereco ?: ""}")

                            Text(
                                "Tempo estimado: $tempoTexto",
                                color = Color.Black,
                                fontWeight = FontWeight.SemiBold
                            )

                            Text("Clique para finalizar", color = Color.Gray)
                        }
                    }
                }
            }

            Image(
                painter = painterResource(id = R.drawable.botao_voltar),
                contentDescription = "Voltar",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(150.dp)
                    .height(40.dp)
                    .clickable { navController.popBackStack() },
                contentScale = ContentScale.FillBounds
            )
        }
    }
}

// ---------------------- FUNÇÕES AUXILIARES ----------------------

fun extrairRua(endereco: String): String {
    return endereco.substringAfter(",").trim().lowercase()
}

fun calcularTempoRua(rua: String): Int {
    val r = rua.lowercase()

    return when {
        "a1" in r -> 1
        "a2" in r -> 2
        "a3" in r -> 3
        "b1" in r -> 4
        "b2" in r -> 5
        "b3" in r -> 6
        "c1" in r -> 7
        "c2" in r -> 8
        "c3" in r -> 9
        else -> 3
    }
}