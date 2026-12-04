package com.yunichop.camaguey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF14243A)
private val Gold = Color(0xFFF2B84B)
private val Cream = Color(0xFFFFFBF3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ShopCamagueyApp() }
    }
}

data class ShopItem(val title: String, val category: String, val price: String, val detail: String)

private val sampleItems = listOf(
    ShopItem("Bicicleta urbana", "Deportes", "Consultar precio", "Anuncio de demostración"),
    ShopItem("Teléfono móvil", "Electrónica", "Consultar precio", "Anuncio de demostración"),
    ShopItem("Mueble para sala", "Hogar", "Consultar precio", "Anuncio de demostración"),
    ShopItem("Servicio de reparación", "Servicios", "Consultar precio", "Anuncio de demostración")
)

@Composable
fun ShopCamagueyApp() {
    var selectedTab by remember { mutableStateOf(0) }
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy,
            secondary = Gold,
            background = Cream,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                        label = { Text("Inicio") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.Category, contentDescription = "Categorías") },
                        label = { Text("Categorías") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Cuenta") },
                        label = { Text("Cuenta") }
                    )
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(Modifier.padding(padding))
                1 -> CategoriesScreen(Modifier.padding(padding))
                else -> AccountScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text("SHOP CAMAGÜEY", color = Navy, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                Text("Compra, vende y descubre en tu ciudad", color = Color.DarkGray, fontSize = 14.sp)
            }
        }
        item {
            Box(
                modifier = Modifier.fillMaxWidth().height(170.dp)
                    .background(
                        Brush.linearGradient(listOf(Navy, Color(0xFF315879), Gold)),
                        RoundedCornerShape(22.dp)
                    ).padding(20.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Column {
                    Text("ORGULLO CAMAGÜEYANO", color = Gold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Todo lo que buscas,
 cerca de ti.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            Text("Anuncios destacados", color = Navy, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        }
        items(sampleItems) { item -> ProductCard(item) }
    }
}

@Composable
private fun ProductCard(item: ShopItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.category.uppercase(), color = Color(0xFF8A6A2B), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(item.title, color = Navy, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(item.detail, color = Color.Gray, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(item.price, color = Navy, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                TextButton(onClick = {}) { Text("Ver anuncio") }
            }
        }
    }
}

@Composable
private fun CategoriesScreen(modifier: Modifier = Modifier) {
    val categories = listOf("Electrónica", "Hogar", "Ropa y calzado", "Vehículos", "Deportes", "Servicios", "Otros")
    Column(modifier.fillMaxSize().padding(18.dp)) {
        Text("Categorías", color = Navy, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        categories.forEach { category ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Text(category, modifier = Modifier.padding(18.dp), color = Navy, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun AccountScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Navy, modifier = Modifier.size(72.dp))
        Spacer(Modifier.height(12.dp))
        Text("Tu cuenta", color = Navy, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("El registro y el inicio de sesión se incorporarán en la próxima etapa.", color = Color.DarkGray)
    }
}
