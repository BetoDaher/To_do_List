package com.argumento.apptodolistcompose.itemlista

import android.app.AlertDialog
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.argumento.apptodolistcompose.model.Tarefa
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_GREEN_ENABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_RED_ENABLE
import com.argumento.apptodolistcompose.ui.theme.RADIO_BUTTON_YELLOW_ENABLE
import com.argumento.apptodolistcompose.ui.theme.ShapeCardPrioridade
import com.argumento.apptodolistcompose.ui.theme.WHITE
import com.argumento.apptodolistcompose.viewmodel.TarefasViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun TarefaItem(
    position: Int,
    listaTarefas: MutableList<Tarefa>,
    context: Context,
    navController: NavController,
    viewModel: TarefasViewModel = hiltViewModel()
){

    val context = LocalContext.current

    val tituloTarefa = listaTarefas[position].tarefa
    val descricaoTarefa = listaTarefas[position].descricao
    val prioridade = listaTarefas[position].prioridade
    val tarefaConcluida = listaTarefas[position].checkTarefa

    val scope = rememberCoroutineScope()
    var isChecked by remember { mutableStateOf(tarefaConcluida) }

    val nilvelDePrioridade: String = when(prioridade) {
        0 -> {
            "Sem Prioridade"
        }

        1 -> {
            "Prioridade Baixa"
        }

        2 -> {
            "Prioridade Média"
        }

        else -> {
            "Prioridade Alta"
        }
    }

    var color = when(prioridade) {
        0 -> {
            Color.Black
        }
        1 -> {
            RADIO_BUTTON_GREEN_ENABLE
        }
        2 -> {
            RADIO_BUTTON_YELLOW_ENABLE
        }
        else -> {
            RADIO_BUTTON_RED_ENABLE
        }
    }

    fun alerDialogDeleteContact() {
        val alertDialog = AlertDialog.Builder(context)
        alertDialog.setTitle("Deletar Tarefa?")
        alertDialog.setMessage("Deseja deletar a Tarefa? Após isso não será possível recuperar")
        alertDialog.setPositiveButton("Sim"){_,_ ->

            viewModel.deletarTarefa(tituloTarefa.toString())

            scope.launch(Dispatchers.Main){
                listaTarefas.removeAt(position)
                navController.navigate("listaTarefas")
                Toast.makeText(context, "Tarefa Deletada", Toast.LENGTH_SHORT).show()
            }
        }
        alertDialog.setNegativeButton("Não"){_,_ ->
        }
        alertDialog.show()
    }


    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(WHITE),
        shape = ShapeDefaults.Medium

    ){

        ConstraintLayout (
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ){
            val(txtTitulo,
                txtDescricao,
                cardPrioridade,
                txtPrioridade,
                btDeletar,
                checkTarefa) = createRefs()

            Text(
                text = tituloTarefa.toString(),
                modifier = Modifier.constrainAs(txtTitulo){
                    top.linkTo(parent.top, margin = 10.dp)
                    start.linkTo(parent.start, margin = 10.dp)
                }
            )

            Text(
                text = descricaoTarefa.toString(),
                modifier = Modifier.constrainAs(txtDescricao){
                    top.linkTo(txtTitulo.bottom, margin = 10.dp)
                    start.linkTo(parent.start, margin = 10.dp)
                }
            )

            Text(
                text = nilvelDePrioridade,
                modifier = Modifier.constrainAs(txtPrioridade){
                    top.linkTo(txtDescricao.bottom, margin = 10.dp)
                    start.linkTo(parent.start, margin = 10.dp)
                    bottom.linkTo(parent.bottom, margin = 10.dp)
                }
            )

            Card(
                colors = CardDefaults.cardColors(color),
                modifier = Modifier
                    .size(30.dp)
                    .constrainAs(cardPrioridade) {
                        top.linkTo(txtDescricao.bottom, margin = 10.dp)
                        start.linkTo(txtPrioridade.end, margin = 10.dp)
                        bottom.linkTo(parent.bottom, margin = 10.dp)
                    },
                shape = ShapeCardPrioridade.large
            ){

            }


            IconButton(
                onClick = {
                    alerDialogDeleteContact()
                },
                modifier = Modifier.constrainAs(btDeletar){
                    top.linkTo(txtDescricao.bottom, margin = 10.dp)
                    start.linkTo(cardPrioridade.end, margin = 30.dp)
                    end.linkTo(parent.end, margin = 10.dp)
                    bottom.linkTo(parent.bottom, margin = 10.dp)
                }
            ) {
                Image( imageVector = ImageVector.vectorResource(id = com.argumento.apptodolistcompose.R.drawable.ic_delete),
                    contentDescription = "Deletar Tarefa"
                )
            }

            Checkbox(
                checked = isChecked!!,
                onCheckedChange = {
                    isChecked = it

                    scope.launch (Dispatchers.IO){

                        if(isChecked!!){
                            viewModel.atualizarEstadoTarefa(tituloTarefa!!, true)
                        }else{
                            viewModel.atualizarEstadoTarefa(tituloTarefa!!, false)
                        }

                    }
                },
                modifier = Modifier.constrainAs(checkTarefa){
                    start.linkTo(btDeletar.end, margin = 10.dp)
                    top.linkTo(txtDescricao.bottom, margin = 10.dp)
                    end.linkTo(parent.end, margin = 10.dp)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = RADIO_BUTTON_GREEN_ENABLE,
                    uncheckedColor = Color.Black
                )
            )

        }

    }

}