package com.example.projeto.view.ecra

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projeto.R
import com.example.projeto.model.Encomenda
import com.example.projeto.viewModel.EncomendaViewModel
import com.example.projeto.viewModel.MenuViewModel
import com.example.projeto.viewModel.ProductViewModel


@Composable
fun ViewOrder(navController: NavController, idCliente: Int) {

    val encomendaViewModel: EncomendaViewModel = viewModel()
    val productViewModel: ProductViewModel = viewModel()
    val menuViewModel: MenuViewModel = viewModel()

    val encomendas by encomendaViewModel.encomendas.collectAsState()
    val produtos by productViewModel.produtos.collectAsState()
    val menus by menuViewModel.menus.collectAsState()

    // Mapas de nomes
    val produtoNomes = produtos.associate { it.id to it.nome }
    val menuNomes = menus.associate { it.id to it.nome }

    // Carregar dados ao entrar
    LaunchedEffect(idCliente) {
        encomendaViewModel.carregarEncomendasComItens(idCliente)
        productViewModel.carregarProdutos()
        menuViewModel.carregarMenus()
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
                text = "As Minhas Encomendas",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 90.dp, bottom = 40.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(encomendas) { encomenda ->
                    ViewOrderItem(
                        encomenda = encomenda,
                        produtoNomes = produtoNomes,
                        menuNomes = menuNomes
                    )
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

@Composable
fun ViewOrderItem(
    encomenda: Encomenda,
    produtoNomes: Map<Int, String>,
    menuNomes: Map<Int, String>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                text = "Encomenda #${encomenda.id}",
                color = Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Total: ${String.format("%.2f", encomenda.total)}€",
                color = Color.DarkGray,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            val estado = if (encomenda.tempo_estimado.equals("pendente", ignoreCase = true)) {
                "Pendente"
            } else {
                encomenda.tempo_estimado
            }

            Text(
                text = "Estado: $estado",
                color = Color.Black,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )


            (encomenda.itens ?: emptyList()).forEach { item ->

                val itemName = when {
                    item.id_produto != null && item.id_produto > 0 ->
                        produtoNomes[item.id_produto] ?: "Produto"

                    item.id_menu != null && item.id_menu > 0 ->
                        menuNomes[item.id_menu] ?: "Menu"

                    else -> "Item"
                }


                Text(
                    text = "- $itemName (Qtd: ${item.quantidade})",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}