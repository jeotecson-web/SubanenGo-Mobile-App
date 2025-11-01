package com.example.subanengo.pages

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.SemiBold
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.subanengo.AuthState
import com.example.subanengo.AuthViewModel
import com.example.subanengo.R
import com.example.subanengo.ui.theme.interFontFamily


@SuppressLint("ResourceAsColor")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginPage(modifier: Modifier = Modifier, navController: NavController, authViewModel: AuthViewModel) {

    var email by remember{
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }

    val authState = authViewModel.authState.observeAsState()
    val context = LocalContext.current

    val grayHex = "#D9D9D9"

    LaunchedEffect(authState.value) {
        when (authState.value) {
            is com.example.subanengo.AuthState.Authenticated -> navController.navigate("home")
            is com.example.subanengo.AuthState.Error -> Toast.makeText (context, (authState.value as com.example.subanengo.AuthState.Error).message, Toast.LENGTH_SHORT).show()
            else -> Unit
        }
    }

    Column (modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {

        Image(painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.aspectRatio(3f))

        Spacer(modifier = Modifier.height(50.dp))

        OutlinedTextField(
            value = email,
            modifier = Modifier.fillMaxWidth(0.7f).height(50.dp),
            shape = RoundedCornerShape(100.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                containerColor = Color(android.graphics.Color.parseColor(grayHex)),
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.Gray
            ),
            onValueChange = {
                email = it
            },
            placeholder = { Text("Email", fontFamily = interFontFamily, fontWeight = FontWeight.SemiBold, color = Color.Black)
            })

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = password,
            modifier = Modifier.fillMaxWidth(0.7f).height(50.dp),
            shape = RoundedCornerShape(100.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                containerColor = Color(android.graphics.Color.parseColor(grayHex)),
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.Gray
            ),
            onValueChange = {
                password = it
            },
            placeholder = { Text("Password",
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black)
            })


        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = {
                authViewModel.login(email, password)
            },
            enabled = authState.value != AuthState.Loading,
            modifier = Modifier.fillMaxWidth(0.5f).height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF741212))
        ) {
            Text(text = "Login",
                fontSize = 14.sp,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(5.dp))

        TextButton(onClick = {
            navController.navigate("signup")
        }){
            Text(text = "No account? Sign Up",
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black,
                fontSize = 14.sp)
        }
    }
}