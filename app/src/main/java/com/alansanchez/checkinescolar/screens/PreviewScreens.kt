package com.alansanchez.checkinescolar.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.alansanchez.checkinescolar.data.demo.DemoRepository
import com.alansanchez.checkinescolar.ui.theme.CheckInEscolarTheme

@Preview(name = "Splash futurista", widthDp = 390, heightDp = 844, showBackground = true)
@Composable
private fun SplashPreview() {
    CheckInEscolarTheme {
        SplashScreen(onContinue = {})
    }
}

@Preview(name = "Seleccion de rol", widthDp = 390, heightDp = 844, showBackground = true)
@Composable
private fun RoleSelectionPreview() {
    CheckInEscolarTheme {
        RoleSelectionScreen(onStudent = {}, onTeacher = {})
    }
}

@Preview(name = "Dashboard profesor", widthDp = 390, heightDp = 844, showBackground = true)
@Composable
private fun TeacherDashboardPreview() {
    CheckInEscolarTheme {
        TeacherDashboardScreen(
            classes = DemoRepository.classes,
            onCreateClass = {},
            onQr = {},
            onRegistry = {},
            onSchedule = {},
            onLive = {},
            onReports = {}
        )
    }
}

@Preview(name = "Panel alumno", widthDp = 390, heightDp = 844, showBackground = true)
@Composable
private fun StudentDashboardPreview() {
    CheckInEscolarTheme {
        StudentDashboardScreen(
            classes = DemoRepository.classes,
            onScanQr = {},
            onReports = {}
        )
    }
}

@Preview(name = "Reportes", widthDp = 390, heightDp = 844, showBackground = true)
@Composable
private fun ReportsPreview() {
    CheckInEscolarTheme {
        ReportsScreen(students = DemoRepository.students, onBack = {})
    }
}
