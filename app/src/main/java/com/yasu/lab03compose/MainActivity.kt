package com.yasu.lab03compose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.constraintlayout.compose.ConstraintLayout
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ExploracionScreen()
            }
        }
    }
}

/**
 * Pantalla que junta TODOS los ejemplos en una sola vista scrolleable.
 * Uso Column + verticalScroll (NO LazyColumn) a propósito: si metes una
 * LazyColumn dentro de otra LazyColumn, Compose no sabe calcular el alto
 * y la app truena en tiempo de ejecución. Por eso cada demo "lazy" de
 * abajo (LazyColumn, LazyRow, Grid, Pager) tiene un Modifier.height() fijo:
 * así se comportan como una "ventana" scrolleable de tamaño conocido
 * dentro de una pantalla que sí puede medir todo su contenido.
 */
@Composable
fun ExploracionScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("CONTENEDORES", fontWeight = FontWeight.Bold, fontSize = 20.sp())
        Seccion("LazyColumn") { LazyColumnDemo() }
        Seccion("LazyRow") { LazyRowDemo() }
        Seccion("Grid (LazyVerticalGrid)") { GridDemo() }
        Seccion("ConstraintLayout") { ConstraintLayoutDemo() }
        Seccion("Scaffold") { ScaffoldDemo() }
        Seccion("Surface") { SurfaceDemo() }
        Seccion("Chip") { ChipDemo() }
        Seccion("BackgroundScaffold (interpretación)") { BackgroundScaffoldDemo() }
        Seccion("FlowRow") { FlowRowDemo() }
        Seccion("FlowColumn") { FlowColumnDemo() }

        HorizontalDivider(thickness = 2.dp)
        Text("CONTROLES", fontWeight = FontWeight.Bold, fontSize = 20.sp())
        Seccion("AlertDialog") { AlertDialogDemo() }
        Seccion("Card") { CardDemo() }
        Seccion("Checkbox") { CheckboxDemo() }
        Seccion("FloatingActionButton") { FloatingActionButtonDemo() }
        Seccion("Icon") { IconDemo() }
        Seccion("Image") { ImageDemo() }
        Seccion("ProgressBar (Linear + Circular)") { ProgressBarDemo() }
        Seccion("RadioButton") { RadioButtonDemo() }
        Seccion("Slider") { SliderDemo() }
        Seccion("Spacer") { SpacerDemo() }
        Seccion("Switch") { SwitchDemo() }
        Seccion("TopAppBar") { TopAppBarDemo() }
        Seccion("BottomNavigation (NavigationBar en M3)") { BottomNavigationDemo() }
        Seccion("Dialog") { DialogDemo() }
        Seccion("Divider (HorizontalDivider en M3)") { DividerDemo() }
        Seccion("DropDownMenu") { DropDownMenuDemo() }
        Seccion("NavigationRail") { NavigationRailDemo() }
        Seccion("OutlinedTextField") { OutlinedTextFieldDemo() }
        Seccion("Pager") { PagerDemo() }
        Seccion("SnackBar") { SnackBarDemo() }
        Seccion("TabRow") { TabRowDemo() }
        Seccion("ToolTip") { ToolTipDemo() }
    }
}

@Composable
private fun Seccion(titulo: String, content: @Composable () -> Unit) {
    Column {
        Text(titulo, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        content()
    }
}

// Pequeño helper porque Text() pide TextUnit, no Int, para fontSize.
private fun Int.sp() = androidx.compose.ui.unit.TextUnit(this.toFloat(), androidx.compose.ui.unit.TextUnitType.Sp)

// ============================================================
// CONTENEDORES
// ============================================================

/** LazyColumn: lista vertical que SOLO compone los ítems visibles en pantalla. */
@Composable
fun LazyColumnDemo() {
    LazyColumn(modifier = Modifier.height(150.dp)) {
        items(20) { index ->
            Text("Fila $index", modifier = Modifier.padding(8.dp))
        }
    }
}

/** LazyRow: igual que LazyColumn pero en horizontal. */
@Composable
fun LazyRowDemo() {
    LazyRow(modifier = Modifier.height(60.dp)) {
        items(20) { index ->
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .padding(4.dp)
                    .background(Color(0xFF6750A4), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("$index", color = Color.White)
            }
        }
    }
}

/**
 * "Grid": esto cubre tanto el ítem "Grid" de Contenedores como
 * "LazyVerticalGrid" de Controles — son el mismo componente en Compose.
 */
@Composable
fun GridDemo() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier.height(150.dp)
    ) {
        items(16) { index ->
            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(60.dp)
                    .background(Color(0xFF03DAC5), RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("$index")
            }
        }
    }
}

/**
 * ConstraintLayout: posiciona elementos con "restricciones" (arriba de,
 * al lado de, centrado con respecto a...) en vez de anidar Row/Column.
 * Requiere dependencia: androidx.constraintlayout:constraintlayout-compose
 */
@Composable
fun ConstraintLayoutDemo() {
    ConstraintLayout(modifier = Modifier.fillMaxWidth().height(100.dp)) {
        val (titulo, boton) = createRefs()

        Text(
            "Título arriba a la izquierda",
            modifier = Modifier.constrainAs(titulo) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        )
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(boton) {
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.end)
            }
        ) {
            Text("Abajo derecha")
        }
    }
}

/** Scaffold: el "esqueleto" estándar de una pantalla (barra superior, FAB, contenido). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldDemo() {
    Scaffold(
        modifier = Modifier.height(180.dp),
        topBar = { TopAppBar(title = { Text("Mi Scaffold") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, contentDescription = "Agregar") }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Contenido dentro del Scaffold")
        }
    }
}

/** Surface: un contenedor con color/elevación de Material Design, base de Card, Scaffold, etc. */
@Composable
fun SurfaceDemo() {
    Surface(
        color = Color(0xFFEADDFF),
        shape = RoundedCornerShape(12.dp),
        shadowElevation = 4.dp,
        modifier = Modifier.padding(8.dp)
    ) {
        Text("Estoy dentro de un Surface", modifier = Modifier.padding(16.dp))
    }
}

/** Chip: etiqueta compacta, útil para filtros o selecciones rápidas. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipDemo() {
    var seleccionado by remember { mutableStateOf(false) }
    FilterChip(
        selected = seleccionado,
        onClick = { seleccionado = !seleccionado },
        label = { Text(if (seleccionado) "Seleccionado" else "Toca para elegir") }
    )
}

/**
 * "BackgroundScaffold": NO es un componente oficial de Compose.
 * Interpretación: un Scaffold con un fondo personalizado detrás del
 * contenido (color/degradado), útil para pantallas con ambientación
 * (como tu app A.M. Shelter). Si tu profesor pedía otra cosa, avísame.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackgroundScaffoldDemo() {
    Scaffold(
        modifier = Modifier.height(150.dp),
        containerColor = Color(0xFF1B1B2F), // color de fondo del Scaffold
        topBar = { TopAppBar(
            title = { Text("Fondo personalizado", color = Color.White) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1B1B2F))
        ) }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Contenido sobre fondo oscuro", color = Color.White)
        }
    }
}

/** FlowRow: como un Row, pero si no cabe, sigue en la siguiente línea (como texto que hace salto de línea). */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FlowRowDemo() {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(10) { index ->
            AssistChip(onClick = {}, label = { Text("Tag $index") })
        }
    }
}

/** FlowColumn: igual que FlowRow, pero apila en vertical y salta a una nueva columna cuando falta espacio. */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FlowColumnDemo() {
    FlowColumn(
        modifier = Modifier.height(120.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(10) { index ->
            AssistChip(onClick = {}, label = { Text("Item $index") })
        }
    }
}

// ============================================================
// CONTROLES
// ============================================================

/** AlertDialog: diálogo con plantilla lista (título, texto, botón confirmar/cancelar). */
@Composable
fun AlertDialogDemo() {
    var mostrar by remember { mutableStateOf(false) }
    Button(onClick = { mostrar = true }) { Text("Abrir AlertDialog") }

    if (mostrar) {
        AlertDialog(
            onDismissRequest = { mostrar = false },
            title = { Text("¿Continuar?") },
            text = { Text("Esta es una plantilla estándar de diálogo.") },
            confirmButton = { TextButton(onClick = { mostrar = false }) { Text("Sí") } },
            dismissButton = { TextButton(onClick = { mostrar = false }) { Text("Cancelar") } }
        )
    }
}

/** Card: Surface con estilos por defecto pensados para "tarjetas" de contenido. */
@Composable
fun CardDemo() {
    Card(modifier = Modifier.padding(4.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Título de la tarjeta", fontWeight = FontWeight.Bold)
            Text("Descripción corta debajo del título.")
        }
    }
}

/** Checkbox: selección booleana (marcado/desmarcado). */
@Composable
fun CheckboxDemo() {
    var marcado by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = marcado, onCheckedChange = { marcado = it })
        Text(if (marcado) "Marcado" else "Sin marcar")
    }
}

/** FloatingActionButton: botón circular flotante para la acción principal de la pantalla. */
@Composable
fun FloatingActionButtonDemo() {
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Filled.Add, contentDescription = "Agregar")
    }
}

/** Icon: dibuja un ícono vectorial (Material Icons). */
@Composable
fun IconDemo() {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Icon(Icons.Filled.Favorite, contentDescription = "Favorito", tint = Color.Red)
        Icon(Icons.Filled.Home, contentDescription = "Inicio")
        Icon(Icons.Filled.Settings, contentDescription = "Ajustes")
    }
}

/**
 * Image: dibuja un bitmap/vector. Como no tenemos un drawable real en
 * este ejemplo aislado, uso un ícono como "painter" para que compile
 * sin depender de recursos. En tu proyecto real usa:
 * painterResource(id = R.drawable.tu_imagen)
 */
@Composable
fun ImageDemo() {
    Image(
        painter = rememberVectorPainter(image = Icons.Filled.Star),
        contentDescription = "Imagen de ejemplo",
        modifier = Modifier.size(64.dp)
    )
}

/** ProgressBar: en Compose se divide en Linear y Circular. */
@Composable
fun ProgressBarDemo() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.fillMaxWidth())
        CircularProgressIndicator()
    }
}

/** RadioButton: selección única dentro de un grupo de opciones. */
@Composable
fun RadioButtonDemo() {
    val opciones = listOf("Opción A", "Opción B", "Opción C")
    var seleccionada by remember { mutableStateOf(opciones[0]) }
    Column {
        opciones.forEach { opcion ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = (opcion == seleccionada), onClick = { seleccionada = opcion })
                Text(opcion)
            }
        }
    }
}

/** Slider: selección de un valor numérico dentro de un rango, arrastrando. */
@Composable
fun SliderDemo() {
    var valor by remember { mutableStateOf(0.5f) }
    Column {
        Slider(value = valor, onValueChange = { valor = it })
        Text("Valor: ${"%.2f".format(valor)}")
    }
}

/** Spacer: un espacio vacío para separar elementos, sin contenido visible. */
@Composable
fun SpacerDemo() {
    Row {
        Box(Modifier.size(30.dp).background(Color.Gray))
        Spacer(modifier = Modifier.width(24.dp)) // el espacio "vacío"
        Box(Modifier.size(30.dp).background(Color.Gray))
    }
}

/** Switch: interruptor on/off, la versión "iOS-like" del Checkbox. */
@Composable
fun SwitchDemo() {
    var activo by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Switch(checked = activo, onCheckedChange = { activo = it })
        Text(if (activo) "Activado" else "Desactivado")
    }
}

/** TopAppBar: barra superior de la pantalla, normalmente con título y acciones. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarDemo() {
    TopAppBar(
        title = { Text("Mi App") },
        actions = { IconButton(onClick = {}) { Icon(Icons.Filled.Search, contentDescription = "Buscar") } }
    )
}

/**
 * "BottomNavigation": el nombre viejo (Material 2) era BottomNavigation +
 * BottomNavigationItem. En Material 3 el equivalente es NavigationBar +
 * NavigationBarItem, así que uso la versión moderna.
 */
@Composable
fun BottomNavigationDemo() {
    var seleccionado by remember { mutableStateOf(0) }
    NavigationBar {
        listOf("Inicio" to Icons.Filled.Home, "Perfil" to Icons.Filled.Person).forEachIndexed { i, (label, icono) ->
            NavigationBarItem(
                selected = seleccionado == i,
                onClick = { seleccionado = i },
                icon = { Icon(icono, contentDescription = label) },
                label = { Text(label) }
            )
        }
    }
}

/**
 * Dialog: a diferencia de AlertDialog, no trae ninguna plantilla —
 * tú decides 100% el contenido interno (útil para diálogos muy custom).
 */
@Composable
fun DialogDemo() {
    var mostrar by remember { mutableStateOf(false) }
    Button(onClick = { mostrar = true }) { Text("Abrir Dialog custom") }

    if (mostrar) {
        Dialog(onDismissRequest = { mostrar = false }) {
            Surface(shape = RoundedCornerShape(16.dp), color = Color(0xFF1B1B2F)) {
                Column(Modifier.padding(24.dp)) {
                    Text("Diseño 100% libre", color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { mostrar = false }) { Text("Cerrar") }
                }
            }
        }
    }
}

/** Divider: en M3 se llama HorizontalDivider (o VerticalDivider). Una línea separadora simple. */
@Composable
fun DividerDemo() {
    Column {
        Text("Arriba de la línea")
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Text("Abajo de la línea")
    }
}

/** DropDownMenu: menú contextual que aparece al tocar un botón/ícono. */
@Composable
fun DropDownMenuDemo() {
    var expandido by remember { mutableStateOf(false) }
    var opcionElegida by remember { mutableStateOf("Ninguna") }

    Box {
        Button(onClick = { expandido = true }) { Text("Elegido: $opcionElegida") }
        DropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
            listOf("Rojo", "Verde", "Azul").forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = { opcionElegida = opcion; expandido = false }
                )
            }
        }
    }
}

/** NavigationRail: como BottomNavigation, pero vertical — pensado para tablets/pantallas anchas. */
@Composable
fun NavigationRailDemo() {
    var seleccionado by remember { mutableStateOf(0) }
    NavigationRail {
        listOf(Icons.Filled.Home, Icons.Filled.Favorite, Icons.Filled.Settings).forEachIndexed { i, icono ->
            NavigationRailItem(
                selected = seleccionado == i,
                onClick = { seleccionado = i },
                icon = { Icon(icono, contentDescription = null) }
            )
        }
    }
}

/** OutlinedTextField: campo de texto con borde, la forma más común de pedir input al usuario. */
@Composable
fun OutlinedTextFieldDemo() {
    var texto by remember { mutableStateOf("") }
    OutlinedTextField(
        value = texto,
        onValueChange = { texto = it },
        label = { Text("Escribe algo") }
    )
}

/** Pager: pantallas deslizables tipo "carrusel" (como el onboarding de muchas apps). */
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun PagerDemo() {
    val estado = rememberPagerState(pageCount = { 5 })
    HorizontalPager(state = estado, modifier = Modifier.height(100.dp)) { pagina ->
        Box(
            Modifier.fillMaxSize().padding(8.dp).background(Color(0xFFCCC2DC), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Página $pagina")
        }
    }
}

/** SnackBar: mensaje temporal flotante, típico para confirmar una acción ("Guardado ✔"). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SnackBarDemo() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.height(120.dp),
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            Button(onClick = { scope.launch { snackbarHostState.showSnackbar("¡Guardado!") } }) {
                Text("Mostrar SnackBar")
            }
        }
    }
}

/** TabRow: pestañas horizontales para cambiar entre secciones de una pantalla. */
@Composable
fun TabRowDemo() {
    var seleccionada by remember { mutableStateOf(0) }
    val titulos = listOf("Chat", "Diario", "Ajustes")
    TabRow(selectedTabIndex = seleccionada) {
        titulos.forEachIndexed { i, titulo ->
            Tab(selected = seleccionada == i, onClick = { seleccionada = i }, text = { Text(titulo) })
        }
    }
}

/** ToolTip: texto de ayuda que aparece al mantener presionado un elemento. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolTipDemo() {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
        tooltip = { PlainTooltip { Text("Esto es un tooltip") } },
        state = rememberTooltipState()
    ) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Info, contentDescription = "Info") }
    }
}

// ============================================================
// PREVIEWS — uno por cada demo, para verlos aislados en Android Studio
// (el panel "Split" o "Design" a la derecha del editor)
// ============================================================

@Preview(showBackground = true) @Composable fun PreviewLazyColumn() = LazyColumnDemo()
@Preview(showBackground = true) @Composable fun PreviewLazyRow() = LazyRowDemo()
@Preview(showBackground = true) @Composable fun PreviewGrid() = GridDemo()
@Preview(showBackground = true) @Composable fun PreviewConstraintLayout() = ConstraintLayoutDemo()
@Preview(showBackground = true) @Composable fun PreviewScaffold() = ScaffoldDemo()
@Preview(showBackground = true) @Composable fun PreviewSurface() = SurfaceDemo()
@Preview(showBackground = true) @Composable fun PreviewChip() = ChipDemo()
@Preview(showBackground = true) @Composable fun PreviewBackgroundScaffold() = BackgroundScaffoldDemo()
@Preview(showBackground = true) @Composable fun PreviewFlowRow() = FlowRowDemo()
@Preview(showBackground = true) @Composable fun PreviewFlowColumn() = FlowColumnDemo()

@Preview(showBackground = true) @Composable fun PreviewAlertDialog() = AlertDialogDemo()
@Preview(showBackground = true) @Composable fun PreviewCard() = CardDemo()
@Preview(showBackground = true) @Composable fun PreviewCheckbox() = CheckboxDemo()
@Preview(showBackground = true) @Composable fun PreviewFab() = FloatingActionButtonDemo()
@Preview(showBackground = true) @Composable fun PreviewIcon() = IconDemo()
@Preview(showBackground = true) @Composable fun PreviewImage() = ImageDemo()
@Preview(showBackground = true) @Composable fun PreviewProgressBar() = ProgressBarDemo()
@Preview(showBackground = true) @Composable fun PreviewRadioButton() = RadioButtonDemo()
@Preview(showBackground = true) @Composable fun PreviewSlider() = SliderDemo()
@Preview(showBackground = true) @Composable fun PreviewSpacer() = SpacerDemo()
@Preview(showBackground = true) @Composable fun PreviewSwitch() = SwitchDemo()
@Preview(showBackground = true) @Composable fun PreviewTopAppBar() = TopAppBarDemo()
@Preview(showBackground = true) @Composable fun PreviewBottomNavigation() = BottomNavigationDemo()
@Preview(showBackground = true) @Composable fun PreviewDialog() = DialogDemo()
@Preview(showBackground = true) @Composable fun PreviewDivider() = DividerDemo()
@Preview(showBackground = true) @Composable fun PreviewDropDownMenu() = DropDownMenuDemo()
@Preview(showBackground = true) @Composable fun PreviewNavigationRail() = NavigationRailDemo()
@Preview(showBackground = true) @Composable fun PreviewOutlinedTextField() = OutlinedTextFieldDemo()
@Preview(showBackground = true) @Composable fun PreviewPager() = PagerDemo()
@Preview(showBackground = true) @Composable fun PreviewSnackBar() = SnackBarDemo()
@Preview(showBackground = true) @Composable fun PreviewTabRow() = TabRowDemo()
@Preview(showBackground = true) @Composable fun PreviewToolTip() = ToolTipDemo()
