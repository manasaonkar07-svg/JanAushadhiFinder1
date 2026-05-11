package com.example.janaushadhifinder

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.speech.RecognizerIntent

import com.google.android.libraries.places.api.Places

//import android.net.Uri

import androidx.activity.compose.rememberLauncherForActivityResult

//import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts

import androidx.annotation.RequiresApi

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

import androidx.navigation.NavType

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import androidx.navigation.navArgument

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

import androidx.compose.foundation.lazy.LazyRow

import android.net.Uri
import coil.compose.AsyncImage

import androidx.activity.compose.rememberLauncherForActivityResult

//import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        requestPermissions(

            arrayOf(

                Manifest.permission.ACCESS_FINE_LOCATION,

                Manifest.permission.ACCESS_COARSE_LOCATION,

                Manifest.permission.RECORD_AUDIO

            ),

            100
        )

        if (Build.VERSION.SDK_INT >= 33) {

            requestPermissions(

                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ),

                101
            )
        }

        Places.initialize(

            applicationContext,

            "AIzaSyCZYriMwFKD8hE1dTaLcfNaPIfcMq0MyiU"
        )

        setContent {


            MaterialTheme(

                colorScheme = if (
                    ThemeManager.isDarkMode
                ) {

                    darkColorScheme()

                } else {

                    lightColorScheme()
                }

            ) {

                AppNavigation()
            }
        }
    }
}

data class Medicine(

    val id: String = "",

    val name: String = "",

    val category: String = "",

    val price: String = "",

    val stock: String = "",

    val usage: String = "",

    val manufacturer: String = "",

    val availability: String = "",
    val expiry: String = "",


    val image: Int = R.drawable.tablet ,
    val imageUrl: String = "",
)
data class Order(

    val medicines: List<String> = emptyList(),

    val total: Int = 0,

    val date: String = ""
)

@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    NavHost(


        navController = navController,

        startDestination = "home"
    ) {

        composable("home") {

            HomeScreen(navController)
        }

        composable("barcode") {

            BarcodeScannerScreen()
        }
        composable("add_medicine") {

            AddMedicineScreen()
            var imageUrl by remember {

                mutableStateOf("")
            }
        }
        composable("profile") {

            ProfileScreen()
        }

        composable("map") {

            MapScreen()
        }
        composable("cart") {

            CartScreen(navController)
        }

        composable("orders") {

            OrderHistoryScreen()
        }

        composable("payment_success") {

            PaymentSuccessScreen()

        }
        composable("prescription") {

            PrescriptionScreen()



            @Composable
            fun AddMedicineScreen() {

                val db =
                    FirebaseFirestore.getInstance()

                var name by remember {
                    mutableStateOf("")
                }
                var imageUrl by remember {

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

                var expiry by remember {
                    mutableStateOf("")
                }

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                OutlinedTextField(

                    value = imageUrl,

                    onValueChange = {
                        imageUrl = it
                    },

                    label = {
                        Text("Image URL")
                    },

                    modifier = Modifier.fillMaxWidth()
                )

                Column(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    Text(

                        text = "Add Medicine",

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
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
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = expiry,

                        onValueChange = {
                            expiry = it
                        },

                        label = {
                            Text("Expiry")
                        },

                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    Button(

                        onClick = {

                            val medicine =
                                hashMapOf(

                                    "name" to name,

                                    "category" to category,

                                    "price" to price,

                                    "stock" to stock,

                                    "usage" to usage,

                                    "manufacturer" to manufacturer,

                                    "availability" to availability,

                                    "imageUrl" to imageUrl,

                                    "expiry" to expiry
                                )

                            db.collection("medicines")
                                .add(medicine)

                            name = ""
                            category = ""
                            price = ""
                            stock = ""
                            usage = ""
                            manufacturer = ""
                            availability = ""
                            expiry = ""
                        },

                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text("Add Medicine")
                    }
                }
            }


        }

        composable(

            "details/{name}/{category}/{price}/{stock}/{usage}/{manufacturer}/{availability}",

            arguments = listOf(

                navArgument("name") {
                    type = NavType.StringType
                },

                navArgument("category") {
                    type = NavType.StringType
                },

                navArgument("price") {
                    type = NavType.StringType
                },

                navArgument("stock") {
                    type = NavType.StringType
                },

                navArgument("usage") {
                    type = NavType.StringType
                },

                navArgument("manufacturer") {
                    type = NavType.StringType
                },

                navArgument("availability") {
                    type = NavType.StringType
                }
            )
        ) {

                backStackEntry ->

            DetailsScreen(

                name =
                    backStackEntry.arguments
                        ?.getString("name") ?: "",

                category =
                    backStackEntry.arguments
                        ?.getString("category") ?: "",

                price =
                    backStackEntry.arguments
                        ?.getString("price") ?: "",

                stock =
                    backStackEntry.arguments
                        ?.getString("stock") ?: "",

                usage =
                    backStackEntry.arguments
                        ?.getString("usage") ?: "",

                manufacturer =
                    backStackEntry.arguments
                        ?.getString("manufacturer") ?: "",

                availability =
                    backStackEntry.arguments
                        ?.getString("availability") ?: "",

            )
        }
    }
}

@Composable
fun AddMedicineScreen() {

}
@Composable
fun BarcodeScannerScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {

        Text(

            text = "Barcode Scanner",

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(

            text =
                "Barcode scanning setup completed.",

            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = { }
        ) {

            Text("Start Scanning")
        }
    }
}
@Composable
fun HomeScreen(
    navController:
    androidx.navigation.NavHostController
) {

    var search by remember {

        mutableStateOf("")
    }
    val categories = listOf(

        "All",

        "Fever",

        "Allergy",

        "Diabetes",

        "Supplements",

        "Acidity",

        "Hydration"
    )

    var selectedCategory by remember {

        mutableStateOf("All")
    }

    val sortOptions = listOf(

        "Default",

        "Price Low to High",

        "Price High to Low",

        "Name A-Z",

        "Stock High"
    )

    var selectedSort by remember {

        mutableStateOf("Default")
    }

    val voiceLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts
                    .StartActivityForResult()

        ) { result ->

            if (
                result.resultCode
                == Activity.RESULT_OK
            ) {

                val matches =
                    result.data
                        ?.getStringArrayListExtra(
                            RecognizerIntent
                                .EXTRA_RESULTS
                        )

                if (!matches.isNullOrEmpty()) {

                    search = matches[0]
                }
            }
        }

    var medicines by remember {

        mutableStateOf(listOf<Medicine>())
    }

    var isLoading by remember {

        mutableStateOf(true)
    }

    var imageUrl by remember {

        mutableStateOf("")
    }

    val db = FirebaseFirestore.getInstance()

    LaunchedEffect(Unit) {

        db.collection("medicines")

            .addSnapshotListener { snapshots, e ->

                if (e != null) {

                    return@addSnapshotListener
                }

                if (snapshots != null) {

                    val medicineList =
                        mutableListOf<Medicine>()

                    for (document in snapshots.documents) {

                        val medicine = Medicine(

                            id = document.id,

                            name =
                                document.getString("name")
                                    ?: "",

                            category =
                                document.getString("category")
                                    ?: "",

                            price =
                                document.getString("price")
                                    ?: "",

                            stock =
                                document.getString("stock")
                                    ?: "",

                            usage =
                                document.getString("usage")
                                    ?: "",

                            manufacturer =
                                document.getString("manufacturer")
                                    ?: "",

                            availability =
                                document.getString("availability")
                                    ?: "",
                            expiry =
                                document.getString("expiry")
                                    ?: "",
                            imageUrl =
                                document.getString("imageUrl")
                                    ?: "",

                            image = R.drawable.tablet
                        )

                        medicineList.add(medicine)
                    }

                    medicines = medicineList

                    isLoading = false
                }
            }
    }

    val filteredList = medicines.filter {

        val matchesSearch =

            it.name.contains(
                search,
                ignoreCase = true
            )

        val matchesCategory =

            selectedCategory == "All" ||

                    it.category == selectedCategory

        matchesSearch && matchesCategory

    }.let { list ->

        when (selectedSort) {

            "Price Low to High" -> {

                list.sortedBy {

                    it.price
                        .replace("₹", "")
                        .toIntOrNull() ?: 0
                }
            }

            "Price High to Low" -> {

                list.sortedByDescending {

                    it.price
                        .replace("₹", "")
                        .toIntOrNull() ?: 0
                }
            }

            "Name A-Z" -> {

                list.sortedBy {
                    it.name
                }
            }

            "Stock High" -> {

                list.sortedByDescending {

                    it.stock.toIntOrNull() ?: 0
                }
            }

            else -> list
        }
    }

    var expanded by remember {

        mutableStateOf(false)
    }

    Box(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        OutlinedButton(

            onClick = {

                expanded = true
            }

        ) {

            Text(selectedSort)
        }

        DropdownMenu(

            expanded = expanded,

            onDismissRequest = {

                expanded = false
            }
        ) {

            sortOptions.forEach { option ->

                DropdownMenuItem(

                    text = {

                        Text(option)
                    },

                    onClick = {

                        selectedSort = option

                        expanded = false
                    }
                )
            }
        }
    }

    Scaffold(

        bottomBar = {

            NavigationBar {
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate("barcode")
                    },

                    icon = {

                        Icon(
                            Icons.Default.Search,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Scan")
                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "add_medicine"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Add")
                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate(
                            "prescription"
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Prescription")
                    }
                )
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate("profile")
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Profile")
                    }
                )
                NavigationBarItem(

                    selected = false,

                    onClick = {

                        ThemeManager.toggleTheme()
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Theme")
                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate("orders")
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Orders")
                    }
                )

                NavigationBarItem(

                    selected = true,

                    onClick = {},

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        navController.navigate("cart")
                    },

                    icon = {

                        BadgedBox(

                            badge = {

                                if (
                                    CartManager.cartItems.isNotEmpty()
                                ) {

                                    Badge {

                                        Text(

                                            text =
                                                CartManager
                                                    .cartItems
                                                    .size
                                                    .toString()
                                        )
                                    }
                                }
                            }

                        ) {

                            Icon(
                                Icons.Default.Search,
                                contentDescription = null
                            )
                        }
                    }

//                    label = {
//                        Text("Cart")
//                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        FirebaseAuth
                            .getInstance()
                            .signOut()

                        val context =
                            navController.context

                        context.startActivity(

                            Intent(
                                context,
                                LoginActivity::class.java
                            )
                        )
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Logout")
                    }
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF5F7FA))
        ) {

            if (isLoading) {

                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = Color(0xFF0B5D1E)
                    )
                }

                return@Column
            }

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .background(

                        brush = Brush.verticalGradient(

                            colors = listOf(

                                Color(0xFF0B5D1E),

                                Color(0xFF1B8A3D)
                            )
                        )
                    )
            ) {

                Column(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {

                    Text(

                        text = "Welcome, User 👋",

                        color = Color.White,

                        fontSize = 30.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "Find affordable medicines near you",

                        color = Color.White,

                        fontSize = 16.sp
                    )


                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )

                    OutlinedTextField(

                        value = search,

                        onValueChange = {
                            search = it
                        },

                        leadingIcon = {

                            Icon(
                                Icons.Default.Search,
                                contentDescription = null
                            )
                        },

                        trailingIcon = {

                            IconButton(

                                onClick = {

                                    val intent = Intent(

                                        RecognizerIntent
                                            .ACTION_RECOGNIZE_SPEECH
                                    )

                                    intent.putExtra(

                                        RecognizerIntent
                                            .EXTRA_LANGUAGE_MODEL,

                                        RecognizerIntent
                                            .LANGUAGE_MODEL_FREE_FORM
                                    )

                                    voiceLauncher.launch(intent)
                                }
                            ) {

                                Icon(
                                    Icons.Default.Mic,
                                    contentDescription = null
                                )
                            }
                        },

                        placeholder = {
                            Text("Search medicines")
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(16.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedContainerColor =
                                    Color.White,

                                unfocusedContainerColor =
                                    Color.White
                            )
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            LazyRow(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
            ) {

                items(categories) { category ->

                    FilterChip(

                        selected =
                            selectedCategory == category,

                        onClick = {

                            selectedCategory = category
                        },

                        label = {

                            Text(category)
                        },

                        modifier = Modifier.padding(4.dp)
                    )
                }
            }

            Text(

                text = "Available Medicines",

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                modifier = Modifier.padding(16.dp)
            )

            LazyColumn {

                items(filteredList) { medicine ->

                    MedicineCard(

                        medicine = medicine,

                        onClick = {

                            navController.navigate(

                                "details/" +
                                        medicine.name +
                                        "/" +
                                        medicine.category +
                                        "/" +
                                        medicine.price +
                                        "/" +
                                        medicine.stock +
                                        "/" +
                                        medicine.usage +
                                        "/" +
                                        medicine.manufacturer +
                                        "/" +
                                        medicine.availability
                            )
                        },

                        onDelete = {

                            db.collection("medicines")

                                .document(medicine.id)

                                .delete()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MedicineCard(
    medicine: Medicine,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Box(

                modifier = Modifier
                    .size(70.dp)
                    .background(

                        Color(0xFFE8F5E9),

                        RoundedCornerShape(16.dp)
                    ),

                contentAlignment = Alignment.Center
            ) {

                AsyncImage(

                    model = medicine.imageUrl,

                    contentDescription = null,

                    modifier = Modifier
                        .size(90.dp)
                )
            }

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(

                    text = medicine.name,

                    fontSize = 20.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(

                    text = medicine.category,

                    color = Color.Gray
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                val stockCount =
                    medicine.stock.toIntOrNull() ?: 0

                Text(

                    text = "Stock: ${medicine.stock}",

                    color = if (
                        stockCount < 10
                    ) {

                        Color.Red

                    } else {

                        Color(0xFF0B5D1E)
                    }
                )
                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(

                    text =
                        "Expiry: ${medicine.expiry}",

                    color = Color.Gray
                )

                if (

                    medicine.expiry.contains("2025")
                ) {

                    Text(

                        text = "⚠ Expiring Soon",

                        color = Color.Red,

                        fontWeight = FontWeight.Bold
                    )
                }

                if (stockCount < 10) {

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(

                        text = "⚠ Low Stock",

                        color = Color.Red,

                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column {

                Text(

                    text = medicine.price,

                    color = Color(0xFF0B5D1E),

                    fontWeight = FontWeight.Bold,

                    fontSize = 18.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Button(

                    onClick = {

                        FirebaseFirestore
                            .getInstance()

                            .collection("medicines")

                            .document(medicine.id)

                            .delete()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )

                ) {

                    Text("Delete")
                }
            }
        }
    }
}

@SuppressLint("MissingPermission")

@Composable
fun MapScreen() {

    val currentLocation =
        LatLng(12.9716, 77.5946)

    val stores = listOf(

        LatLng(12.9719, 77.5937),

        LatLng(12.9750, 77.5990),

        LatLng(12.9690, 77.5800),

        LatLng(12.9820, 77.6100)
    )

    val cameraPositionState =
        rememberCameraPositionState {

            position =
                CameraPosition.fromLatLngZoom(
                    currentLocation,
                    11f
                )
        }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Text(

            text = "Nearby Jan Aushadhi Stores",

            fontSize = 24.sp,

            fontWeight = FontWeight.Bold,

            modifier = Modifier.padding(16.dp)
        )

        GoogleMap(

            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp),

            cameraPositionState =
                cameraPositionState,

            properties = MapProperties(
                isMyLocationEnabled = false
            )

        ) {

            Marker(

                state = MarkerState(
                    position = currentLocation
                ),

                title = "Main Store"
            )

            stores.forEachIndexed { index, store ->

                Marker(

                    state = MarkerState(
                        position = store
                    ),

                    title =
                        "Jan Aushadhi Store ${index + 1}"
                )
            }
        }

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(

                    text = "Nearest Jan Aushadhi Store",

                    fontSize = 20.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Koramangala, Bangalore"
                )

                Text(
                    text = "Open • 8 AM - 10 PM"
                )
            }
        }
    }
}

@Composable
fun DetailsScreen(
    name: String,
    category: String,
    price: String,
    stock: String,
    usage: String,
    manufacturer: String,
    availability: String
) {

    val context = LocalContext.current

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(24.dp)
    ) {

        Text(

            text = name,

            fontSize = 32.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Category: $category",
            fontSize = 20.sp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(

            text = "Price: $price",

            fontSize = 20.sp,

            color = Color(0xFF0B5D1E),

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Stock: $stock",
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Usage: $usage",
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Manufacturer: $manufacturer",
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Availability: $availability",
            fontSize = 18.sp,
            color = Color(0xFF0B5D1E)
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(

            onClick = {

                CartManager.addToCart(

                    Medicine(

                        name = name,

                        category = category,

                        price = price,

                        stock = stock,

                        usage = usage,

                        manufacturer = manufacturer,

                        availability = availability
                    )
                )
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
                text = "Add To Cart"
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedButton(

            onClick = {

                if (Build.VERSION.SDK_INT >= 26) {

                    showMedicineNotification(
                        context,
                        name
                    )
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {

            Text(
                text = "Set Reminder",
                fontSize = 18.sp
            )
        }
    }
}

object CartManager {

    val cartItems =
        mutableStateListOf<Medicine>()

    fun addToCart(
        medicine: Medicine
    ) {

        cartItems.add(medicine)
    }

    fun removeFromCart(
        medicine: Medicine
    ) {

        cartItems.remove(medicine)
    }

    fun getTotalPrice(): Int {

        var total = 0

        cartItems.forEach {

            val price =
                it.price
                    .replace("₹", "")
                    .toIntOrNull() ?: 0

            total += price
        }

        return total
    }
}


object OrderManager {

    val orders =
        mutableStateListOf<Order>()

    fun placeOrder() {

        val medicineNames =

            CartManager.cartItems.map {
                it.name
            }

        val total =

            CartManager.getTotalPrice()

        val date =

            java.text.SimpleDateFormat(

                "dd MMM yyyy",

                java.util.Locale.getDefault()

            ).format(java.util.Date())

        orders.add(

            Order(

                medicines = medicineNames,

                total = total,

                date = date
            )
        )

        CartManager.cartItems.clear()
    }
}
object ThemeManager {

    var isDarkMode by mutableStateOf(false)

    fun toggleTheme() {

        isDarkMode = !isDarkMode
    }
}


@Composable
fun CartScreen(
    navController:
    androidx.navigation.NavHostController
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(

            text = "My Cart",

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (CartManager.cartItems.isEmpty()) {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center
            ) {

                Text(

                    text = "Your cart is empty",

                    fontSize = 22.sp,

                    color = Color.Gray
                )
            }

            return@Column
        }

        LazyColumn {

            items(CartManager.cartItems) { medicine ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    shape =
                        RoundedCornerShape(16.dp)
                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(

                                text = medicine.name,

                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = medicine.price
                            )
                        }

                        Button(

                            onClick = {

                                OrderManager.placeOrder()

                                navController.navigate(
                                    "payment_success"
                                )
                            }


                        ) {

                            Text("Remove")
                        }
                    }
                }
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(

            text =
                "Total: ₹${CartManager.getTotalPrice()}",

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(

            onClick = { },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape =
                RoundedCornerShape(16.dp)

        ) {

            Text(

                text = "Proceed To Checkout",

                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun OrderHistoryScreen() {
    @Composable
    fun ProfileScreen() {

        @Composable
        fun PrescriptionScreen() {

            var imageUri by remember {

                mutableStateOf<Uri?>(null)
            }

            val launcher =
                rememberLauncherForActivityResult(

                    contract =
                        ActivityResultContracts.GetContent()

                ) { uri ->

                    imageUri = uri
                }

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Spacer(
                    modifier = Modifier.height(40.dp)
                )

                Text(

                    text = "Upload Prescription",

                    fontSize = 28.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Button(

                    onClick = {

                        launcher.launch("image/*")
                    }

                ) {

                    Text("Choose Prescription")
                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                if (imageUri != null) {

                    Text(

                        text = "Prescription Selected",

                        color = Color(0xFF0B5D1E),

                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        val user =
            FirebaseAuth
                .getInstance()
                .currentUser

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(40.dp)
            )

            Icon(

                imageVector =
                    Icons.Default.Person,

                contentDescription = null,

                modifier = Modifier.size(120.dp),

                tint = Color(0xFF0B5D1E)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(

                text =
                    user?.email ?: "Guest User",

                fontSize = 24.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Card(

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(

                        text =
                            "Total Orders: ${
                                OrderManager.orders.size
                            }",

                        fontSize = 20.sp
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(

                        text =
                            "Cart Items: ${
                                CartManager.cartItems.size
                            }",

                        fontSize = 20.sp
                    )
                }
            }
        }
    }
    @Composable
    fun PaymentSuccessScreen() {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {

            Icon(

                imageVector =
                    Icons.Default.Home,

                contentDescription = null,

                modifier = Modifier.size(120.dp),

                tint = Color(0xFF0B5D1E)
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Text(

                text = "Payment Successful",

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF0B5D1E)
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(

                text =
                    "Your medicines will be delivered soon.",

                fontSize = 18.sp
            )
        }
    }

    @Composable
    fun PrescriptionScreen() {

        var imageUri by remember {

            mutableStateOf<Uri?>(null)
        }

        val launcher =
            rememberLauncherForActivityResult(

                contract =
                    ActivityResultContracts.GetContent()

            ) { uri ->

                imageUri = uri
            }

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(40.dp)
            )

            Text(

                text = "Upload Prescription",

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Button(

                onClick = {

                    launcher.launch("image/*")
                }

            ) {

                Text("Choose Prescription")
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            if (imageUri != null) {

                Text(

                    text = "Prescription Selected",

                    color = Color(0xFF0B5D1E),

                    fontWeight = FontWeight.Bold
                )
            }
        }
    }


    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(

            text = "Order History",

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (OrderManager.orders.isEmpty()) {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center
            ) {

                Text(

                    text = "No orders yet",

                    fontSize = 22.sp,

                    color = Color.Gray
                )
            }

            return@Column
        }

        LazyColumn {

            items(OrderManager.orders) { order ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    shape =
                        RoundedCornerShape(16.dp)
                ) {

                    Column(

                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(

                            text =
                                "Medicines: ${
                                    order.medicines.joinToString()
                                }",

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = "Total: ₹${order.total}"
                        )

                        Text(
                            text = "Date: ${order.date}"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {

    val user =
        FirebaseAuth
            .getInstance()
            .currentUser

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        Icon(

            imageVector =
                Icons.Default.Person,

            contentDescription = null,

            modifier = Modifier.size(120.dp),

            tint = Color(0xFF0B5D1E)
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(

            text =
                user?.email ?: "Guest User",

            fontSize = 24.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        Card(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(

                    text =
                        "Total Orders: ${
                            OrderManager.orders.size
                        }",

                    fontSize = 20.sp
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(

                    text =
                        "Cart Items: ${
                            CartManager.cartItems.size
                        }",

                    fontSize = 20.sp
                )
            }
        }
    }
}
@Composable
fun PaymentSuccessScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {

        Icon(

            imageVector =
                Icons.Default.Home,

            contentDescription = null,

            modifier = Modifier.size(120.dp),

            tint = Color(0xFF0B5D1E)
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(

            text = "Payment Successful",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFF0B5D1E)
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(

            text =
                "Your medicines will be delivered soon.",

            fontSize = 18.sp
        )
    }
}
@RequiresApi(26)

fun showMedicineNotification(
    context: Context,
    medicineName: String
) {

    val channelId =
        "medicine_reminder"

    val notificationManager =
        context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

    val channel = NotificationChannel(

        channelId,

        "Medicine Reminder",

        NotificationManager
            .IMPORTANCE_HIGH
    )

    notificationManager
        .createNotificationChannel(channel)

    val builder =
        NotificationCompat.Builder(
            context,
            channelId
        )

            .setSmallIcon(
                android.R.drawable.ic_dialog_info
            )

            .setContentTitle(
                "Medicine Reminder"
            )

            .setContentText(
                "Time to take $medicineName"
            )

            .setPriority(
                NotificationCompat
                    .PRIORITY_HIGH
            )

    if (

        Build.VERSION.SDK_INT < 33 ||

        androidx.core.content.ContextCompat
            .checkSelfPermission(

                context,

                Manifest.permission.POST_NOTIFICATIONS

            ) == android.content.pm
            .PackageManager.PERMISSION_GRANTED
    ) {

        NotificationManagerCompat
            .from(context)

            .notify(

                medicineName.hashCode(),

                builder.build()
            )
    }
}
@Composable
fun PrescriptionScreen() {

    var imageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    val launcher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) { uri ->

            imageUri = uri
        }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        Text(

            text = "Upload Prescription",

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(

            onClick = {

                launcher.launch("image/*")
            }

        ) {

            Text("Choose Prescription")
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        if (imageUri != null) {

            Text(

                text = "Prescription Selected",

                color = Color(0xFF0B5D1E),

                fontWeight = FontWeight.Bold
            )
        }
    }
}
