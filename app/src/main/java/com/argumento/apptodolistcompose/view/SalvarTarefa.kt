package com.argumento.apptodolistcompose.view

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.argumento.apptodolistcompose.componentes.Botao
import com.argumento.apptodolistcompose.componentes.CaixaDeTexto
import com.argumento.apptodolistcompose.constantes.Constantes
import com.argumento.apptodolistcompose.ui.theme.Purple700
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_GREEN_DISABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_GREEN_ENABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_RED_DISABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_RED_ENABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_YELLOW_DISABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_YELLOW_ENABLE
import com.argumento.apptodolistcompose.ui.theme.WHITE
import com.argumento.apptodolistcompose.viewmodel.TarefasViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalvarTarefa(
    navController: NavController,
    viewModel: TarefasViewModel = hiltViewModel()
) {

    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = Purple700
                ),
                title = {
                    Text(
                        "Criar Tarefa",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = WHITE
                    )
                }
            )
        }, containerColor = WHITE
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {

            var tituloTarefa by remember {
                mutableStateOf(
                    ""
                )
            }

            var descricaoTarefa by remember {
                mutableStateOf(
                    ""
                )
            }

            var semPrioridadeTarefa by remember {
                mutableStateOf(
                    true
                )
            }

            var baixaPrioridadeTarefa by remember {
                mutableStateOf(
                    false
                )
            }

            var mediaPrioridadeTarefa by remember {
                mutableStateOf(
                    false
                )
            }

            var altaPrioridadeTarefa by remember {
                mutableStateOf(
                    false
                )
            }

            CaixaDeTexto(
                value = tituloTarefa,
                onValueChange = {
                    tituloTarefa = it
                },
                modifier = Modifier.fillMaxWidth().padding(20.dp, 20.dp, 20.dp, 0.dp),
                label = "Título da Tarefa",
                maxLines = 1,
                keyboardType = KeyboardType.Text
            )
            CaixaDeTexto(
                value = descricaoTarefa,
                onValueChange = {
                    descricaoTarefa = it
                },
                modifier = Modifier.fillMaxWidth().height(200.dp)
                    .padding(20.dp, 10.dp, 20.dp, 0.dp),
                label = "Descrição",
                maxLines = 4,
                keyboardType = KeyboardType.Text
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Nivel de Prioridade"
                )
                RadioButton(
                    selected = baixaPrioridadeTarefa,
                    onClick = {
                        baixaPrioridadeTarefa = !baixaPrioridadeTarefa
                    },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = RADIO_BUTTON_GREEN_ENABLE ,
                        unselectedColor = RADIO_BUTTON_GREEN_DISABLE
                    )
                )

                RadioButton(
                    selected = mediaPrioridadeTarefa,
                    onClick = {
                        mediaPrioridadeTarefa = !mediaPrioridadeTarefa
                    },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = RADIO_BUTTON_YELLOW_ENABLE,
                        unselectedColor = RADIO_BUTTON_YELLOW_DISABLE
                    )
                )

                RadioButton(
                    selected = altaPrioridadeTarefa,
                    onClick = {
                        altaPrioridadeTarefa = !altaPrioridadeTarefa
                    },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = RADIO_BUTTON_RED_ENABLE,
                        unselectedColor = RADIO_BUTTON_RED_DISABLE
                    )
                )

            }

            Botao(
                onClick = {

                    var mensagem = true

                    scope.launch(Dispatchers.IO){

                        if(
                            tituloTarefa.isEmpty()
                        ){
                            mensagem = false
                        }else if (
                            tituloTarefa.isNotEmpty() && descricaoTarefa.isNotEmpty() && baixaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_BAIXA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && descricaoTarefa.isNotEmpty() && mediaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_MEDIA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && descricaoTarefa.isNotEmpty() && altaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_ALTA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && descricaoTarefa.isNotEmpty() && semPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.SEM_PRIORIDADE, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && baixaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_BAIXA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && mediaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_MEDIA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && altaPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.PRIORIDADE_ALTA, false)
                            mensagem = true
                        }else if (
                            tituloTarefa.isNotEmpty() && semPrioridadeTarefa
                        ){
                            viewModel.salvarTarefa(tituloTarefa, descricaoTarefa, Constantes.SEM_PRIORIDADE, false)
                            mensagem = true
                        }
                    }

                    scope.launch(Dispatchers.Main){
                        if(mensagem){
                            Toast.makeText(context, "Tarefa Salva com Sucesso", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        }else{
                            Toast.makeText(context, "Titulo da Tarefa é Obrigatório", Toast.LENGTH_SHORT).show()
                        }
                    }

                },
                texto = "Salvar Tarefa",
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(20.dp)
            )

        }
    }
}


