package com.example.projeto.view.ecra

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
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
import com.example.projeto.model.EncomendaRequest
import com.example.projeto.model.MenuItem
import com.example.projeto.model.ProdutoItem
import com.example.projeto.viewModel.EncomendaViewModel
import com.example.projeto.viewModel.MenuViewModel
import com.example.projeto.viewModel.ProductViewModel


@Composable
fun PlaceOrder(navController: NavController, idCliente: Int) {

    val context = LocalContext.current

    // ViewModels Retrofit
    val productViewModel: ProductViewModel = viewModel()
    val menuViewModel: MenuViewModel = viewModel()
    val encomendaViewModel: EncomendaViewModel = viewModel()

    // Dados vindos da API
    val produtos by productViewModel.produtos.collectAsState()
    val menus by menuViewModel.menus.collectAsState()

    // IDs selecionados
    var selectedProductIds by remember { mutableStateOf<List<Int>>(emptyList()) }
    var selectedMenuIds by remember { mutableStateOf<List<Int>>(emptyList()) }

    // Quantidades
    val productQuantities = remember { mutableStateMapOf<Int, Int>() }
    val menuQuantities = remember { mutableStateMapOf<Int, Int>() }

    // Recuperar quantidades vindas do Amount
    val productQuantitiesUpdate =
        navController.currentBackStackEntry?.savedStateHandle
            ?.get<List<Pair<Int, Int>>>("productQuantities")

    productQuantitiesUpdate?.forEach { (id, qty) ->
        productQuantities[id] = qty
    }

    val menuQuantitiesUpdate =
        navController.currentBackStackEntry?.savedStateHandle
            ?.get<List<Pair<Int, Int>>>("menuQuantities")

    menuQuantitiesUpdate?.forEach { (id, qty) ->
        menuQuantities[id] = qty
    }

    // Obter IDs selecionados vindos das outras telas
    val currentBackStackEntry = navController.currentBackStackEntry

    LaunchedEffect(currentBackStackEntry) {
        snapshotFlow { currentBackStackEntry?.savedStateHandle }
            .collect { savedStateHandle ->

                savedStateHandle?.get<List<Int>>("selectedProductIds")?.let { list ->
                    selectedProductIds = list
                    list.forEach { id ->
                        productQuantities.putIfAbsent(id, 1)
                    }
                }

                savedStateHandle?.get<List<Int>>("selectedMenuIds")?.let { list ->
                    selectedMenuIds = list
                    list.forEach { id ->
                        menuQuantities.putIfAbsent(id, 1)
                    }
                }
            }
    }

    // Cálculo do total de itens
    val itemCount by remember {
        derivedStateOf {
            productQuantities.values.sum() + menuQuantities.values.sum()
        }
    }

    // Criar encomenda via API
    fun criarEncomendaAPI() {

        if (selectedProductIds.isEmpty() && selectedMenuIds.isEmpty()) {
            Toast.makeText(context, "Nenhum item selecionado", Toast.LENGTH_SHORT).show()
            return
        }

        val produtosRequest = selectedProductIds.map { id ->
            val quantidade = productQuantities[id] ?: 1
            ProdutoItem(id_produto = id, quantidade = quantidade)
        }

        val menusRequest = selectedMenuIds.map { id ->
            val quantidade = menuQuantities[id] ?: 1
            MenuItem(id_menu = id, quantidade = quantidade)

        }

        val request = EncomendaRequest(
            id_cliente = idCliente,
            produtos = produtosRequest,
            menus = menusRequest
        )

        encomendaViewModel.criarEncomenda(request) { sucesso ->
            if (sucesso) {
                navController.navigate("main/$idCliente") {
                    popUpTo("placeOrder") { inclusive = true }
                }
            } else {
                Toast.makeText(context, "Erro ao criar encomenda", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // UI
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
                .padding(32.dp),
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = "Fazer Encomenda",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 100.dp)
                    .padding(top = 65.dp)
            )

            // Botão lista produtos
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_lista_p),
                    contentDescription = "Lista de Produtos",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            navController.navigate("listaProdutos/$idCliente")
                        }
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            // Botão lista menus
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_lista_m),
                    contentDescription = "Lista de Menu",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            navController.navigate("listaMenu/$idCliente")
                        }
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            // Botão quantidades
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.botao_quantidade),
                    contentDescription = "Quantidade",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            if (selectedProductIds.isNotEmpty() || selectedMenuIds.isNotEmpty()) {

                                navController.currentBackStackEntry?.savedStateHandle?.apply {
                                    set("selectedProductIds", selectedProductIds)
                                    set("selectedMenuIds", selectedMenuIds)
                                }

                                navController.navigate("amount/$idCliente")
                            }
                        }
                )
            }

            // Contador de itens
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.n_artigos),
                    contentDescription = "Número de artigos",
                    modifier = Modifier.size(200.dp)
                )

                Spacer(modifier = Modifier.width(28.dp))

                Box(modifier = Modifier.wrapContentSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.caixa_n),
                        contentDescription = "Caixa do número",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.size(60.dp)
                    )
                    Text(
                        text = itemCount.toString(),
                        color = Color.Black,
                        fontSize = 26.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Botões inferiores
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 30.dp)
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

                Spacer(modifier = Modifier.weight(1f))

                Image(
                    painter = painterResource(id = R.drawable.botao_adicionar),
                    contentDescription = "Adicionar",
                    modifier = Modifier
                        .width(150.dp)
                        .height(40.dp)
                        .clickable {
                            if (selectedProductIds.isNotEmpty() || selectedMenuIds.isNotEmpty()) {
                                criarEncomendaAPI()
                            }
                        },
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}