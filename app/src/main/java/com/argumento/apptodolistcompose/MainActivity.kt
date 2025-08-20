package com.argumento.apptodolistcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.argumento.apptodolistcompose.ui.theme.APPToDoListComposeTheme
import com.argumento.apptodolistcompose.view.Cadastro
import com.argumento.apptodolistcompose.view.ListaTarefas
import com.argumento.apptodolistcompose.view.Login
import com.argumento.apptodolistcompose.view.SalvarTarefa
import com.argumento.apptodolistcompose.viewmodel.AuthViewModel
import com.argumento.apptodolistcompose.viewmodel.TarefasViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPToDoListComposeTheme {

                val navController = rememberNavController()
                val tarefasViewModel: TarefasViewModel = hiltViewModel()
                val authViewModel: AuthViewModel = hiltViewModel()

                NavHost(navController = navController, startDestination = "login") {

                    composable(
                        route = "login"
                    ){
                        Login(navController, authViewModel)
                    }

                    composable(
                        route = "cadastro"
                    ){
                        Cadastro(navController, authViewModel)
                    }

                    composable(
                        route = "listaTarefas"
                    ){
                        ListaTarefas(navController, tarefasViewModel)
                    }

                    composable(
                        route = "salvarTarefa"
                    ){
                        SalvarTarefa(navController, tarefasViewModel)
                    }

                }

            }
        }
    }
}
