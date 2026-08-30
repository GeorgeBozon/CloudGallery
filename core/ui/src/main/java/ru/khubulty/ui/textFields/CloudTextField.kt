package ru.khubulty.ui.textFields

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.khubulty.ui.R


@Composable
fun CloudTextField(
    value: String,
    modifier: Modifier,
    isEnabled: Boolean = true,
    isForPassword: Boolean = false,
    onValueChange: (String) -> Unit = {},
    placeholder: String,
    singleLine: Boolean = true,
    isError: Boolean = false,
    supportingText: String? = null,
) {
    var privateMode by remember { mutableStateOf(true) }
    OutlinedTextField(
        enabled = isEnabled,
        modifier = modifier,
        value = value,
        trailingIcon = {
            if (isForPassword && privateMode) Image(
                modifier = Modifier.clickable { privateMode = !privateMode },
                contentDescription = null,
                painter = painterResource(R.drawable.ic_visibility_off)
            ) else if (isForPassword) {
                Image(
                    modifier = Modifier.clickable { privateMode = !privateMode },
                    contentDescription = null,
                    painter = painterResource(R.drawable.ic_visibility)
                )
            }
        },
        isError = isError,
        supportingText = {
            if (!supportingText.isNullOrEmpty() && isError) {
                Text(text = supportingText)
            }
        },
        visualTransformation = if (privateMode && isForPassword) PasswordVisualTransformation() else VisualTransformation.None,
        onValueChange = onValueChange,
        placeholder = { Text(text = placeholder) },
        singleLine = singleLine,
        colors = OutlinedTextFieldDefaults.colors()
            .copy(focusedIndicatorColor = Color.Black, focusedPlaceholderColor = Color.Gray)
    )
}

@Preview
@Composable
private fun Preview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(color = Color.White)
    ) {
        CloudTextField(
            isForPassword = true,
            placeholder = "Password",
            value = "",
            isError = false,
            supportingText = "",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}