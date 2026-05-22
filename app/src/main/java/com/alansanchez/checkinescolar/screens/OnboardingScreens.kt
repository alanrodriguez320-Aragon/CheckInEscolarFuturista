package com.alansanchez.checkinescolar.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.alansanchez.checkinescolar.components.GlassCard
import com.alansanchez.checkinescolar.components.ProgressTrack
import com.alansanchez.checkinescolar.components.ScreenHeader
import com.alansanchez.checkinescolar.components.TechFrame
import com.alansanchez.checkinescolar.data.demo.SimulatedIntegrations
import com.alansanchez.checkinescolar.ui.theme.AttendanceGreen
import com.alansanchez.checkinescolar.ui.theme.ElectricBlue
import com.alansanchez.checkinescolar.ui.theme.NeonCyan
import com.alansanchez.checkinescolar.ui.theme.PunctualYellow

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    TechFrame {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(22.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                SystemPulse()
                Spacer(Modifier.height(28.dp))
                Text(
                    text = "CheckIn Escolar",
                    style = MaterialTheme.typography.displaySmall,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Tu asistencia inteligente",
                    style = MaterialTheme.typography.titleMedium,
                    color = NeonCyan,
                    textAlign = TextAlign.Center
                )
            }

            GlassCard(accent = NeonCyan) {
                Text("Estado del sistema escolar", style = MaterialTheme.typography.titleMedium)
                SystemStatusRow("GPS escolar", "Activo", AttendanceGreen)
                SystemStatusRow("QR por clase", "Sincronizado", NeonCyan)
                SystemStatusRow("Asistencia live", "En linea", ElectricBlue)
                ProgressTrack(value = 0.92f, accent = AttendanceGreen, label = "Precision de registro demo")
            }

            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color.White),
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = "Continuar")
                Spacer(Modifier.width(8.dp))
                Text("Comenzar")
            }
        }
    }
}

@Composable
fun LoginScreen(onGoogleLogin: () -> Unit) {
    TechFrame {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            ScreenHeader(
                title = "Acceso institucional",
                subtitle = "Inicia con tu correo escolar para activar roles, clases y asistencia."
            )

            GlassCard(accent = NeonCyan) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(58.dp),
                        shape = CircleShape,
                        color = Color.White,
                        contentColor = Color(0xFF1A73E8)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("G", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Google Workspace", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Flujo simulado listo para conectar OAuth.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Button(
                    onClick = onGoogleLogin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Rounded.Email, contentDescription = "Correo institucional")
                    Spacer(Modifier.width(8.dp))
                    Text("Continuar con Google institucional")
                }
            }

            GlassCard(accent = ElectricBlue) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Shield, contentDescription = "Seguridad", tint = ElectricBlue)
                    Spacer(Modifier.width(10.dp))
                    Text("Preparado para seguridad escolar", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    text = SimulatedIntegrations.googleSignInTodo,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun RoleSelectionScreen(
    onStudent: () -> Unit,
    onTeacher: () -> Unit
) {
    TechFrame {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            ScreenHeader(
                title = "Selecciona tu rol",
                subtitle = "Cada perfil desbloquea herramientas distintas para operar la asistencia."
            )
            RoleCard(
                title = "Alumno",
                description = "Escanea QR, valida tu ubicacion GPS y consulta asistencia, puntualidad y proximas clases.",
                icon = Icons.Rounded.Person,
                accent = AttendanceGreen,
                onClick = onStudent
            )
            RoleCard(
                title = "Profesor",
                description = "Crea clases, genera codigos QR, monitorea alumnos en vivo y revisa reportes visuales.",
                icon = Icons.Rounded.School,
                accent = NeonCyan,
                onClick = onTeacher
            )
            OutlinedButton(
                onClick = onTeacher,
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(1.dp, PunctualYellow.copy(alpha = 0.55f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Entrar al demo completo como profesor", color = PunctualYellow)
            }
        }
    }
}

@Composable
private fun RoleCard(
    title: String,
    description: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(targetValue = 1f, label = "role-scale")
    GlassCard(
        modifier = Modifier.scale(scale),
        accent = accent,
        onClick = onClick
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(58.dp),
                shape = RoundedCornerShape(18.dp),
                color = accent.copy(alpha = 0.15f),
                contentColor = accent
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, modifier = Modifier.size(32.dp))
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleLarge)
                Text(
                    description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SystemPulse() {
    Box(
        modifier = Modifier
            .size(164.dp)
            .background(
                brush = Brush.radialGradient(
                    listOf(NeonCyan.copy(alpha = 0.26f), Color.Transparent)
                ),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.size(104.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.62f))
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Sistema listo",
                    tint = AttendanceGreen,
                    modifier = Modifier.size(52.dp)
                )
            }
        }
    }
}

@Composable
private fun SystemStatusRow(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = color.copy(alpha = 0.14f),
            contentColor = color
        ) {
            Text(value, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), style = MaterialTheme.typography.labelLarge)
        }
    }
}
