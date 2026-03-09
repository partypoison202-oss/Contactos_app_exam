package com.example.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.contactos_app.data.AppDatabase
import com.example.contactos_app.ui.theme.Contactos_appTheme
import com.example.contactos_app.ui.theme.DetalleScreen
import com.example.contactos_app.ui.theme.FormularioScreen
import com.example.contactos_app.ui.theme.ListaContactosScreen
import com.example.contactos_app.ui.viewmodel.ContactoViewModel

sealed class Screen(val route: String) {
    object Lista : Screen("lista")
    object Formulario : Screen("formulario/{id}") {
        fun createRoute(id: Int) = "formulario/$id"
    }
    object Detalle : Screen("detalle/{id}") {
        fun createRoute(id: Int) = "detalle/$id"
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 2. Inicialización de Room y ViewModel
        val db = AppDatabase.getDatabase(applicationContext)
        val dao = db.contactoDao()
        val viewModel = ContactoViewModel(dao)

        setContent {
            Contactos_appTheme {
                val navController = rememberNavController()

                // 3. Sistema de Navegación (NavHost)
                NavHost(
                    navController = navController,
                    startDestination = Screen.Lista.route
                ) {
                    // Pantalla de Lista de Contactos (Imagen 3)
                    composable(Screen.Lista.route) {
                        ListaContactosScreen(
                            viewModel = viewModel,
                            onAddContact = {
                                // -1 indica que es un contacto nuevo
                                navController.navigate(Screen.Formulario.createRoute(-1))
                            },
                            onContactClick = { id ->
                                navController.navigate(Screen.Detalle.createRoute(id))
                            }
                        )
                    }

                    // Pantalla de Formulario / Editar (Imagen 1)
                    composable(
                        route = Screen.Formulario.route,
                        arguments = listOf(navArgument("id") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val id = backStackEntry.arguments?.getInt("id") ?: -1
                        FormularioScreen(
                            viewModel = viewModel,
                            contactoId = id,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    // Pantalla de Detalle (Imagen 2)
                    composable(
                        route = Screen.Detalle.route,
                        arguments = listOf(navArgument("id") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val id = backStackEntry.arguments?.getInt("id") ?: -1
                        DetalleScreen(
                            viewModel = viewModel,
                            contactoId = id,
                            onBack = { navController.popBackStack() },
                            onEdit = {
                                navController.navigate(Screen.Formulario.createRoute(id))
                            }
                        )
                    }
                }
            }
        }
    }
}