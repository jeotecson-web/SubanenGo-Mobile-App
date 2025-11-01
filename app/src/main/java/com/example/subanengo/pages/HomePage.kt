package com.example.subanengo.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.subanengo.AuthState
import com.example.subanengo.AuthViewModel
import androidx.compose.material3.IconButton
import androidx.compose.ui.res.painterResource
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.subanengo.R


@Composable
fun HomePage(modifier: Modifier = Modifier, navController: NavController, authViewModel: AuthViewModel) {

    val authState = authViewModel.authState.observeAsState()
    val navigator = LocalNavigator.currentOrThrow

    LaunchedEffect(authState.value) {
        when (authState.value){
            is AuthState.Unauthenticated -> navController.navigate("login")
            else -> Unit
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        //horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello \uD83D\uDC4B",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Left)

        Spacer(modifier = Modifier.height(5.dp))

        Text(text = "Let's Learn!",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Left)

        Spacer(modifier = Modifier.height(5.dp))

        Text(text = "Let's pick up right where we left off",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Left)

        Spacer(modifier = Modifier.height(5.dp))

        IconButton(onClick = {
            //navigator?.push(Basics())
        }) {
            Image(
                painter = painterResource(id = R.drawable.basics),
                contentDescription = "Basics Image"
            )
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(text = "Basics")

        Spacer(modifier = Modifier.height(5.dp))

        IconButton(onClick = {

        }) {
            Image(
                painter = painterResource(id = R.drawable.greetings),
                contentDescription = "Greetings Image"
            )
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(text = "Greetings")

        //Activate this button for signout
        TextButton(onClick = {
            authViewModel.signout()
        }) {
            Text(text = "Sign Out")
        }
    }
}



