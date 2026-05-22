package com.alansanchez.checkinescolar.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alansanchez.checkinescolar.data.demo.AttendanceDistribution
import com.alansanchez.checkinescolar.data.demo.AttendanceStatus
import com.alansanchez.checkinescolar.data.demo.SchoolClass
import com.alansanchez.checkinescolar.data.demo.StudentAttendance
import com.alansanchez.checkinescolar.data.demo.WeeklyAttendance
import com.alansanchez.checkinescolar.ui.theme.AbsenceRed
import com.alansanchez.checkinescolar.ui.theme.AttendanceGreen
import com.alansanchez.checkinescolar.ui.theme.DeepSpace
import com.alansanchez.checkinescolar.ui.theme.ElectricBlue
import com.alansanchez.checkinescolar.ui.theme.Midnight
import com.alansanchez.checkinescolar.ui.theme.NeonCyan
import com.alansanchez.checkinescolar.ui.theme.PanelHigh
import com.alansanchez.checkinescolar.ui.theme.PunctualYellow
import com.alansanchez.checkinescolar.ui.theme.TextPrimary
import com.alansanchez.checkinescolar.ui.theme.TextMuted

@Composable
fun TechFrame(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepSpace, Midnight, PanelHigh)))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val grid = 38.dp.toPx()
            var x = 0f
            while (x <= size.width) {
                drawLine(
                    color = TextMuted.copy(alpha = 0.08f),
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 1f
                )
                x += grid
            }
            var y = 0f
            while (y <= size.height) {
                drawLine(
                    color = TextMuted.copy(alpha = 0.06f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f
                )
                y += grid
            }
            drawLine(
                color = TextMuted.copy(alpha = 0.14f),
                start = Offset(0f, size.height * 0.18f),
                end = Offset(size.width, size.height * 0.1f),
                strokeWidth = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 14.dp),
        ) {
            CompositionLocalProvider(LocalContentColor provides TextPrimary) {
                content()
            }
        }
    }
}

@Composable
fun ScreenHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Volver",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(Modifier.width(8.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Row(content = actions)
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    accent: Color = NeonCyan,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(22.dp)
    val colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = TextPrimary
    )
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.78f))
    if (onClick == null) {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = shape,
            colors = colors,
            border = border,
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    } else {
        Card(
            onClick = onClick,
            modifier = modifier.fillMaxWidth(),
            shape = shape,
            colors = colors,
            border = border,
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    }
}

@Composable
fun SectionTitle(title: String, subtitle: String? = null, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(text = title, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
        if (subtitle != null) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MetricPanel(
    label: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier, accent = accent) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = accent.copy(alpha = 0.16f),
                contentColor = accent
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = label, modifier = Modifier.size(23.dp))
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun QuickActionTile(
    label: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    GlassCard(modifier = modifier, accent = accent, onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(26.dp))
            Spacer(Modifier.width(12.dp))
            Text(text = label, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun StatusChip(status: AttendanceStatus, modifier: Modifier = Modifier) {
    val color = statusColor(status)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = color.copy(alpha = 0.14f),
        contentColor = color,
        border = BorderStroke(1.dp, color.copy(alpha = 0.38f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(statusIcon(status), contentDescription = status.label, modifier = Modifier.size(16.dp))
            Text(text = status.label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun ClassCard(classItem: SchoolClass, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    val accent = Color(classItem.accentColor)
    GlassCard(modifier = modifier, accent = accent, onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(52.dp),
                shape = RoundedCornerShape(16.dp),
                color = accent.copy(alpha = 0.15f),
                contentColor = accent
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.School, contentDescription = "Clase", modifier = Modifier.size(28.dp))
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(classItem.subject, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${classItem.days.joinToString()} | ${classItem.startTime}-${classItem.endTime} | ${classItem.room}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        ProgressTrack(
            value = classItem.attendanceRate / 100f,
            accent = accent,
            label = "${classItem.presentNow}/${classItem.totalStudents} presentes ahora"
        )
    }
}

@Composable
fun StudentRow(student: StudentAttendance, modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier, accent = statusColor(student.status)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = statusColor(student.status).copy(alpha = 0.16f),
                contentColor = statusColor(student.status)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(student.initials, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(student.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    student.email,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    "Llegada: ${student.arrivalTime}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            StatusChip(student.status)
        }
    }
}

@Composable
fun ProgressTrack(value: Float, accent: Color, label: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("${(value * 100).toInt()}%", style = MaterialTheme.typography.labelLarge, color = accent)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(value.coerceIn(0f, 1f))
                    .height(8.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Brush.horizontalGradient(listOf(accent.copy(alpha = 0.65f), accent)))
            )
        }
    }
}

@Composable
fun DemoQrCode(token: String, modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .size(236.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .border(10.dp, Color.White, RoundedCornerShape(24.dp))
    ) {
        val cells = 25
        val cell = size.minDimension / cells
        val seed = token.hashCode()

        fun finder(row: Int, col: Int) {
            val left = col * cell
            val top = row * cell
            drawRoundRect(Color.Black, Offset(left, top), Size(cell * 7, cell * 7), CornerRadius(cell, cell))
            drawRoundRect(Color.White, Offset(left + cell, top + cell), Size(cell * 5, cell * 5), CornerRadius(cell * 0.55f, cell * 0.55f))
            drawRoundRect(Color.Black, Offset(left + cell * 2, top + cell * 2), Size(cell * 3, cell * 3), CornerRadius(cell * 0.35f, cell * 0.35f))
        }

        finder(0, 0)
        finder(0, 18)
        finder(18, 0)

        for (row in 0 until cells) {
            for (col in 0 until cells) {
                val inFinder = (row < 8 && col < 8) || (row < 8 && col > 16) || (row > 16 && col < 8)
                if (!inFinder) {
                    val active = ((row * 31 + col * 17 + seed) and 0x7) in 0..2
                    if (active) {
                        drawRoundRect(
                            color = Color.Black,
                            topLeft = Offset(col * cell + cell * 0.16f, row * cell + cell * 0.16f),
                            size = Size(cell * 0.68f, cell * 0.68f),
                            cornerRadius = CornerRadius(cell * 0.18f, cell * 0.18f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BarChart(data: List<WeeklyAttendance>, modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier, accent = NeonCyan) {
        Text("Asistencia semanal", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(156.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            data.forEach { item ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${item.percent}%", style = MaterialTheme.typography.labelLarge, color = NeonCyan)
                    Spacer(Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .height((item.percent * 1.1f).dp)
                            .width(26.dp)
                            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
                            .background(Brush.verticalGradient(listOf(NeonCyan, ElectricBlue)))
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(item.day, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun DonutChart(data: List<AttendanceDistribution>, modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier, accent = AttendanceGreen) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Canvas(modifier = Modifier.size(136.dp)) {
                var start = -90f
                data.forEach { item ->
                    val sweep = item.percent / 100f * 360f
                    drawArc(
                        color = Color(item.color),
                        startAngle = start,
                        sweepAngle = sweep,
                        useCenter = false,
                        style = Stroke(width = 22.dp.toPx())
                    )
                    start += sweep
                }
                drawCircle(Color.White.copy(alpha = 0.07f), radius = size.minDimension / 2.8f)
            }
            Spacer(Modifier.width(18.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Distribucion", style = MaterialTheme.typography.titleMedium)
                data.forEach { item ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Color(item.color))
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("${item.label} ${item.percent}%", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun statusColor(status: AttendanceStatus): Color = when (status) {
    AttendanceStatus.Registered -> AttendanceGreen
    AttendanceStatus.Pending -> MaterialTheme.colorScheme.onSurfaceVariant
    AttendanceStatus.OnTime -> AttendanceGreen
    AttendanceStatus.Late -> PunctualYellow
    AttendanceStatus.Absent -> AbsenceRed
}

fun statusIcon(status: AttendanceStatus): ImageVector = when (status) {
    AttendanceStatus.Registered -> Icons.Rounded.CheckCircle
    AttendanceStatus.Pending -> Icons.Rounded.Info
    AttendanceStatus.OnTime -> Icons.Rounded.CheckCircle
    AttendanceStatus.Late -> Icons.Rounded.AccessTime
    AttendanceStatus.Absent -> Icons.Rounded.Cancel
}
