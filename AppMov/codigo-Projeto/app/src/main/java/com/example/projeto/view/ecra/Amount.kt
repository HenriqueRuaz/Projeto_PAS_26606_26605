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
import androidx.navigation.NavController
import com.example.projeto.R
import com.example.projeto.viewModel.ProductViewModel
import com.example.projeto.viewModel.MenuViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun Amount(navController: NavController, idCliente: Int) {

    // Recuperar IDs selecionados
    val selectedProductIds = remember {
        navController.previousBackStackEntry?.savedStateHandle?.get<List<Int>>("selectedProductIds")
            ?: emptyList()
    }

    val selectedMenuIds = remember {
        navController.previousBackStackEntry?.savedStateHandle?.get<List<Int>>("selectedMenuIds")
            ?: emptyList()
    }

    // ViewModels Retrofit
    val productViewModel = remember { ProductViewModel() }
    val menuViewModel = remember { MenuViewModel() }

    // Dados
    val allProducts by productViewModel.produtos.collectAsState(initial = emptyList())
    val allMenus by menuViewModel.menus.collectAsState(initial = emptyList())

    // Filtrados
    val selectedProducts = remember(allProducts, selectedProductIds) {
        allProducts.filter { it.id in selectedProductIds }
    }

    val selectedMenus = remember(allMenus, selectedMenuIds) {
        allMenus.filter { it.id in selectedMenuIds }
    }

    // Quantidades reativas
    val productQuantities = remember { mutableStateMapOf<Int, Int>() }
    val menuQuantities = remember { mutableStateMapOf<Int, Int>() }

    // Recuperar quantidades vindas do PlaceOrder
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

    // Inicializar a 1 caso não existam
    LaunchedEffect(selectedProducts, selectedMenus) {
        selectedProducts.forEach { p -> productQuantities.putIfAbsent(p.id, 1) }
        selectedMenus.forEach { m -> menuQuantities.putIfAbsent(m.id, 1) }
    }

    // Cálculo do total de itens
    val itemCount by remember {
        derivedStateOf {
            productQuantities.values.sum() + menuQuantities.values.sum()
        }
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
                text = "Ajustar Quantidades",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .padding(top = 90.dp)
                    .align(Alignment.Start)
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {

                // Produtos
                if (selectedProducts.isNotEmpty()) {
                    item {
                        Text(
                            text = "Produtos",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    items(selectedProducts) { produto ->
                        QuantityItem(
                            name = produto.nome,
                            price = produto.preco,
                            quantity = productQuantities[produto.id] ?: 1,
                            onIncrement = {
                                val current = productQuantities[produto.id] ?: 1
                                productQuantities[produto.id] = current + 1
                            },
                            onDecrement = {
                                val current = productQuantities[produto.id] ?: 1
                                if (current > 1) {
                                    productQuantities[produto.id] = current - 1
                                }
                            }
                        )
                    }
                }

                // Menus
                if (selectedMenus.isNotEmpty()) {
                    item {
                        Text(
                            text = "Menus",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    items(selectedMenus) { menu ->
                        QuantityItem(
                            name = menu.nome,
                            price = menu.preco,
                            quantity = menuQuantities[menu.id] ?: 1,
                            onIncrement = {
                                val current = menuQuantities[menu.id] ?: 1
                                menuQuantities[menu.id] = current + 1
                            },
                            onDecrement = {
                                val current = menuQuantities[menu.id] ?: 1
                                if (current > 1) {
                                    menuQuantities[menu.id] = current - 1
                                }
                            }
                        )
                    }
                }
            }

            // Botões inferiores
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Image(
                    painter = painterResource(id = R.drawable.botao_voltar),
                    contentDescription = "Voltar",
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                        .clickable { navController.popBackStack() },
                    contentScale = ContentScale.FillBounds
                )

                Image(
                    painter = painterResource(id = R.drawable.botao_adicionar),
                    contentDescription = "Confirmar",
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .clickable {
                            navController.previousBackStackEntry?.savedStateHandle?.apply {
                                set(
                                    "productQuantities",
                                    productQuantities.map { it.key to it.value }
                                )
                                set(
                                    "menuQuantities",
                                    menuQuantities.map { it.key to it.value }
                                )
                            }
                            navController.popBackStack()
                        },
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}

@Composable
fun QuantityItem(
    name: String,
    price: Double,
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "€${"%.2f".format(price)}",
                fontSize = 16.sp,
                color = Color.White
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Botão -
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onDecrement() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "-",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Quantidade
            Text(
                text = quantity.toString(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // Botão +
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onIncrement() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}