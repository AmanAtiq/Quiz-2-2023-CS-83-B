package com.example.complaintapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.complaintapp.models.Complaint
import com.example.complaintapp.models.getCurrentDate
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ComplaintFormScreen(
    onNavigateBack: () -> Unit,
    onSubmitSuccess: (Complaint) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var roll by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isSubmitting by remember { mutableStateOf(false) }
    var toastMessage by remember { mutableStateOf("") }
    var showToast by remember { mutableStateOf(false) }
    var isError by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val categories = listOf("IT", "Library", "Transport", "Hostel", "Accounts", "Examination", "Cafeteria", "Administration")
    val priorities = listOf("Low", "Medium", "High", "Urgent")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFf6f7fb))
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1a1a2e))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack, modifier = Modifier.size(28.dp)) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFFe2e8f0),
                    modifier = Modifier.size(15.dp)
                )
            }
            Text(
                text = "Register Complaint",
                color = Color(0xFFe2e8f0),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.size(28.dp))
        }

        // Form fields
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            item {
                FormField(
                    label = "Student Name",
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "e.g. Ali Ahmed"
                )
            }
            item {
                FormField(
                    label = "Roll Number",
                    value = roll,
                    onValueChange = { roll = it },
                    placeholder = "e.g. BSCS-101"
                )
            }
            item {
                FormField(
                    label = "Complaint Title",
                    value = title,
                    onValueChange = { title = it },
                    placeholder = "Short title..."
                )
            }
            item {
                FormDropdown(
                    label = "Category",
                    value = category,
                    options = categories,
                    onSelect = { category = it }
                )
            }
            item {
                FormDropdown(
                    label = "Priority",
                    value = priority,
                    options = priorities,
                    onSelect = { priority = it }
                )
            }
            item {
                FormTextArea(
                    label = "Description",
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Describe the issue..."
                )
            }
            item {
                Button(
                    onClick = {
                        when {
                            name.isBlank() || roll.isBlank() || title.isBlank() -> {
                                toastMessage = "Fill in name, roll & title"
                                isError = true
                                showToast = true
                            }
                            category.isEmpty() -> {
                                toastMessage = "Select a category"
                                isError = true
                                showToast = true
                            }
                            priority.isEmpty() -> {
                                toastMessage = "Select a priority"
                                isError = true
                                showToast = true
                            }
                            description.isBlank() -> {
                                toastMessage = "Add a description"
                                isError = true
                                showToast = true
                            }
                            else -> {
                                isSubmitting = true
                                coroutineScope.launch {
                                    delay(900)
                                    val newComplaint = Complaint(
                                        id = System.currentTimeMillis(),
                                        name = name,
                                        roll = roll,
                                        title = title,
                                        category = category,
                                        priority = priority,
                                        description = description,
                                        status = "Pending",
                                        date = getCurrentDate()
                                    )
                                    onSubmitSuccess(newComplaint)
                                    isSubmitting = false
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(top = 2.dp),
                    enabled = !isSubmitting,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1a1a2e),
                        disabledContainerColor = Color(0xFF94a3b8)
                    )
                ) {
                    Text(
                        text = if (isSubmitting) "Submitting..." else "Submit Complaint",
                        color = Color(0xFFe2e8f0),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }

    // Toast
    if (showToast) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isError) Color(0xFF7f1d1d) else Color(0xFF1a1a2e)
                    )
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF4ade80),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = toastMessage,
                        color = Color(0xFFe2e8f0),
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Column {
        Text(
            text = label.uppercase(),
            color = Color(0xFF94a3b8),
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.06.sp,
            modifier = Modifier.padding(bottom = 3.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 11.sp) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4a6fa5),
                unfocusedBorderColor = Color(0xFFe2e8f0)
            ),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp)
        )
    }
}

@Composable
fun FormDropdown(
    label: String,
    value: String,
    options: List<String>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(
            text = label.uppercase(),
            color = Color(0xFF94a3b8),
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.06.sp,
            modifier = Modifier.padding(bottom = 3.dp)
        )
        Box {
            TextButton(
                onClick = { expanded = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(Color.White),
                colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFF1e293b))
            ) {
                Text(
                    text = if (value.isEmpty()) "Select ${label.lowercase()}" else value,
                    fontSize = 11.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Start
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, fontSize = 11.sp) },
                        onClick = {
                            onSelect(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FormTextArea(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Column {
        Text(
            text = label.uppercase(),
            color = Color(0xFF94a3b8),
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.06.sp,
            modifier = Modifier.padding(bottom = 3.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 11.sp) },
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF4a6fa5),
                unfocusedBorderColor = Color(0xFFe2e8f0)
            ),
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp)
        )
    }
}
