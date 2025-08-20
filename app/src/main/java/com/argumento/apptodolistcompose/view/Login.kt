package com.argumento.apptodolistcompose.view

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.argumento.apptodolistcompose.R
import com.argumento.apptodolistcompose.componentes.BotaoAuth
import com.argumento.apptodolistcompose.listener.ListenerAuth
import com.argumento.apptodolistcompose.ui.theme.DARK_BLUE
import com.argumento.apptodolistcompose.ui.theme.DARK_PINK
import com.argumento.apptodolistcompose.ui.theme.ShapeEditText
import com.argumento.apptodolistcompose.viewmodel.AuthViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Login(
    navController: NavController,
    viewModel: AuthViewModel
){
    val context = LocalContext.current
    var usuarioLogado = viewModel.verificarUsuarioLogado().collectAsState(false).value

    LaunchedEffect(usuarioLogado) {
        if (usuarioLogado) {
            navController.navigate("listaTarefas")
        }else{
            usuarioLogado = false
        }
    }

    Scaffold(
        modifier = Modifier.background( Color.Transparent)
    ) {

        Column (
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            DARK_BLUE,
                            DARK_PINK
                        )
                    )
                )
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){

            var email by remember {
                mutableStateOf("")
            }

            var senha by remember {
                mutableStateOf("")
            }

            var mensagem by remember {
                mutableStateOf("")
            }

            var visibilidadeSenha by remember {
                mutableStateOf(false)
            }

            var iconSenha = if(visibilidadeSenha){
                painterResource(id = R.drawable.baseline_visibility_on)
            }else{
                painterResource(id = R.drawable.baseline_visibility_off)
            }

            Icon(
                modifier = Modifier.size(100.dp),
                painter = painterResource(id = R.drawable.baseline_task),
                contentDescription = "Ícone da Tarefa",
                tint = Color.White
            )

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 10.dp, 20.dp, 0.dp),
                value = email,
                onValueChange = {
                    email = it
                },
                label = { Text("Email"
                ) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = Transparent,
                    disabledContainerColor = Transparent,
                    errorContainerColor = Transparent,
                    cursorColor = Blue,
                    focusedBorderColor = Blue,
                    unfocusedBorderColor = Black,
                    focusedLabelColor = Blue,
                    unfocusedLabelColor = Black,
                    focusedTrailingIconColor = Blue,
                    unfocusedTrailingIconColor = Black
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                maxLines = 1,
                textStyle = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                ),
                trailingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_email),
                        contentDescription = "Email"
                    )
                },
                shape = ShapeEditText.small
            )

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 10.dp, 20.dp, 0.dp),
                value = senha,
                onValueChange = {
                    senha = it
                },
                label = { Text("Senha"
                ) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = Transparent,
                    disabledContainerColor = Transparent,
                    errorContainerColor = Transparent,
                    cursorColor = Blue,
                    focusedBorderColor = Blue,
                    unfocusedBorderColor = Black,
                    focusedLabelColor = Blue,
                    unfocusedLabelColor = Black,
                    focusedTrailingIconColor = Blue,
                    unfocusedTrailingIconColor = Black
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                maxLines = 1,
                textStyle = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                ),
                trailingIcon = {

                    IconButton(
                        onClick = {
                            visibilidadeSenha = !visibilidadeSenha
                        }
                    ) { }

                    Icon(
                        painter = iconSenha,
                        contentDescription = "Senha"
                    )
                },
                shape = ShapeEditText.small,
                visualTransformation = if(visibilidadeSenha){
                    VisualTransformation.None
                }else{
                    PasswordVisualTransformation()
                }
            )

            Text(text = mensagem, Modifier.padding(top = 10.dp), fontSize = 18.sp, color = White, fontWeight = FontWeight.Medium)
            BotaoAuth(
                onClick = {
                    viewModel.login(email, senha, object : ListenerAuth {
                        override fun onSucess(mensagem: String, tela: String) {
                                Toast.makeText(context, mensagem, Toast.LENGTH_SHORT).show()
                            navController.navigate(tela)
                        }

                        override fun onFailure(erro: String) {
                            mensagem = erro
                        }

                    })
                },
                text = "Entrar"
            )

            Spacer(modifier = Modifier.padding(20.dp))

            TextButton(
                onClick = {
                    navController.navigate("cadastro")
                }
            ) {
                Text(text = "Não tem conta? Cadastre se agora!", Modifier.padding(top = 10.dp), fontSize = 18.sp, color = White, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.padding(0.dp,0.dp,0.dp,20.dp))

        }

    }

}