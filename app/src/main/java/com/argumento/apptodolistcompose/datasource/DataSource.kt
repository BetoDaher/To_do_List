package com.argumento.apptodolistcompose.datasource

import com.argumento.apptodolistcompose.model.Tarefa
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class DataSource @Inject constructor(){

    private val db = FirebaseFirestore.getInstance()

    private val _todastarefas = MutableStateFlow<MutableList<Tarefa>>(mutableListOf())
    val todasTarefas: StateFlow<MutableList<Tarefa>> = _todastarefas

    private val _nome = MutableStateFlow("")
    private val nome: StateFlow<String> = _nome

    fun salvarTarefa(
        tarefa: String,
        descricao: String,
        prioridade: Int,
        checkTarefa: Boolean
    ) {

        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid.toString()

        val tarefaMap = hashMapOf(
            "tarefa" to tarefa,
            "descricao" to descricao,
            "prioridade" to prioridade,
            "checkTarefa" to checkTarefa
        )
        //db.collection("tarefas").document(tarefa).set(tarefaMap).addOnCompleteListener {
        db.collection("tarefas").document(usuarioID)
            .collection("tarefas_usuario").document(tarefa)
            .set(tarefaMap).addOnCompleteListener {

        }.addOnFailureListener {

        }
    }

    fun recuperarTarefas(): Flow<MutableList<Tarefa>> {

        val listaTarefas: MutableList<Tarefa> = mutableListOf()
        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid.toString()

        db.collection("tarefas").document(usuarioID).collection("tarefas_usuario")
            .get()
            .addOnCompleteListener { querySnapshot ->

            if (
                querySnapshot.isSuccessful
            ) {
                for (documento in querySnapshot.result) {
                    val tarefa = documento.toObject(Tarefa::class.java)
                    listaTarefas.add(tarefa)
                }
                _todastarefas.value = listaTarefas
            }
        }
        return todasTarefas
    }

    fun deletarTarefa(
        tarefa: String
    ) {
        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid.toString()
        db.collection("tarefas").document(usuarioID).collection("tarefas_usuario").document(tarefa).delete().addOnCompleteListener {

        }.addOnFailureListener {

        }
    }

    fun atualizarEstadoTarefa(
        tarefa: String,
        checkTarefa: Boolean
    ){
        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid.toString()
        db.collection("tarefas").document(usuarioID).collection("tarefas_usuario").document(tarefa).update("checkTarefa", checkTarefa).addOnCompleteListener {

        }.addOnFailureListener {

        }
    }

    fun perfilUsuario(): Flow<String> {
        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid.toString()
        db.collection("usuarios").document(usuarioID).get().addOnCompleteListener {documentSnapshot ->
            if(documentSnapshot.isSuccessful){
                val nome = documentSnapshot.result.get("nome").toString()
                //val email = documentSnapshot.result.get("email").toString()
                //val ID = documentSnapshot.result.get("usuarioID").toString()
                _nome.value = nome
            }
        }
        return nome
    }

}