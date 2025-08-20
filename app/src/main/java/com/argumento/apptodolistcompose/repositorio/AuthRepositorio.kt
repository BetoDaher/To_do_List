package com.argumento.apptodolistcompose.repositorio

import com.argumento.apptodolistcompose.datasource.Auth
import com.argumento.apptodolistcompose.listener.ListenerAuth
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@ViewModelScoped
class AuthRepositorio @Inject constructor(private val auth: Auth) {

    fun cadastro(
        nome: String,
        email: String,
        senha: String,
        listenerAuth: ListenerAuth
    ){
        auth.cadastro(nome, email, senha, listenerAuth)
    }
    fun login(
        email: String,
        senha: String,
        listenerAuth: ListenerAuth
    ){
        auth.login(email, senha, listenerAuth)
    }
    fun verificarUsuarioLogado(): Flow<Boolean>{
        return auth.verificarUsuarioLogado()
    }
}