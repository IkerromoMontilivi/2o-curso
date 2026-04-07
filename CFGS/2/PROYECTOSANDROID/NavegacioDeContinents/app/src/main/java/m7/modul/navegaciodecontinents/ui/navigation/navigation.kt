package cat.montilivi.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SatelliteAlt
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.outlined.BlurOn
import androidx.compose.material.icons.outlined.Computer
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.SatelliteAlt
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.Terrain
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaPortada
import kotlinx.serialization.Serializable

@Serializable
object SubGrafSistemes

@Serializable
object SubGrafPlanetes

@Serializable
object SubGrafContinents

@Serializable
object NavigateSistemaListScreen

@Serializable
object NavigatePlanetaListScreen

@Serializable
object NavigateContinentListScreen

@Serializable
data class NavigateSistemaDetailsScreen(val sistema: String)

@Serializable
data class NavigatePlanetaDetailsScreen(val planeta: String)

@Serializable
data class NavigateContinentDetailsScreen(val continent: String)

@Serializable
object DestiPreferencies

@Serializable
object DestiInstruccions

@Serializable
object DestiQuantA

@Serializable
object DestiPortada

data class BotoSubGrafDeNavegacio<T:Any>(
    val ruta: T,
    val titol: String,
    val iconaSeleccionada: ImageVector,
    val iconaNoSeleccionada: ImageVector
)

val botonsSubGrafDeNavegacio = listOf(
    BotoSubGrafDeNavegacio(
        SubGrafSistemes,
        "Sistemes",
        Icons.Filled.BlurOn,
        Icons.Outlined.BlurOn
    ),
    BotoSubGrafDeNavegacio(
        SubGrafPlanetes,
        "Planetes",
        Icons.Filled.Public,
        Icons.Outlined.Public
    ),
    BotoSubGrafDeNavegacio(
        SubGrafContinents,
        "Continents",
        Icons.Filled.Landscape,
        Icons.Outlined.Landscape
    )
)

data class EtiquetaDrawer<T: Any>(
    val ruta : T,
    val titol : String,
    val iconaSeleccionada: ImageVector,
    val iconaNoSeleccionada: ImageVector,
    val teBadge: Boolean = false,
    val iconaInsignia : ImageVector = Icons.Default.Badge,
    val tintInsignia : Color = Color.Red
)

val DrawerTags = listOf(
    EtiquetaDrawer(DestiPortada, "Portada", Icons.Filled.Home, Icons.Outlined.Home),
    EtiquetaDrawer(SubGrafSistemes, "Sistemes", Icons.Filled.Star, Icons.Outlined.WbSunny),
    EtiquetaDrawer(SubGrafPlanetes, "Planetes", Icons.Filled.SatelliteAlt, Icons.Outlined.SatelliteAlt),
    EtiquetaDrawer(SubGrafContinents, "Continents", Icons.Filled.Terrain, Icons.Outlined.Terrain, true, Icons.Filled.Star,  Color(0xFF9966CC)),
    EtiquetaDrawer(DestiQuantA, "En quant a...", Icons.Filled.Computer, Icons.Outlined.Computer),
    EtiquetaDrawer(DestiInstruccions, "Instruccions", Icons.Filled.List, Icons.Outlined.List),
    EtiquetaDrawer(DestiPreferencies, "Preferencies", Icons.Filled.Settings, Icons.Outlined.Settings),
)