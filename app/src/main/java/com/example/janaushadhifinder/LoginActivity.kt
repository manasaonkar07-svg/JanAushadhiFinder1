package com.example.janaushadhifinder

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        val auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }

        setContent {

            MaterialTheme {

                LoginScreen {

                    startActivity(
                        Intent(
                            this,
                            MainActivity::class.java
                        )
                    )

                    finish()
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLogin: () -> Unit
) {

    val context = LocalContext.current

    val auth = FirebaseAuth.getInstance()

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF0B5D1E),
                        Color(0xFF1B8A3D)
                    )
                )
            )
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .align(Alignment.Center),

            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Text(
                    text = "JanAushadhi Finder",

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF0B5D1E)
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text =
                        "Login to continue",

                    color = Color.Gray
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                OutlinedTextField(
                    value = email,

                    onValueChange = {
                        email = it
                    },

                    label = {
                        Text("Email")
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    shape =
                        RoundedCornerShape(16.dp)
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                OutlinedTextField(
                    value = password,

                    onValueChange = {
                        password = it
                    },

                    label = {
                        Text("Password")
                    },

                    visualTransformation =
                        PasswordVisualTransformation(),

                    modifier =
                        Modifier.fillMaxWidth(),

                    shape =
                        RoundedCornerShape(16.dp)
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                if (isLoading) {

                    CircularProgressIndicator(
                        color = Color(0xFF0B5D1E)
                    )

                } else {

                    Button(

                        onClick = {

                            if (
                                email.isNotEmpty()
                                &&
                                password.isNotEmpty()
                            ) {

                                isLoading = true

                                auth
                                    .signInWithEmailAndPassword(
                                        email,
                                        password
                                    )

                                    .addOnCompleteListener { task ->

                                        isLoading = false

                                        if (task.isSuccessful) {

                                            Toast.makeText(

                                                context,

                                                "Login Successful",

                                                Toast.LENGTH_SHORT

                                            ).show()

                                            onLogin()

                                        } else {

                                            Toast.makeText(

                                                context,

                                                "User not found. Please Sign Up",

                                                Toast.LENGTH_LONG

                                            ).show()
                                        }
                                    }

                            } else {

                                Toast.makeText(

                                    context,

                                    "Please fill all fields",

                                    Toast.LENGTH_SHORT

                                ).show()
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),

                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFF0B5D1E)
                            ),

                        shape =
                            RoundedCornerShape(16.dp)
                    ) {

                        Text(
                            text = "LOGIN",

                            fontSize = 18.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    OutlinedButton(

                        onClick = {

                            if (
                                email.isNotEmpty()
                                &&
                                password.isNotEmpty()
                            ) {

                                isLoading = true

                                auth
                                    .createUserWithEmailAndPassword(
                                        email,
                                        password
                                    )

                                    .addOnCompleteListener { task ->

                                        isLoading = false

                                        if (task.isSuccessful) {

                                            Toast.makeText(

                                                context,

                                                "Signup Successful",

                                                Toast.LENGTH_SHORT

                                            ).show()

                                        } else {

                                            Toast.makeText(

                                                context,

                                                task.exception?.message
                                                    ?: "Signup Failed",

                                                Toast.LENGTH_LONG

                                            ).show()
                                        }
                                    }

                            } else {

                                Toast.makeText(

                                    context,

                                    "Please fill all fields",

                                    Toast.LENGTH_SHORT

                                ).show()
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),

                        shape =
                            RoundedCornerShape(16.dp)
                    ) {

                        Text(
                            text = "SIGN UP",

                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}