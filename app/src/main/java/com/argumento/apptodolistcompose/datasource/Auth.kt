package com.argumento.apptodolistcompose.datasource

import com.argumento.apptodolistcompose.listener.ListenerAuth
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class Auth  @Inject constructor() {

    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()

    val _verificarUsuarioLogado = MutableStateFlow(false)
    val verificarUsuarioLogado: StateFlow<Boolean> = _verificarUsuarioLogado


    fun cadastro(
        nome: String,
        email: String,
        senha: String,
        listenerAuth: ListenerAuth
    ) {
        // Lógica de cadastro - primeiro verificar se todos os campos do cadastro estão preenchidos

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            listenerAuth.onFailure("Preencha todos os campos")
        } else {
            auth.createUserWithEmailAndPassword(email, senha).addOnCompleteListener { cadastro ->
                if (cadastro.isSuccessful) {
                    val usuarioId = FirebaseAuth.getInstance().currentUser?.uid.toString()
                    val dadosUsuarioMap = hashMapOf(
                        "nome" to nome,
                        "email" to email,
                        "usuarioID" to usuarioId
                    )
                    db.collection("usuarios").document(usuarioId).set(dadosUsuarioMap)
                        .addOnCompleteListener {
                            listenerAuth.onSucess("Cadastro realizado com sucesso", "login")
                        }.addOnFailureListener {
                            listenerAuth.onFailure("Erro inesperado ao cadastrar usuário")
                        }
                }


            }.addOnFailureListener { exception ->

                //val erro = "Erro : ${exception.toString()}"
                val erro = when (exception) {
                    is FirebaseAuthWeakPasswordException -> "Digite uma senha com no mínimo 6 caracteres"
                    is FirebaseAuthInvalidCredentialsException -> "Digite um email válido"
                    is FirebaseNetworkException -> "Sem conexão com a internet"
                    is FirebaseAuthUserCollisionException -> "Esta conta já foi cadastrada"
                    else -> "Erro ao cadastrar usuário"
                }
                listenerAuth.onFailure(erro)
            }

        }
    }

    fun login(
        email: String,
        senha: String,
        listenerAuth: ListenerAuth
    ) {
        if (email.isEmpty() || senha.isEmpty()) {
            listenerAuth.onFailure("Preencha todos os campos")
        } else {
            auth.signInWithEmailAndPassword(email, senha).addOnCompleteListener { autenticacao ->
                if (autenticacao.isSuccessful) {
                    listenerAuth.onSucess("Login realizado com sucesso", "listaTarefas")
                }
            }.addOnFailureListener { exception ->
                val erro = when (exception) {
                    is FirebaseAuthInvalidCredentialsException -> "Email ou senha incorretos"
                    is FirebaseNetworkException -> "Sem conexão com a internet"
                    else -> "Erro ao fazer login"
                }
                listenerAuth.onFailure(erro)
            }
        }

    }

    fun verificarUsuarioLogado(): Flow<Boolean>{
        val usuarioLogado = FirebaseAuth.getInstance().currentUser
        _verificarUsuarioLogado.value = usuarioLogado != null
        return verificarUsuarioLogado
    }


}