package com.example.lomake1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.lomake1.ui.theme.LOMAKE1Theme



class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            LOMAKE1Theme() {

// A surface container using the 'background' color from the theme

                Surface(

                    modifier = Modifier.fillMaxSize(),

                    color = MaterialTheme.colorScheme.background

                ) {

                    LoginForm()

                }

            }

        }

    }

}



@Composable

fun LoginForm() {



    var username by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }



    Column(

        modifier = Modifier

            .fillMaxSize()

            .padding(32.dp), // Reunukset komponenttien ympärille [cite: 20]

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center

    ) {



        Text(

            text = "Login",

            fontSize = 30.sp,

            color = MaterialTheme.colorScheme.primary,

            modifier = Modifier.padding(bottom = 32.dp)

        )





        OutlinedTextField(

            value = username,

            onValueChange = { username = it },

            label = { Text("Username") }, // [cite: 11]

            modifier = Modifier.fillMaxWidth(), // Leveyden määritys [cite: 20]

            trailingIcon = { // Ikoni kentän oikeaan laitaan

                Icon(imageVector = Icons.Default.Email, contentDescription = "Email Icon") // [cite: 22]

            },

            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email) // Sähköpostinäppäimistö

        )



        Spacer(modifier = Modifier.height(16.dp))



// Salasana-kenttä

        OutlinedTextField(

            value = password,

            onValueChange = { password = it },

            label = { Text("Password") }, // [cite: 12]

            modifier = Modifier.fillMaxWidth(),

            trailingIcon = {

                Icon(imageVector = Icons.Default.Lock, contentDescription = "Lock Icon") // [cite: 22]

            },



            visualTransformation = PasswordVisualTransformation(),

            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password) // Salasananäppäimistö

        )



        Spacer(modifier = Modifier.height(32.dp))



// Submit-painike

        Button(

            onClick = { /* Ei toiminnallisuutta [cite: 7] */ },

            modifier = Modifier

                .fillMaxWidth()

                .height(50.dp)

        ) {

            Text(text = "Submit")

        }

    }

}