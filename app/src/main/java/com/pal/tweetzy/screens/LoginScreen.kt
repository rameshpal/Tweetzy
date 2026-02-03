package com.pal.tweetzy.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pal.tweetzy.R
import com.pal.tweetzy.ui.theme.ButtonColor

@Composable
fun LoginScreen(onClick: (Int) -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(1f)
    ) {
        Column {
            LoginScreenHeader()
            LoginForm(onClick)
        }
    }
}

@Composable
fun LoginScreenHeader() {
    Box(
        modifier = Modifier
            .paint(
                painterResource(R.drawable.screen_bg)
            )
            .fillMaxWidth(1f)
    ) {
        Column {
            Text(
                "Welcome Back..!",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White,
                modifier = Modifier.padding(25.dp, 40.dp, 0.dp, 10.dp)
            )
            Text(
                "Login Screen",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 22.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White,
                modifier = Modifier.padding(25.dp, 0.dp, 0.dp, 10.dp)
            )
        }
    }
}

@Composable
fun LoginForm(onClick: (Int) -> Unit) {
    val mContext = LocalContext.current

    val passwordVisible = rememberSaveable { mutableStateOf(false) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isClicked by remember { mutableStateOf(false) }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize(1f)
            .background(Color.White)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(.8f),
                label = { Text("Email Address") },
                value = email,
                shape = RoundedCornerShape(20),
                onValueChange = { newText -> email = newText },
                placeholder = { Text("ramesh_pal@ymail.com") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(.8f),
                label = { Text("Password") },
                value = password,
                shape = RoundedCornerShape(20),
                onValueChange = { newText -> password = newText },
                visualTransformation = if (passwordVisible.value) VisualTransformation.None else PasswordVisualTransformation(),
                placeholder = { Text("Password") },
                trailingIcon = {
                    val image = if (passwordVisible.value)
                        Icons.Filled.CheckCircle
                    else Icons.Filled.Lock

                    val description =
                        if (passwordVisible.value) "Hide password" else "Show password"

                    IconButton(onClick = { passwordVisible.value = !passwordVisible.value }) {
                        Icon(imageVector = image, description)
                    }
                }
            )

            CheckBoxWithText("Remember me", isClicked, onStateChange = {
                isClicked = it
            })

            Spacer(modifier = Modifier.height(20.dp))

            ButtonView(
                Modifier
                    .padding(20.dp, 15.dp)
                    .fillMaxWidth(.5f)
                    .height(45.dp), "Login",
                onClick = {
                    onClick(0)
                }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text("New User? Register Here", color = ButtonColor, modifier = Modifier.padding(10.dp)
                .clickable{
                    onClick(1)
                })
        }
    }
}