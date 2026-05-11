package com.example.complaintapp.models

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Complaint(
    val id: Long,
    val name: String,
    val roll: String,
    val title: String,
    val category: String,
    val priority: String,
    val description: String,
    val status: String,
    val date: String
)

enum class Category {
    IT, Library, Transport, Hostel, Accounts, Examination, Cafeteria, Administration
}

enum class Priority {
    Low, Medium, High, Urgent
}

enum class Status {
    Pending, Resolved
}

fun getInitialComplaints(): List<Complaint> = listOf(
    Complaint(
        id = 1,
        name = "Ali Ahmed",
        roll = "BSCS-101",
        title = "Wi-Fi not working in Lab 2",
        category = "IT",
        priority = "High",
        description = "Internet has been down in Lab 2 since Monday morning. All computers affected.",
        status = "Pending",
        date = "May 11, 2026"
    ),
    Complaint(
        id = 2,
        name = "Sara Khan",
        roll = "BSCS-204",
        title = "Library card access denied",
        category = "Library",
        priority = "Medium",
        description = "My library card is not scanning properly at the entrance gate.",
        status = "Resolved",
        date = "May 10, 2026"
    ),
    Complaint(
        id = 3,
        name = "Umar Farooq",
        roll = "BSCS-312",
        title = "Fee challan generation error",
        category = "Accounts",
        priority = "Urgent",
        description = "Cannot generate fee challan for this semester. Portal shows an error.",
        status = "Pending",
        date = "May 9, 2026"
    ),
    Complaint(
        id = 4,
        name = "Hira Baig",
        roll = "BSCS-118",
        title = "Hostel water shortage",
        category = "Hostel",
        priority = "High",
        description = "No water supply in Block C hostel since last night.",
        status = "Pending",
        date = "May 8, 2026"
    )
)

fun getCurrentDate(): String {
    val formatter = SimpleDateFormat("MMM d, yyyy", Locale.US)
    return formatter.format(Date())
}
