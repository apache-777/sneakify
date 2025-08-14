package com.example.sneakify.screen

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sneakify.Navigation.NavigationItem
import com.example.sneakify.R
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SignInSignUpScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isSignIn by remember { mutableStateOf(true) }
    val auth = FirebaseAuth.getInstance()
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.splash),
                contentDescription = "App Logo",
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (isSignIn) {
                            FirebaseAuth
                                .getInstance()
                                .signInWithEmailAndPassword(email, password)
                                .addOnCompleteListener{ task ->
                                    if (task.isSuccessful) {
                                        navController.navigate(NavigationItem.PRODUCT)
                                    } else {
                                        Toast.makeText(
                                            context,
                                            "Login Failed: ${task.exception?.message}",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                    } else {
                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener{ task ->
                                if (task.isSuccessful) {
                                    navController.navigate(NavigationItem.PRODUCT)
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Sign Up Failed: ${task.exception?.message}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = if (isSignIn) "Sign In" else "Sign Up")
            }
            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = { isSignIn = !isSignIn }
            ) {
                Text(text = if (isSignIn) "Don't have an account? Sign Up" else "Already have an account? Sign In")
            }
        }
    }
}