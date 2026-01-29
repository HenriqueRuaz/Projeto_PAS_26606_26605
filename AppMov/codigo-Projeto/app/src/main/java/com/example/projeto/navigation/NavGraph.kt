package com.example.projeto.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projeto.view.CodeScreen
import com.example.projeto.view.HomeScreen
import com.example.projeto.view.LoginScreen
import com.example.projeto.view.MainScreen
import com.example.projeto.view.RecoverScreen
import com.example.projeto.view.RegisterScreen
import com.example.projeto.view.ecra.Amount
import com.example.projeto.view.ecra.FinishOrder
import com.example.projeto.view.ecra.MenuList
import com.example.projeto.view.ecra.PlaceOrder
import com.example.projeto.view.ecra.ProductList
import com.example.projeto.view.ecra.RemoveOrder
import com.example.projeto.view.ecra.ViewOrder
import com.example.projeto.viewModel.ClienteViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val clienteViewModel = remember { ClienteViewModel() }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }

        composable("register") {
            RegisterScreen(
                navController = navController,
                viewModel = clienteViewModel
            )
        }

        composable(
            route = "code/{codigo}",
            arguments = listOf(navArgument("codigo") { type = NavType.StringType })
        ) { backStackEntry ->
            val codigo = backStackEntry.arguments?.getString("codigo") ?: ""
            CodeScreen(navController, codigo)
        }

        composable("login") {
            LoginScreen(
                navController = navController,
                viewModel = clienteViewModel
            )
        }

        composable("recover") {
            RecoverScreen(
                navController = navController,
                viewModel = clienteViewModel
            )
        }

        // -----------------------------
        // TODAS AS ROTAS QUE ESTAVAM FORA
        // -----------------------------

        composable(
            route = "main/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            MainScreen(navController, idCliente)
        }

        composable(
            route = "placeOrder/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            PlaceOrder(navController, idCliente)
        }

        composable(
            route = "listaProdutos/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            ProductList(navController, idCliente)
        }

        composable(
            route = "listaMenu/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            MenuList(navController, idCliente)
        }

        composable(
            route = "amount/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            Amount(navController, idCliente)
        }

        composable(
            route = "removeOrder/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            RemoveOrder(navController, idCliente)
        }

        composable(
            route = "viewOrder/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            ViewOrder(navController, idCliente)
        }

        composable(
            route = "finishOrder/{idCliente}",
            arguments = listOf(navArgument("idCliente") { type = NavType.IntType })
        ) { backStackEntry ->
            val idCliente = backStackEntry.arguments?.getInt("idCliente") ?: 0
            FinishOrder(navController, idCliente)
        }
    }
}