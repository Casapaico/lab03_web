package com.example.BienvenidoAlCurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ExploracionComponentes()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploracionComponentes() {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text("Exploración Componentes") },
                scrollBehavior = scrollBehavior
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") },
                    selected = true,
                    onClick = {}
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
                    label = { Text("Ajustes") },
                    selected = false,
                    onClick = {}
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("¡Botón flotante presionado!")
                }
            }) {
                Icon(Icons.Default.Menu, contentDescription = "Menú")
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            item { EjemploLazyColumn() }
            item { EjemploLazyRow() }
            item { EjemploConstraintLayout() }
            item { EjemploCard() }
            item { EjemploBotones() }
            item { EjemploInputs() }
            item { EjemploSurface() }
            item { EjemploDivider() }
        }
    }
}

// 1. LAZY COLUMN
@Composable
fun EjemploLazyColumn() {
    val items = List(20) { "Item $it" }

    Text("LazyColumn", style = MaterialTheme.typography.headlineSmall)
    LazyColumn(
        modifier = Modifier
            .height(200.dp)
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(items) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .background(Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(8.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 2. LAZY ROW
@Composable
fun EjemploLazyRow() {
    val items = List(10) { "Item $it" }

    Text("LazyRow", style = MaterialTheme.typography.headlineSmall)
    LazyRow(
        modifier = Modifier
            .height(60.dp)
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .padding(8.dp)
                    .background(Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(8.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 3. CONSTRAINT LAYOUT
@Composable
fun EjemploConstraintLayout() {
    Text("ConstraintLayout", style = MaterialTheme.typography.headlineSmall)
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        val (box1, box2, box3) = createRefs()

        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.Red, CircleShape)
                .constrainAs(box1) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }
        )

        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.Green, CircleShape)
                .constrainAs(box2) {
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                }
        )

        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.Blue, CircleShape)
                .constrainAs(box3) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                }
        )
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 4. CARD
@Composable
fun EjemploCard() {
    Text("Card", style = MaterialTheme.typography.headlineSmall)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Título de la tarjeta", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Este es el contenido de la tarjeta. Puede contener texto, imágenes y otros componentes.")
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = {}) {
                Text("Acción")
            }
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 5. BOTONES Y CONTROLES
@Composable
fun EjemploBotones() {
    var checked by remember { mutableStateOf(true) }
    var sliderValue by remember { mutableFloatStateOf(0.5f) }
    var radioOption by remember { mutableStateOf("Option1") }

    Text("Controles", style = MaterialTheme.typography.headlineSmall)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Checkbox
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            Text("Checkbox", modifier = Modifier.padding(start = 8.dp))
        }

        // Switch
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            Text("Switch", modifier = Modifier.padding(start = 8.dp))
        }

        // RadioButtons
        Column {
            Text("Radio Buttons:", style = MaterialTheme.typography.bodyMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = radioOption == "Option1",
                    onClick = { radioOption = "Option1" }
                )
                Text("Opción 1", modifier = Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = radioOption == "Option2",
                    onClick = { radioOption = "Option2" }
                )
                Text("Opción 2", modifier = Modifier.padding(start = 8.dp))
            }
        }

        // Slider
        Column {
            Text("Slider: ${sliderValue.format(2)}")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..1f
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 6. INPUTS
@Composable
fun EjemploInputs() {
    var text by remember { mutableStateOf("") }

    Text("Inputs", style = MaterialTheme.typography.headlineSmall)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("TextField") },
            modifier = Modifier.fillMaxWidth()
        )
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 7. SURFACE
@Composable
fun EjemploSurface() {
    Text("Surface", style = MaterialTheme.typography.headlineSmall)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Surface Example", style = MaterialTheme.typography.headlineSmall)
            Text("Superficie con elevación y colores personalizados")
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// 8. DIVIDER
@Composable
fun EjemploDivider() {
    Text("Divider", style = MaterialTheme.typography.headlineSmall)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Text("Sección 1")
        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.primary
        )
        Text("Sección 2")
    }
}

// Extensión para formatear floats
fun Float.format(decimals: Int): String = "%.${decimals}f".format(this)

@Preview(showBackground = true)
@Composable
fun ExploracionComponentesPreview() {
    MaterialTheme {
        ExploracionComponentes()
    }
}