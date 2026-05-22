package com.alansanchez.checkinescolar.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alansanchez.checkinescolar.data.demo.DemoRepository
import com.alansanchez.checkinescolar.screens.CreateClassScreen
import com.alansanchez.checkinescolar.screens.GpsValidationScreen
import com.alansanchez.checkinescolar.screens.LiveAttendanceScreen
import com.alansanchez.checkinescolar.screens.LoginScreen
import com.alansanchez.checkinescolar.screens.QrCodeScreen
import com.alansanchez.checkinescolar.screens.ReportsScreen
import com.alansanchez.checkinescolar.screens.RoleSelectionScreen
import com.alansanchez.checkinescolar.screens.ScheduleScreen
import com.alansanchez.checkinescolar.screens.SplashScreen
import com.alansanchez.checkinescolar.screens.StudentDashboardScreen
import com.alansanchez.checkinescolar.screens.StudentRegistryScreen
import com.alansanchez.checkinescolar.screens.TeacherDashboardScreen

object Routes {
    const val Splash = "splash"
    const val Login = "login"
    const val Role = "role"
    const val TeacherDashboard = "teacher_dashboard"
    const val CreateClass = "create_class"
    const val Qr = "qr"
    const val Registry = "registry"
    const val Schedule = "schedule"
    const val StudentDashboard = "student_dashboard"
    const val Live = "live"
    const val Reports = "reports"
    const val Gps = "gps"
}

@Composable
fun CheckInApp() {
    val navController = rememberNavController()
    val classes = remember {
        mutableStateListOf(*DemoRepository.classes.toTypedArray())
    }
    val students = remember { DemoRepository.students }

    NavHost(
        navController = navController,
        startDestination = Routes.Splash
    ) {
        composable(Routes.Splash) {
            SplashScreen(
                onContinue = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.Login) {
            LoginScreen(
                onGoogleLogin = {
                    navController.navigate(Routes.Role) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.Role) {
            RoleSelectionScreen(
                onStudent = {
                    navController.navigate(Routes.StudentDashboard) {
                        launchSingleTop = true
                    }
                },
                onTeacher = {
                    navController.navigate(Routes.TeacherDashboard) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.TeacherDashboard) {
            TeacherDashboardScreen(
                classes = classes,
                onCreateClass = { navController.navigate(Routes.CreateClass) },
                onQr = { navController.navigate(Routes.Qr) },
                onRegistry = { navController.navigate(Routes.Registry) },
                onSchedule = { navController.navigate(Routes.Schedule) },
                onLive = { navController.navigate(Routes.Live) },
                onReports = { navController.navigate(Routes.Reports) }
            )
        }
        composable(Routes.CreateClass) {
            CreateClassScreen(
                onBack = { navController.popBackStack() },
                onSave = { newClass ->
                    classes.add(0, newClass)
                    navController.navigate(Routes.TeacherDashboard) {
                        popUpTo(Routes.TeacherDashboard) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.Qr) {
            QrCodeScreen(classes = classes, onBack = { navController.popBackStack() })
        }
        composable(Routes.Registry) {
            StudentRegistryScreen(students = students, onBack = { navController.popBackStack() })
        }
        composable(Routes.Schedule) {
            ScheduleScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.StudentDashboard) {
            StudentDashboardScreen(
                classes = classes,
                onScanQr = { navController.navigate(Routes.Gps) },
                onReports = { navController.navigate(Routes.Reports) }
            )
        }
        composable(Routes.Gps) {
            GpsValidationScreen(
                onBack = { navController.popBackStack() },
                onValidated = {
                    navController.navigate(Routes.StudentDashboard) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.Live) {
            LiveAttendanceScreen(students = students, onBack = { navController.popBackStack() })
        }
        composable(Routes.Reports) {
            ReportsScreen(students = students, onBack = { navController.popBackStack() })
        }
    }
}
