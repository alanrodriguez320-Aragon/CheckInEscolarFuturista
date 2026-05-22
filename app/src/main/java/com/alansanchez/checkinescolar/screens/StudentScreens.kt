package com.alansanchez.checkinescolar.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alansanchez.checkinescolar.components.ClassCard
import com.alansanchez.checkinescolar.components.GlassCard
import com.alansanchez.checkinescolar.components.ProgressTrack
import com.alansanchez.checkinescolar.components.ScreenHeader
import com.alansanchez.checkinescolar.components.SectionTitle
import com.alansanchez.checkinescolar.components.TechFrame
import com.alansanchez.checkinescolar.data.demo.DemoRepository
import com.alansanchez.checkinescolar.data.demo.SchoolClass
import com.alansanchez.checkinescolar.data.demo.SimulatedIntegrations
import com.alansanchez.checkinescolar.ui.theme.AttendanceGreen
import com.alansanchez.checkinescolar.ui.theme.ElectricBlue
import com.alansanchez.checkinescolar.ui.theme.NeonCyan
import com.alansanchez.checkinescolar.ui.theme.PunctualYellow

@Composable
fun StudentDashboardScreen(
    classes: List<SchoolClass>,
    onScanQr: () -> Unit,
    onReports: () -> Unit
) {
    val student = DemoRepository.student
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item {
                ScreenHeader(
                    title = "Hola, ${student.name}",
                    subtitle = "Panel del alumno con clases, proxima sesion y validacion de ubicacion."
                )
            }
            item {
                GlassCard(accent = AttendanceGreen) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(62.dp),
                            shape = CircleShape,
                            color = AttendanceGreen.copy(alpha = 0.16f),
                            contentColor = AttendanceGreen
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(student.initials, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(student.email, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Alumno verificado | GPS disponible", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            item {
                GlassCard(accent = PunctualYellow) {
                    Text("Proxima clase", style = MaterialTheme.typography.titleMedium)
                    Text("Matematicas IV en Aula B-204", style = MaterialTheme.typography.titleLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        CountdownPill("00", "hrs")
                        CountdownPill("42", "min")
                        CountdownPill("18", "seg")
                    }
                    ProgressTrack(value = 0.62f, accent = PunctualYellow, label = "Tiempo restante demo")
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onScanQr,
                        modifier = Modifier.weight(1f).height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color.White),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.QrCodeScanner, contentDescription = "Escanear QR")
                        Spacer(Modifier.width(8.dp))
                        Text("Escanear QR")
                    }
                    OutlinedButton(
                        onClick = onReports,
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.55f))
                    ) {
                        Text("Mis metricas", color = ElectricBlue)
                    }
                }
            }
            item {
                GlassCard(accent = AttendanceGreen) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.LocationOn, contentDescription = "GPS", tint = AttendanceGreen)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("Ubicacion escolar", style = MaterialTheme.typography.titleMedium)
                            Text("Dentro del radio permitido: 21 m", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            item { SectionTitle("Clases registradas") }
            items(classes, key = { it.id }) { classItem ->
                ClassCard(classItem = classItem)
            }
        }
    }
}

@Composable
fun GpsValidationScreen(onBack: () -> Unit, onValidated: () -> Unit) {
    var validated by rememberSaveable { mutableStateOf(false) }
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Validacion GPS", "Confirma que el alumno esta en el lugar correcto.", onBack = onBack) }
            item {
                GlassCard(accent = if (validated) AttendanceGreen else NeonCyan) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        LocationRadar(validated = validated)
                    }
                    Text(
                        text = if (validated) "Ubicacion validada: Aula B-204" else "Esperando validacion del radio escolar",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Modo demo: latitud 19.4326, longitud -99.1332, precision 6 m.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                GlassCard(accent = ElectricBlue) {
                    Text("Flujo preparado para geolocalizacion real", style = MaterialTheme.typography.titleMedium)
                    Text(SimulatedIntegrations.gpsValidationTodo, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(SimulatedIntegrations.qrScannerTodo, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            item {
                Button(
                    onClick = {
                        if (validated) onValidated() else validated = true
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (validated) AttendanceGreen else NeonCyan, contentColor = Color.White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = if (validated) Icons.Rounded.CheckCircle else Icons.Rounded.MyLocation,
                        contentDescription = if (validated) "Confirmar asistencia" else "Validar ubicacion"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(if (validated) "Confirmar asistencia puntual" else "Validar ubicacion demo")
                }
            }
        }
    }
}

@Composable
private fun CountdownPill(value: String, label: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = PunctualYellow.copy(alpha = 0.14f),
        contentColor = PunctualYellow,
        border = BorderStroke(1.dp, PunctualYellow.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge)
            Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun LocationRadar(validated: Boolean) {
    val color = if (validated) AttendanceGreen else NeonCyan
    Canvas(modifier = Modifier.size(230.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val maxRadius = size.minDimension / 2.2f
        drawCircle(color.copy(alpha = 0.11f), radius = maxRadius, center = center)
        drawCircle(color.copy(alpha = 0.25f), radius = maxRadius * 0.68f, center = center, style = Stroke(width = 2.dp.toPx()))
        drawCircle(color.copy(alpha = 0.42f), radius = maxRadius * 0.38f, center = center, style = Stroke(width = 3.dp.toPx()))
        drawLine(color.copy(alpha = 0.45f), Offset(center.x, center.y - maxRadius), Offset(center.x, center.y + maxRadius), strokeWidth = 1.5.dp.toPx())
        drawLine(color.copy(alpha = 0.45f), Offset(center.x - maxRadius, center.y), Offset(center.x + maxRadius, center.y), strokeWidth = 1.5.dp.toPx())
        drawCircle(color, radius = 9.dp.toPx(), center = center)
        drawCircle(Color.White.copy(alpha = 0.78f), radius = 3.dp.toPx(), center = center)
    }
}
