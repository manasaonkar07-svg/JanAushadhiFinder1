package com.example.janaushadhifinder

import android.os.Bundle
import android.widget.Toast

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.google.firebase.firestore.FirebaseFirestore

class AdminActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            AdminScreen()
        }
    }
}

@Composable
fun AdminScreen() {

    val db = FirebaseFirestore.getInstance()

    var name by remember {
        mutableStateOf("")
    }

    var category by remember {
        mutableStateOf("")
    }

    var price by remember {
        mutableStateOf("")
    }

    var stock by remember {
        mutableStateOf("")
    }

    var usage by remember {
        mutableStateOf("")
    }

    var manufacturer by remember {
        mutableStateOf("")
    }

    var availability by remember {
        mutableStateOf("")
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(
                rememberScrollState()
            )
    ) {

        Text(

            text = "Admin Panel",

            style =
                MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        OutlinedTextField(

            value = name,

            onValueChange = {
                name = it
            },

            label = {
                Text("Medicine Name")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = category,

            onValueChange = {
                category = it
            },

            label = {
                Text("Category")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = price,

            onValueChange = {
                price = it
            },

            label = {
                Text("Price")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = stock,

            onValueChange = {
                stock = it
            },

            label = {
                Text("Stock")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = usage,

            onValueChange = {
                usage = it
            },

            label = {
                Text("Usage")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = manufacturer,

            onValueChange = {
                manufacturer = it
            },

            label = {
                Text("Manufacturer")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(

            value = availability,

            onValueChange = {
                availability = it
            },

            label = {
                Text("Availability")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(

            onClick = {

                val medicine = hashMapOf(

                    "name" to name,

                    "category" to category,

                    "price" to price,

                    "stock" to stock,

                    "usage" to usage,

                    "manufacturer" to manufacturer,

                    "availability" to availability
                )

                db.collection("medicines")

                    .add(medicine)

                    .addOnSuccessListener {

                        name = ""
                        category = ""
                        price = ""
                        stock = ""
                        usage = ""
                        manufacturer = ""
                        availability = ""
                    }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Add Medicine")
        }
    }
}