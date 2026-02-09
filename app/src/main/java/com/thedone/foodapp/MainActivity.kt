package com.thedone.foodapp

import android.annotation.SuppressLint
import android.app.Activity
import android.inputmethodservice.Keyboard.Row
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.thedone.foodapp.ui.theme.FoodAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        name = "Android", modifier = Modifier.padding(innerPadding),
                        navController = rememberNavController()
                    )
                    SayfaGecisleri()
                }
            }
        }
    }
}


@Composable
fun SayfaGecisleri() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "anasayfa"
    ) {
        composable("anasayfa") {
            HomeScreen("Anasayfa", navController = navController)
        }
        composable(
            "detaysayfa/{yemek}",
            arguments = listOf(navArgument("yemek") { type = NavType.StringType })
        ) {
            //json -> nesne dönüşümü
            val json = it.arguments?.getString("yemek")

            val yemek = Gson().fromJson(json, Yemekler::class.java)

            DetaySayfa(yemek = yemek)

        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    name: String, modifier: Modifier = Modifier,
    navController: NavController,
) {
    val yemeklerListesi = remember { mutableStateListOf<Yemekler>() }

    // sayfa açıldığı anda
    LaunchedEffect(key1 = true) {
        val y1 = Yemekler(1, "Köfte", "kofte", 15)
        val y2 = Yemekler(2, "Ayran", "ayran", 2)
        val y3 = Yemekler(3, "Fanta", "fanta", 3)
        val y4 = Yemekler(4, "Makarna", "makarna", 14)
        val y5 = Yemekler(5, "Kadayıf", "kadayif", 8)
        val y6 = Yemekler(6, "Baklava", "baklava", 15)

        yemeklerListesi.add(y1)
        yemeklerListesi.add(y2)
        yemeklerListesi.add(y3)
        yemeklerListesi.add(y4)
        yemeklerListesi.add(y5)
        yemeklerListesi.add(y6)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Yemekler")
                },
            )
        },
        content = {
            LazyColumn {
                items(
                    count = yemeklerListesi.count(),
                    itemContent = {
                        val yemek = yemeklerListesi[it]
                        Card(
                            modifier = Modifier
                                .padding(5.dp)
                                .fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.clickable {
                                //tıkladığımızda
                                val yemekJson = Gson().toJson(yemek)
                                navController.navigate("detaysayfa/${yemekJson}")
                            }) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(all = 10.dp)
                                        .fillMaxWidth()
                                ) {
                                    val activity = (LocalContext.current as Activity)
                                    Image(
                                        contentDescription = "",
                                        bitmap = ImageBitmap.imageResource(
                                            id = activity.resources.getIdentifier(
                                                yemek.yemek_resim_adi,
                                                "drawable",
                                                activity.packageName
                                            )
                                        ), modifier = Modifier.size(100.dp)
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(
                                            verticalArrangement = Arrangement.SpaceEvenly,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(text = yemek.yemek_adi, fontSize = 20.sp)
                                            Spacer(modifier = Modifier.size(10.dp))
                                            Text(
                                                text = "${yemek.yemek_fiyat} ₺",
                                                color = Color.Blue
                                            )
                                        }

                                        Icon(
                                            painter = painterResource(id = R.drawable.arrow_resim),
                                            contentDescription = ""
                                        )
                                    }

                                }
                            }
                        }
                    })
            }
        },

        )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FoodAppTheme {
        HomeScreen("Android", navController = rememberNavController())
    }
}

