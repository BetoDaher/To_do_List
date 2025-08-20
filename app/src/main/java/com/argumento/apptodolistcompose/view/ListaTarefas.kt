package com.argumento.apptodolistcompose.view

import android.app.AlertDialog
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.argumento.apptodolistcompose.R
import com.argumento.apptodolistcompose.itemlista.TarefaItem
import com.argumento.apptodolistcompose.ui.theme.BLACK
import com.argumento.apptodolistcompose.ui.theme.Purple700
import com.argumento.apptodolistcompose.ui.theme.WHITE
import com.argumento.apptodolistcompose.viewmodel.TarefasViewModel
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaTarefas(
    navController: NavController,
    viewModel: TarefasViewModel = hiltViewModel()
){

    val context = LocalContext.current
    val nomeUsuario = viewModel.perfilUsuario().collectAsState("").value

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = Purple700
                ),
                title = {
                    Text(
                        "Lista de Tarefas",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = WHITE
                    )
                },
                actions = {

                    Text(text = nomeUsuario, fontSize = 17.sp,
                        color = WHITE,
                        fontWeight = FontWeight.Medium)

                    TextButton(
                        onClick = {
                       val alertDialog = AlertDialog.Builder(context)

                            alertDialog.setTitle("Deslogar")
                            alertDialog.setMessage("Deseja realmente deslogar?")

                            alertDialog.setPositiveButton("Sim"){_,_ ->
                                //viewModel.deslogar()
                                FirebaseAuth.getInstance().signOut()
                                navController.navigate("login")
                            }

                            alertDialog.setNegativeButton("Não"){_,_ ->
                                //alertDialog.setCancelable(true)
                                Toast.makeText(context, "Ação cancelada", Toast.LENGTH_SHORT).show()
                            }

                            alertDialog.show()
                        }
                    ){
                        Text(
                            "Sair",
                            fontSize = 16.sp,
                            color = WHITE
                        )
                    }
                }
            )
        }, containerColor = BLACK,
        floatingActionButton = {
            FloatingActionButton(modifier = Modifier.padding(bottom = 20.dp, end = 20.dp),
                onClick = {
                    navController.navigate("salvarTarefa")
                },
                containerColor = Purple700
            ) {
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_add),
                    contentDescription = "Adicionar Tarefa"
                )
            }
        }
    ) { innerPadding ->

        val listaTarefas = viewModel.recuperarTarefas().collectAsState(mutableListOf()).value

        LazyColumn(
            contentPadding = innerPadding
        ){

            itemsIndexed(
                listaTarefas
            ){
                position, _ ->
                TarefaItem(position = position,
                    listaTarefas = listaTarefas,
                    context = context,
                    navController = navController, viewModel)

            }
        }
    }

}