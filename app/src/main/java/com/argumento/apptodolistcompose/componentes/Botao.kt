package com.argumento.apptodolistcompose.componentes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.argumento.apptodolistcompose.ui.theme.LIGHT_BLUE
import com.argumento.apptodolistcompose.ui.theme.WHITE

@Composable
fun Botao(

    onClick: () -> Unit,
    texto: String,
    modifier: Modifier = Modifier

){

    Button(
        onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = LIGHT_BLUE,
            contentColor = WHITE
        ),
        modifier = modifier

    ){
        Text(text = texto, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }

}