package com.alansanchez.checkinescolar.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.alansanchez.checkinescolar.components.BarChart
import com.alansanchez.checkinescolar.components.DonutChart
import com.alansanchez.checkinescolar.components.GlassCard
import com.alansanchez.checkinescolar.components.MetricPanel
import com.alansanchez.checkinescolar.components.ScreenHeader
import com.alansanchez.checkinescolar.components.SectionTitle
import com.alansanchez.checkinescolar.components.StatusChip
import com.alansanchez.checkinescolar.components.StudentRow
import com.alansanchez.checkinescolar.components.TechFrame
import com.alansanchez.checkinescolar.components.statusColor
import com.alansanchez.checkinescolar.data.demo.AttendanceStatus
import com.alansanchez.checkinescolar.data.demo.DemoRepository
import com.alansanchez.checkinescolar.data.demo.StudentAttendance
import com.alansanchez.checkinescolar.ui.theme.AbsenceRed
import com.alansanchez.checkinescolar.ui.theme.AttendanceGreen
import com.alansanchez.checkinescolar.ui.theme.NeonCyan
import com.alansanchez.checkinescolar.ui.theme.PunctualYellow
import com.alansanchez.checkinescolar.ui.theme.TextPrimary

@Composable
fun LiveAttendanceScreen(students: List<StudentAttendance>, onBack: () -> Unit) {
    val onTime = students.count { it.status == AttendanceStatus.OnTime || it.status == AttendanceStatus.Registered }
    val late = students.count { it.status == AttendanceStatus.Late }
    val absent = students.count { it.status == AttendanceStatus.Absent }
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Asistencia en tiempo real", "Monitoreo instantaneo con hora exacta de llegada.", onBack = onBack) }
            item {
                GlassCard(accent = NeonCyan) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(14.dp),
                            shape = CircleShape,
                            color = AttendanceGreen
                        ) {}
                        Spacer(Modifier.width(10.dp))
                        Text("Live dashboard | ultima actualizacion 08:14:05", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricPanel("Puntuales", onTime.toString(), Icons.Rounded.CheckCircle, AttendanceGreen, Modifier.weight(1f))
                    MetricPanel("Tarde", late.toString(), Icons.Rounded.AccessTime, PunctualYellow, Modifier.weight(1f))
                }
            }
            item {
                MetricPanel("Faltas detectadas", absent.toString(), Icons.Rounded.Cancel, AbsenceRed)
            }
            items(students, key = { it.id }) { student ->
                StudentRow(student)
            }
        }
    }
}

@Composable
fun ReportsScreen(students: List<StudentAttendance>, onBack: () -> Unit) {
    val attendanceAverage = students.map { it.attendancePercent }.average().toInt()
    val punctualityAverage = students.map { it.punctualityPercent }.average().toInt()
    val disciplineAverage = students.map { it.disciplineScore }.average().toInt()
    TechFrame {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            item { ScreenHeader("Reportes de asistencia", "Analisis visual de asistencia, puntualidad y disciplina.", onBack = onBack) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    MetricPanel("Asistencia", "$attendanceAverage%", Icons.Rounded.CheckCircle, AttendanceGreen, Modifier.weight(1f))
                    MetricPanel("Puntualidad", "$punctualityAverage%", Icons.Rounded.AccessTime, PunctualYellow, Modifier.weight(1f))
                }
            }
            item {
                MetricPanel("Disciplina / rendimiento", "$disciplineAverage%", Icons.Rounded.Insights, NeonCyan)
            }
            item { BarChart(DemoRepository.weeklyAttendance) }
            item { DonutChart(DemoRepository.distribution) }
            item { SectionTitle("Tabla resumida por alumno") }
            items(students, key = { it.id }) { student ->
                ReportRow(student)
            }
        }
    }
}

@Composable
private fun ReportRow(student: StudentAttendance) {
    val accent = statusColor(student.status)
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.84f),
        contentColor = TextPrimary,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(42.dp),
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.16f),
                    contentColor = accent
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(student.initials, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(student.name, style = MaterialTheme.typography.titleMedium)
                    Text(student.email, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                StatusChip(student.status)
            }
            ReportMetric("Asistencia", student.attendancePercent, AttendanceGreen)
            ReportMetric("Puntualidad", student.punctualityPercent, PunctualYellow)
            ReportMetric("Disciplina", student.disciplineScore, NeonCyan)
        }
    }
}

@Composable
private fun ReportMetric(label: String, value: Int, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, modifier = Modifier.width(92.dp), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Box(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .padding(end = 10.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {}
            Surface(
                modifier = Modifier
                    .fillMaxWidth(value / 100f)
                    .height(8.dp),
                shape = RoundedCornerShape(999.dp),
                color = color
            ) {}
        }
        Text("$value%", style = MaterialTheme.typography.labelLarge, color = color)
    }
}
