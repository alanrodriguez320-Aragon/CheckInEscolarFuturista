package com.alansanchez.checkinescolar.data.demo

object DemoRepository {
    val teacher = DemoUser(
        name = "Prof. VICTOR HUGO M.B",
        email = "victor.hugo@colegio.edu.mx",
        initials = "VH",
        role = UserRole.Teacher
    )

    val student = DemoUser(
        name = "Alan Rodriguez",
        email = "alan.rodriguez@alumnos.edu.mx",
        initials = "AR",
        role = UserRole.Student
    )

    val classes = listOf(
        SchoolClass(
            id = "math-iv",
            subject = "Matematicas IV",
            room = "Aula B-204",
            teacherName = teacher.name,
            days = listOf("Lun", "Mie", "Vie"),
            startTime = "08:00",
            endTime = "09:30",
            toleranceMinutes = 10,
            totalStudents = 34,
            presentNow = 29,
            attendanceRate = 91,
            qrToken = "CHK-MAT-204-08",
            accentColor = 0xFF00D9FF
        ),
        SchoolClass(
            id = "physics",
            subject = "Fisica Aplicada",
            room = "Lab 3",
            teacherName = "Dr. Samuel Ibarra",
            days = listOf("Mar", "Jue"),
            startTime = "10:00",
            endTime = "11:30",
            toleranceMinutes = 8,
            totalStudents = 28,
            presentNow = 24,
            attendanceRate = 86,
            qrToken = "CHK-FIS-LAB3-10",
            accentColor = 0xFF5F7CFF
        ),
        SchoolClass(
            id = "history",
            subject = "Historia Digital",
            room = "Aula C-112",
            teacherName = "Mtra. Paola Ruiz",
            days = listOf("Lun", "Jue"),
            startTime = "12:00",
            endTime = "13:15",
            toleranceMinutes = 5,
            totalStudents = 31,
            presentNow = 27,
            attendanceRate = 88,
            qrToken = "CHK-HIS-C112-12",
            accentColor = 0xFF2BE4A8
        )
    )

    val students = listOf(
        StudentAttendance("1", "Renata Soto", "renata.soto@alumnos.edu.mx", "RS", AttendanceStatus.OnTime, "07:58", 96, 94, 98),
        StudentAttendance("2", "Diego Luna", "diego.luna@alumnos.edu.mx", "DL", AttendanceStatus.Late, "08:11", 87, 72, 81),
        StudentAttendance("3", "Camila Torres", "camila.torres@alumnos.edu.mx", "CT", AttendanceStatus.OnTime, "08:02", 94, 91, 95),
        StudentAttendance("4", "Mateo Salas", "mateo.salas@alumnos.edu.mx", "MS", AttendanceStatus.Pending, "--:--", 79, 68, 76),
        StudentAttendance("5", "Sofia Ortega", "sofia.ortega@alumnos.edu.mx", "SO", AttendanceStatus.Registered, "07:54", 98, 97, 99),
        StudentAttendance("6", "Luis Navarro", "luis.navarro@alumnos.edu.mx", "LN", AttendanceStatus.Absent, "--:--", 66, 58, 61),
        StudentAttendance("7", "Valentina Vega", "valentina.vega@alumnos.edu.mx", "VV", AttendanceStatus.OnTime, "08:04", 92, 88, 90),
        StudentAttendance("8", "Emiliano Rios", "emiliano.rios@alumnos.edu.mx", "ER", AttendanceStatus.Late, "08:14", 83, 70, 78)
    )

    val weeklyBlocks = listOf(
        WeeklyClassBlock("Lun", "Matematicas IV", "08:00 - 09:30", "B-204", 10, 0xFF00D9FF),
        WeeklyClassBlock("Lun", "Historia Digital", "12:00 - 13:15", "C-112", 5, 0xFF2BE4A8),
        WeeklyClassBlock("Mar", "Fisica Aplicada", "10:00 - 11:30", "Lab 3", 8, 0xFF5F7CFF),
        WeeklyClassBlock("Mie", "Matematicas IV", "08:00 - 09:30", "B-204", 10, 0xFF00D9FF),
        WeeklyClassBlock("Jue", "Fisica Aplicada", "10:00 - 11:30", "Lab 3", 8, 0xFF5F7CFF),
        WeeklyClassBlock("Jue", "Historia Digital", "12:00 - 13:15", "C-112", 5, 0xFF2BE4A8),
        WeeklyClassBlock("Vie", "Matematicas IV", "08:00 - 09:30", "B-204", 10, 0xFF00D9FF)
    )

    val weeklyAttendance = listOf(
        WeeklyAttendance("L", 94),
        WeeklyAttendance("M", 86),
        WeeklyAttendance("M", 91),
        WeeklyAttendance("J", 88),
        WeeklyAttendance("V", 96)
    )

    val distribution = listOf(
        AttendanceDistribution("Puntuales", 55, 0xFF2BE4A8),
        AttendanceDistribution("Tarde", 25, 0xFFFFD166),
        AttendanceDistribution("Faltas", 15, 0xFFFF5C7A),
        AttendanceDistribution("Pendientes", 5, 0xFF7D8DA6)
    )
}
