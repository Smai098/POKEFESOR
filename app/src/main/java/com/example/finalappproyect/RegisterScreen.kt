package com.example.finalappproyect

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finalappproyect.ui.theme.FinalAppProyectTheme


@Composable
fun RegisterScreen(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var mail by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var password2 by remember { mutableStateOf("") }
    val passwordsMatch = password == password2
    val uP by remember { derivedStateOf { "$username $password" } }
    var age by remember { mutableStateOf(18) }
    var passwordVisible by remember { mutableStateOf(false) }
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = Color(180, 0, 20))
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "POKEFESOR",
                    fontSize = 60.sp,
                    fontFamily = FontFamily(Font(R.font.pokemon)),
                    color = Color.Black,
                    style = TextStyle(
                        drawStyle = Stroke(
                            width = 50f
                        )
                    ),
                )

                Text(
                    text = "POKEFESOR",
                    fontSize = 60.sp,
                    fontFamily = FontFamily(Font(R.font.pokemon)),
                    color = Color.White,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.pokefesor),
                "Icono",
                modifier = Modifier.width(230.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Registrate",
                    fontSize = 32.sp,
                    fontFamily = FontFamily(Font(R.font.pokemon)),
                    color = Color.Black,
                    style = TextStyle(
                        drawStyle = Stroke(
                            width = 30f
                        )
                    ),
                )

                Text(
                    text = "Registrate",
                    fontSize = 32.sp,
                    fontFamily = FontFamily(Font(R.font.pokemon)),
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            TextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(6.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF56A4F5),
                    unfocusedContainerColor = Color(0xFFB3D9FF),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),

                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Username",
                            fontFamily = FontFamily(Font(R.font.pokemon))
                        )
                    }

                }
            )
            TextField(
                value = mail,
                onValueChange = { mail = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(6.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF56A4F5),
                    unfocusedContainerColor = Color(0xFFB3D9FF),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),

                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Email",
                            fontFamily = FontFamily(Font(R.font.pokemon))
                        )
                    }

                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            TextField(
                value = password,
                onValueChange = { password = it },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(6.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF56A4F5),
                    unfocusedContainerColor = Color(0xFFB3D9FF),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),
                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Password",
                            fontFamily = FontFamily(Font(R.font.pokemon))
                        )
                    }

                }
            )
            TextField(
                value = password2,
                onValueChange = { password2 = it },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(6.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF56A4F5),
                    unfocusedContainerColor = Color(0xFFB3D9FF),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),
                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Confirm Password",
                            fontFamily = FontFamily(Font(R.font.pokemon))
                        )
                    }

                }
            )
            if (password2.isNotEmpty() && !passwordsMatch) {
                Text(
                    text = "Las contraseñas no coinciden",
                    fontSize = 15.sp,
                    fontFamily = FontFamily(Font(R.font.pokemon)),
                    color = Color.Red
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        username = ""
                        password = ""
                        age = 180
                        passwordVisible = false
                    },
                    modifier = Modifier.border(
                        width = 5.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(30.dp)
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                ) {
                    Text("Limpiar")
                }
                Spacer(modifier = Modifier.width(10.dp))
                val buttonEnabled = username.isNotBlank() && password.isNotBlank()
                Button(
                    onClick = {
                    },
                    modifier = Modifier.border(
                        width = 5.dp,
                        color = Color.Black.copy(alpha = if (buttonEnabled) 1f else 0.2f),
                        shape = RoundedCornerShape(30.dp)

                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                        disabledContainerColor = Color(0xFF969696).copy(alpha = 0.8f),
                        disabledContentColor = Color.Black.copy(alpha = 0.25f)
                    ),
                    enabled = buttonEnabled
                ) {
                    Text("Aceptar")
                }

            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("register") {
                            inclusive = true
                        }
                    }

                },
                modifier = Modifier
                    .border(
                        width = 5.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(30.dp)
                    ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),

                ) {
                Text("Inicia Sesion")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    FinalAppProyectTheme {
        RegisterScreen(
            navController = rememberNavController()
        )
    }
}