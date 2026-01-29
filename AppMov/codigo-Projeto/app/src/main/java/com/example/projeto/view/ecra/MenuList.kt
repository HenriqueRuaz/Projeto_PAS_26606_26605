package com.example.projeto.view.ecra

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.projeto.R
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projeto.viewModel.MenuViewModel

@Composable
fun MenuList(navController: NavController, idCliente: Int) {

    val viewModel: MenuViewModel = viewModel()
    val menus by viewModel.menus.collectAsState()

    var selectedMenuIds by remember { mutableStateOf<Set<Int>>(emptySet()) }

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
                text = "Selecionar Menus",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .padding(top = 90.dp)
                    .align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(48.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .heightIn(max = 450.dp)
                    .padding(vertical = 8.dp)
            ) {

                items(menus) { menu ->

                    val isSelected = selectedMenuIds.contains(menu.id)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .clickable {
                                    selectedMenuIds =
                                        if (isSelected)
                                            selectedMenuIds - menu.id
                                        else
                                            selectedMenuIds + menu.id
                                },
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Checkbox(
                                checked = isSelected,
                                onCheckedChange = {
                                    selectedMenuIds =
                                        if (it)
                                            selectedMenuIds + menu.id
                                        else
                                            selectedMenuIds - menu.id
                                }
                            )

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = menu.nome,
                                    color = Color.Black,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "%.2f€".format(menu.preco),
                                    color = Color.DarkGray,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = menu.detalhes,
                                    color = Color.Gray,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(124.dp))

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
                    contentDescription = "Adicionar",
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .clickable {
                            navController.previousBackStackEntry?.savedStateHandle?.set(
                                "selectedMenuIds",
                                selectedMenuIds.toList()
                            )
                            navController.popBackStack()
                        },
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}