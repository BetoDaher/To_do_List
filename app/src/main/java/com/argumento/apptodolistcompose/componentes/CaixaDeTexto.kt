package com.argumento.apptodolistcompose.componentes

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import com.argumento.apptodolistcompose.ui.theme.BLACK
import com.argumento.apptodolistcompose.ui.theme.LIGHT_BLUE
import com.argumento.apptodolistcompose.ui.theme.ShapeEditText
import com.argumento.apptodolistcompose.ui.theme.WHITE

@Composable
fun CaixaDeTexto(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    label: String,
    maxLines: Int,
    keyboardType: KeyboardType
){
    OutlinedTextField(
        value,
        onValueChange,
        label = {
            Text(text = label)
        }, colors = TextFieldDefaults.colors(
            focusedLabelColor = LIGHT_BLUE,
            cursorColor = LIGHT_BLUE,
            focusedIndicatorColor = LIGHT_BLUE,
            focusedContainerColor  = WHITE,
            unfocusedContainerColor = WHITE
        ),
        shape = ShapeEditText.small,
        modifier = modifier,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType),
        maxLines = maxLines
    )
}