package com.alansanchez.checkinescolar.data.demo

enum class UserRole {
    Student,
    Teacher
}

enum class AttendanceStatus(val label: String) {
    Registered("Registrado"),
    Pending("Pendiente"),
    OnTime("Puntual"),
    Late("Tarde"),
    Absent("Falta")
}

data class DemoUser(
    val name: String,
    val email: String,
    val initials: String,
    val role: UserRole
)

data class SchoolClass(
    val id: String,
    val subject: String,
    val room: String,
    val teacherName: String,
    val days: List<String>,
    val startTime: String,
    val endTime: String,
    val toleranceMinutes: Int,
    val totalStudents: Int,
    val presentNow: Int,
    val attendanceRate: Int,
    val qrToken: String,
    val accentColor: Long
)

data class StudentAttendance(
    val id: String,
    val name: String,
    val email: String,
    val initials: String,
    val status: AttendanceStatus,
    val arrivalTime: String,
    val attendancePercent: Int,
    val punctualityPercent: Int,
    val disciplineScore: Int
)

data class WeeklyClassBlock(
    val day: String,
    val subject: String,
    val timeRange: String,
    val room: String,
    val toleranceMinutes: Int,
    val accentColor: Long
)

data class WeeklyAttendance(
    val day: String,
    val percent: Int
)

data class AttendanceDistribution(
    val label: String,
    val percent: Int,
    val color: Long
)
