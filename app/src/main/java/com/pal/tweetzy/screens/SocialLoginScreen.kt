package com.pal.tweetzy.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pal.tweetzy.R
import com.pal.tweetzy.ui.theme.ButtonColor

@Composable
fun SocialLoginScreen(onClick: (Int) -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize(1f)
            .background(Color.White)
            .padding(20.dp)
    ) {
            SocialLoginHeader(onClick)
    }
}

@Composable
fun SocialLoginHeader(onClick: (Int) -> Unit) {
    Box {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painterResource(R.drawable.vecteezy),
                contentDescription = "logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(160.dp)
                    .width(160.dp)
            )

            Text(
                "Tweetzy Loin",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = ButtonColor,
            )

            Text(
                "APPSTA",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 22.sp,
                fontWeight = FontWeight.Thin,
                color = ButtonColor,
                modifier = Modifier.padding(0.dp, 7.dp, 0.dp, 10.dp)
            )

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                "Sign Up",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )

            Text(
                "It's easier to sign up now",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray,
                modifier = Modifier.padding(0.dp, 7.dp, 0.dp, 10.dp)
            )

            Spacer(modifier = Modifier.height(35.dp))

            Button(
                onClick = {
                    onClick(2)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(30.dp)
            )
            {
                Row {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "signup",
                        tint = Color.White
                    )
                    Text(
                        "Continue with Facebook",
                        modifier = Modifier.padding(10.dp, 0.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = {
                    onClick(3)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(30.dp)
            )
            {
                Row {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "signup",
                    )
                    Text(
                        "I'll use Email or Phone",
                        modifier = Modifier.padding(10.dp, 0.dp)
                    )
                }

            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                "Already have an account? Login", color = ButtonColor,
                modifier = Modifier
                    .padding(10.dp)
                    .clickable {
                        onClick(1)
                    })
        }
    }
}

