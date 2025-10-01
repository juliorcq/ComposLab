package com.example.componenteslab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llama aquí el componente que quieras probar
                    LazyColumnExample()
                }
            }
        }
    }
}

/* ========================
   CONTENEDORES
   ======================== */

@Composable
fun LazyColumnExample() {
    LazyColumn {
        items(5) { index ->
            Text("Elemento $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() { LazyColumnExample() }

@Composable
fun LazyRowExample() {
    LazyRow {
        items(5) { index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyRow() { LazyRowExample() }

@Composable
fun GridExample() {
    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(6) { index ->
            Text("Grid $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGrid() { GridExample() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Scaffold Demo") }) },
        floatingActionButton = { FloatingActionButton(onClick = {}) { Icon(Icons.Filled.Favorite, null) } }
    ) { innerPadding ->
        Text("Contenido del Scaffold", modifier = Modifier.padding(innerPadding))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScaffold() { ScaffoldExample() }

@Composable
fun SurfaceExample() {
    Surface(color = MaterialTheme.colorScheme.primary) {
        Text("Soy un Surface", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() { SurfaceExample() }

@Composable
fun FlowRowExample() {
    Row {
        repeat(3) { Text("Item $it", modifier = Modifier.padding(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFlowRow() { FlowRowExample() }

@Composable
fun FlowColumnExample() {
    Column {
        repeat(3) { Text("Columna $it", modifier = Modifier.padding(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFlowColumn() { FlowColumnExample() }

/* ========================
   CONTROLES
   ======================== */

@Composable
fun AlertDialogExample() {
    AlertDialog(
        onDismissRequest = {},
        confirmButton = { TextButton(onClick = {}) { Text("OK") } },
        dismissButton = { TextButton(onClick = {}) { Text("Cancelar") } },
        title = { Text("Alerta") },
        text = { Text("Este es un AlertDialog de ejemplo") }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() { AlertDialogExample() }

@Composable
fun CardExample() {
    Card(modifier = Modifier.padding(16.dp)) {
        Text("Soy una Card", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() { CardExample() }

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }
    Checkbox(checked = checked, onCheckedChange = { checked = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() { CheckboxExample() }

@Composable
fun FABExample() {
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Filled.Favorite, contentDescription = null)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFAB() { FABExample() }

@Composable
fun IconExample() {
    Icon(Icons.Filled.Favorite, contentDescription = "Icono Favorito")
}

@Preview(showBackground = true)
@Composable
fun PreviewIcon() { IconExample() }

@Composable
fun ImageExample() {
    // Usa una imagen de tu proyecto en drawable
    Image(painter = painterResource(android.R.drawable.ic_menu_camera), contentDescription = "Imagen")
}

@Preview(showBackground = true)
@Composable
fun PreviewImage() { ImageExample() }

@Composable
fun ProgressBarExample() { CircularProgressIndicator() }

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar() { ProgressBarExample() }

@Composable
fun RadioButtonExample() {
    var selected by remember { mutableStateOf(false) }
    RadioButton(selected = selected, onClick = { selected = !selected })
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton() { RadioButtonExample() }

@Composable
fun SliderExample() {
    var value by remember { mutableStateOf(0f) }
    Slider(value = value, onValueChange = { value = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider() { SliderExample() }

@Composable
fun SpacerExample() {
    Column {
        Text("Arriba")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Abajo")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSpacer() { SpacerExample() }

@Composable
fun SwitchExample() {
    var checked by remember { mutableStateOf(false) }
    Switch(checked = checked, onCheckedChange = { checked = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewSwitch() { SwitchExample() }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarExample() {
    TopAppBar(title = { Text("TopAppBar Demo") })
}

@Preview(showBackground = true)
@Composable
fun PreviewTopAppBar() { TopAppBarExample() }

@Composable
fun BottomNavigationExample() {
    NavigationBar {
        NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = { Text("Inicio") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = { Text("Perfil") })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNavigation() { BottomNavigationExample() }

@Composable
fun DialogExample() {
    AlertDialogExample() // reutilizamos el AlertDialog
}

@Preview(showBackground = true)
@Composable
fun PreviewDialog() { DialogExample() }

@Composable
fun DividerExample() {
    Column {
        Text("Arriba")
        Divider()
        Text("Abajo")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDivider() { DividerExample() }

@Composable
fun DropDownMenuExample() {
    var expanded by remember { mutableStateOf(true) }
    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        DropdownMenuItem(text = { Text("Opción 1") }, onClick = {})
        DropdownMenuItem(text = { Text("Opción 2") }, onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDropDownMenu() { DropDownMenuExample() }

@Composable
fun NavigationRailExample() {
    NavigationRail {
        NavigationRailItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) })
        NavigationRailItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNavigationRail() { NavigationRailExample() }

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Nombre") })
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField() { OutlinedTextFieldExample() }

@Composable
fun PagerExample() {
    // Simulación simple, en Compose real se usa accompanist o androidx.compose.foundation.pager
    Row {
        Text("Página 1", modifier = Modifier.padding(8.dp))
        Text("Página 2", modifier = Modifier.padding(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPager() { PagerExample() }

@Composable
fun SnackbarExample() {
    Snackbar { Text("Soy un Snackbar") }
}

@Preview(showBackground = true)
@Composable
fun PreviewSnackbar() { SnackbarExample() }

@Composable
fun TabRowExample() {
    var selectedTab by remember { mutableStateOf(0) }
    TabRow(selectedTabIndex = selectedTab) {
        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Tab 1") })
        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Tab 2") })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTabRow() { TabRowExample() }

@Composable
fun TooltipExample() {
    // Compose no tiene Tooltip nativo en móvil, aquí simulamos
    Text("Tooltip (simulado)")
}

@Preview(showBackground = true)
@Composable
fun PreviewTooltip() { TooltipExample() }
