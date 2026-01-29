package com.example.projeto.view.ecra

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.model.Encomenda
import com.example.projeto.model.EncomendaResponse
import com.example.projeto.viewModel.EncomendaViewModel
import com.example.projeto.viewModel.MenuViewModel
import com.example.projeto.viewModel.ProductViewModel

@Composable
fun RemoveOrder(navController: NavController, idCliente: Int) {

    val context = LocalContext.current

    val encomendaViewModel: EncomendaViewModel = viewModel()
    val productViewModel: ProductViewModel = viewModel()
    val menuViewModel: MenuViewModel = viewModel()

    val encomendas by encomendaViewModel.encomendas.collectAsState()
    val produtos by productViewModel.produtos.collectAsState()
    val menus by menuViewModel.menus.collectAsState()

    val produtoNomes = produtos.associate { it.id to it.nome }
    val menuNomes = menus.associate { it.id to it.nome }

    LaunchedEffect(idCliente) {
        encomendaViewModel.carregarEncomendasDoCliente(idCliente)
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
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {

            Text(
                text = "Remover Encomenda",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .padding(top = 90.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {

                items(encomendas) { encomenda ->

                    EncomendaItem(
                        encomenda = encomenda,
                        produtoNomes = produtoNomes,
                        menuNomes = menuNomes,
                        onRemove = {
                            encomendaViewModel.removerEncomenda(encomenda.id) { sucesso ->
                                if (sucesso) {
                                    encomendaViewModel.carregarEncomendasDoCliente(idCliente)
                                } else {
                                    Toast.makeText(context, "Erro ao remover", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_voltar),
                    contentDescription = "Voltar",
                    modifier = Modifier
                        .width(150.dp)
                        .height(40.dp)
                        .clickable { navController.popBackStack() },
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}

@Composable
fun EncomendaItem(
    encomenda: Encomenda,
    produtoNomes: Map<Int, String>,
    menuNomes: Map<Int, String>,
    onRemove: () -> Unit
) {
    val podeRemover = encomenda.tempo_estimado == "pendente"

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

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Encomenda #${encomenda.id}",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                if (podeRemover) {
                    IconButton(onClick = onRemove) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Remover",
                            tint = Color.Red
                        )
                    }
                } else {
                    Text(
                        text = "Finalizada",
                        color = Color.Red,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            Text(
                text = "Total: ${String.format("%.2f", encomenda.total)}€",
                color = Color.DarkGray,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            (encomenda.itens ?: emptyList()).forEach { item ->
                val itemName = when {
                    item.id_produto != null -> produtoNomes[item.id_produto] ?: "Produto"
                    item.id_menu != null -> menuNomes[item.id_menu] ?: "Menu"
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