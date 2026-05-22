package com.alansanchez.checkinescolar.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alansanchez.checkinescolar.components.ClassCard
import com.alansanchez.checkinescolar.components.DemoQrCode
import com.alansanchez.checkinescolar.components.GlassCard
import com.alansanchez.checkinescolar.components.MetricPanel
import com.alansanchez.checkinescolar.components.QuickActionTile
import com.alansanchez.checkinescolar.components.ScreenHeader
import com.alansanchez.checkinescolar.components.SectionTitle
import com.alansanchez.checkinescolar.components.StatusChip
import com.alansanchez.checkinescolar.components.StudentRow
import com.alansanchez.checkinescolar.components.TechFrame
import com.alansanchez.checkinescolar.components.statusColor
import com.alansanchez.checkinescolar.data.demo.AttendanceStatus
import com.alansanchez.checkinescolar.data.demo.DemoRepository
import com.alansanchez.checkinescolar.data.demo.SchoolClass
import com.alansanchez.checkinescolar.data.demo.StudentAttendance
import com.alansanchez.checkinescolar.data.demo.WeeklyClassBlock
import com.alansanchez.checkinescolar.ui.theme.AttendanceGreen
import com.alansanchez.checkinescolar.ui.theme.ElectricBlue
import com.alansanchez.checkinescolar.ui.theme.NeonCyan
import com.alansanchez.checkinescolar.ui.theme.PunctualYellow
import com.alansanchez.checkinescolar.ui.theme.TextPrimary
import kotlin.random.Random

@Composable
fun TeacherDashboardScreen(
    classes: List<SchoolClass>,
    onCreateClass: () -> Unit,
    onQr: () -> Unit,
    onRegistry: () -> Unit,
    onSchedule: () -> Unit,
    onLive: () -> Unit,
    onReports: () -> Unit
) {
    val teacher = DemoRepository.teacher
    val totalStudents = classes.sumOf { it.totalStudents }
    val presentNow = classes.sumOf { it.presentNow }
    TechFrame {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                ScreenHeader(
                    title = "Panel del profesor",
                    subtitle = "Centro de control docente para clases, QR y asistencia en tiempo real."
                )
            }
            item {
                TeacherProfileCard(
                    name = teacher.name,
                    email = teacher.email,
                    initials = teacher.initials,
                    activeClasses = classes.size,
                    presentNow = presentNow,
                    attendance = classes.map { it.attendanceRate }.average().toInt()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricPanel("Clases activas", classes.size.toString(), Icons.Rounded.Schedule, NeonCyan, Modifier.weight(1f))
                    MetricPanel("Alumnos", totalStudents.toString(), Icons.Rounded.Groups, ElectricBlue, Modifier.weight(1f))
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricPanel("Presentes live", presentNow.toString(), Icons.Rounded.CheckCircle, AttendanceGreen, Modifier.weight(1f))
                    MetricPanel("Asistencia", "${classes.map { it.attendanceRate }.average().toInt()}%", Icons.Rounded.BarChart, PunctualYellow, Modifier.weight(1f))
                }
            }
            item { SectionTitle("Accesos rapidos", "Gestiona el pase de lista sin salir del tablero.") }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile("Crear clase", Icons.Rounded.Add, NeonCyan, Modifier.weight(1f), onCreateClass)
                    QuickActionTile("Generar QR", Icons.Rounded.QrCode2, ElectricBlue, Modifier.weight(1f), onQr)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile("Ver asistencia", Icons.Rounded.Groups, AttendanceGreen, Modifier.weight(1f), onRegistry)
                    QuickActionTile("Reportes", Icons.Rounded.Assessment, PunctualYellow, Modifier.weight(1f), onReports)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile("Horarios", Icons.Rounded.Schedule, ElectricBlue, Modifier.weight(1f), onSchedule)
                    QuickActionTile("Live dashboard", Icons.Rounded.CheckCircle, AttendanceGreen, Modifier.weight(1f), onLive)
                }
            }
            item { SectionTitle("Clases activas") }
            items(classes, key = { it.id }) { classItem ->
                ClassCard(classItem = classItem, onClick = onLive)
            }
        }
    }
}

@Composable
private fun TeacherProfileCard(
    name: String,
    email: String,
    initials: String,
    activeClasses: Int,
    presentNow: Int,
    attendance: Int
) {
    GlassCard(accent = NeonCyan) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(68.dp),
                shape = CircleShape,
                color = NeonCyan.copy(alpha = 0.18f),
                contentColor = NeonCyan,
                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.55f))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(initials, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = "Profesor verificado",
                        tint = AttendanceGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "Profesor verificado",
                        style = MaterialTheme.typography.labelLarge,
                        color = AttendanceGreen
                    )
                }
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = email,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            TeacherSignalChip("Google", "Activo", NeonCyan, Modifier.weight(1f))
            TeacherSignalChip("Live", "$presentNow", AttendanceGreen, Modifier.weight(1f))
            TeacherSignalChip("Promedio", "$attendance%", PunctualYellow, Modifier.weight(1f))
        }
        Text(
            text = "$activeClasses clases activas | Panel listo para generar QR, revisar asistencia y abrir reportes.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun TeacherSignalChip(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = accent.copy(alpha = 0.13f),
        contentColor = TextPrimary,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.36f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun CreateClassScreen(
    onBack: () -> Unit,
    onSave: (SchoolClass) -> Unit
) {
    var subject by rememberSaveable { mutableStateOf("Ciencias de Datos") }
    var startTime by rememberSaveable { mutableStateOf("09:00") }
    var endTime by rememberSaveable { mutableStateOf("10:30") }
    var tolerance by rememberSaveable { mutableFloatStateOf(10f) }
    val days = listOf("Lun", "Mar", "Mie", "Jue", "Vie")
    val selectedDays = remember { mutableStateListOf("Lun", "Mie") }
    val previewClass = SchoolClass(
        id = "preview",
        subject = subject.ifBlank { "Nueva clase" },
        room = "Aula inteligente",
        teacherName = DemoRepository.teacher.name,
        days = selectedDays.toList(),
        startTime = startTime,
        endTime = endTime,
        toleranceMinutes = tolerance.toInt(),
        totalStudents = 0,
        presentNow = 0,
        attendanceRate = 0,
        qrToken = "CHK-${subject.take(3).uppercase()}-${tolerance.toInt()}",
        accentColor = 0xFF00D9FF
    )

    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Crear clase", "Define materia, dias, horario y tolerancia.", onBack = onBack) }
            item {
                GlassCard(accent = NeonCyan) {
                    OutlinedTextField(
                        value = subject,
                        onValueChange = { subject = it },
                        label = { Text("Materia o clase") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Dias de clase", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        days.forEach { day ->
                            FilterChip(
                                selected = day in selectedDays,
                                onClick = {
                                    if (day in selectedDays) selectedDays.remove(day) else selectedDays.add(day)
                                },
                                label = { Text(day) }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(
                            value = startTime,
                            onValueChange = { startTime = it },
                            label = { Text("Hora inicio") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = endTime,
                            onValueChange = { endTime = it },
                            label = { Text("Hora fin") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Text("Tolerancia: ${tolerance.toInt()} minutos", style = MaterialTheme.typography.titleMedium)
                    Slider(
                        value = tolerance,
                        onValueChange = { tolerance = it },
                        valueRange = 0f..20f,
                        steps = 19
                    )
                }
            }
            item {
                SectionTitle("Preview de clase", "Asi se vera en el dashboard del profesor.")
                Spacer(Modifier.height(10.dp))
                ClassCard(classItem = previewClass)
            }
            item {
                Button(
                    onClick = {
                        onSave(
                            previewClass.copy(
                                id = "class-${System.currentTimeMillis()}",
                                room = "Aula por asignar",
                                totalStudents = 0,
                                presentNow = 0,
                                attendanceRate = 0,
                                qrToken = "CHK-${subject.take(3).uppercase()}-${Random.nextInt(100, 999)}"
                            )
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color.White),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Guardar clase")
                    Spacer(Modifier.width(8.dp))
                    Text("Guardar clase demo")
                }
            }
        }
    }
}

@Composable
fun QrCodeScreen(classes: List<SchoolClass>, onBack: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val classItem = classes.firstOrNull() ?: DemoRepository.classes.first()
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            item { ScreenHeader("Codigo QR de clase", "Comparte un acceso unico para el registro.", onBack = onBack) }
            item {
                GlassCard(accent = Color(classItem.accentColor)) {
                    Text(classItem.subject, style = MaterialTheme.typography.titleLarge)
                    Text("${classItem.room} | ${classItem.startTime}-${classItem.endTime} | tolerancia ${classItem.toleranceMinutes} min", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        DemoQrCode(token = classItem.qrToken)
                    }
                    Text("Token demo: ${classItem.qrToken}", style = MaterialTheme.typography.labelLarge, color = NeonCyan)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = { shareClass(context, classItem) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = "Compartir QR")
                        Spacer(Modifier.width(8.dp))
                        Text("WhatsApp")
                    }
                    OutlinedButton(
                        onClick = { emailClass(context, classItem) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.5f))
                    ) {
                        Icon(Icons.Rounded.Email, contentDescription = "Enviar por correo")
                        Spacer(Modifier.width(8.dp))
                        Text("Correo")
                    }
                }
            }
            item {
                GlassCard(accent = AttendanceGreen) {
                    Text("Indicaciones para alumnos", style = MaterialTheme.typography.titleMedium)
                    Text("1. Abrir Panel del Alumno.\n2. Tocar Escanear QR.\n3. Validar ubicacion GPS dentro del aula.\n4. Confirmar asistencia con hora exacta.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun StudentRegistryScreen(students: List<StudentAttendance>, onBack: () -> Unit) {
    var selectedStatus by remember { mutableStateOf<AttendanceStatus?>(null) }
    val filtered = selectedStatus?.let { status -> students.filter { it.status == status } } ?: students
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Registro de alumnos", "Gestion eficiente de alumnos y estados de asistencia.", onBack = onBack) }
            item {
                GlassCard(accent = NeonCyan) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Total registrados", style = MaterialTheme.typography.titleMedium)
                        Text("${students.size}", style = MaterialTheme.typography.titleLarge, color = NeonCyan)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        FilterChip(selected = selectedStatus == null, onClick = { selectedStatus = null }, label = { Text("Todos") })
                        AttendanceStatus.entries.forEach { status ->
                            FilterChip(
                                selected = selectedStatus == status,
                                onClick = { selectedStatus = status },
                                label = { Text(status.label) }
                            )
                        }
                    }
                }
            }
            items(filtered, key = { it.id }) { student ->
                StudentRow(student)
            }
        }
    }
}

@Composable
fun ScheduleScreen(onBack: () -> Unit) {
    val blocks = DemoRepository.weeklyBlocks
    val days = listOf("Lun", "Mar", "Mie", "Jue", "Vie")
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Configuracion de horarios", "Calendario semanal visual por colores y tolerancias.", onBack = onBack) }
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                ) {
                    days.forEach { day ->
                        DayColumn(day = day, blocks = blocks.filter { it.day == day })
                    }
                }
            }
            item {
                GlassCard(accent = PunctualYellow) {
                    Text("Reglas de puntualidad", style = MaterialTheme.typography.titleMedium)
                    Text("Cada clase conserva su tolerancia en minutos. El estado cambia a tarde cuando el registro rebasa ese margen.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun DayColumn(day: String, blocks: List<WeeklyClassBlock>) {
    Column(modifier = Modifier.width(178.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = NeonCyan.copy(alpha = 0.14f),
            contentColor = NeonCyan,
            border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.32f))
        ) {
            Text(day, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.titleMedium)
        }
        blocks.forEach { block ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = Color(block.accentColor).copy(alpha = 0.14f),
                contentColor = TextPrimary,
                border = BorderStroke(1.dp, Color(block.accentColor).copy(alpha = 0.42f))
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(block.subject, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(block.timeRange, style = MaterialTheme.typography.labelLarge, color = Color(block.accentColor))
                    Text("${block.room} | ${block.toleranceMinutes} min", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

private fun shareClass(context: Context, classItem: SchoolClass) {
    val message = buildString {
        appendLine("CheckIn Escolar")
        appendLine("Clase: ${classItem.subject}")
        appendLine("Aula: ${classItem.room}")
        appendLine("Horario: ${classItem.startTime}-${classItem.endTime}")
        appendLine("Token QR demo: ${classItem.qrToken}")
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, "Compartir QR de clase"))
    }
}

private fun emailClass(context: Context, classItem: SchoolClass) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_SUBJECT, "Codigo QR CheckIn Escolar - ${classItem.subject}")
        putExtra(
            Intent.EXTRA_TEXT,
            "Comparte este QR demo con tu grupo: ${classItem.qrToken}\nClase: ${classItem.subject}\nAula: ${classItem.room}"
        )
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, "Enviar por correo"))
    }
}
