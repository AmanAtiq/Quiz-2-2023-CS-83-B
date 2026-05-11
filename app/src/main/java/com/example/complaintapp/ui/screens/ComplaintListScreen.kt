package com.example.complaintapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.complaintapp.models.Complaint

@Composable
fun ComplaintListScreen(
    complaints: List<Complaint>,
    onComplaintClick: (Complaint) -> Unit,
    onFabClick: () -> Unit
) {
    var activeFilter by remember { mutableStateOf("all") }

    val filteredComplaints = if (activeFilter == "all") {
        complaints
    } else {
        complaints.filter { it.category == activeFilter }
    }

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
            Text(
                text = "My Complaints",
                color = Color(0xFFe2e8f0),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF16213e)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.NotificationsNone,
                    contentDescription = null,
                    tint = Color(0xFF94a3b8),
                    modifier = Modifier.size(13.dp)
                )
            }
        }

        // Search bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = Color(0xFF94a3b8),
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Search complaints...",
                color = Color(0xFF94a3b8),
                fontSize = 11.sp
            )
        }

        // Filter chips
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            val filters = listOf("all" to "All", "IT" to "IT", "Library" to "Library", "Accounts" to "Accounts", "Hostel" to "Hostel")
            items(filters.size) { index ->
                val (filterKey, filterLabel) = filters[index]
                FilterChip(
                    label = filterLabel,
                    isSelected = activeFilter == filterKey,
                    onClick = { activeFilter = filterKey }
                )
            }
        }

        // Complaints list
        if (filteredComplaints.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 60.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFFe2e8f0)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = Color(0xFF818cf8),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No complaints here yet",
                        color = Color(0xFF94a3b8),
                        fontSize = 11.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 10.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp),
                contentPadding = PaddingValues(bottom = 60.dp)
            ) {
                items(filteredComplaints) { complaint ->
                    ComplaintCard(complaint = complaint, onClick = { onComplaintClick(complaint) })
                }
            }
        }

        // Bottom navigation bar
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White),
            containerColor = Color.White
        ) {
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFF1a1a2e)
                    )
                },
                label = { Text("Home", fontSize = 9.sp, color = Color(0xFF1a1a2e)) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.White
                )
            )
            NavigationBarItem(
                selected = false,
                onClick = onFabClick,
                icon = {
                    Icon(
                        imageVector = Icons.Default.AddCircleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFF94a3b8)
                    )
                },
                label = { Text("New", fontSize = 9.sp, color = Color(0xFF94a3b8)) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.White
                )
            )
            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFF94a3b8)
                    )
                },
                label = { Text("Profile", fontSize = 9.sp, color = Color(0xFF94a3b8)) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.White
                )
            )
        }
    }

    // FAB
    FloatingActionButton(
        onClick = onFabClick,
        modifier = Modifier
            .padding(14.dp)
            .size(42.dp),
        containerColor = Color(0xFF1a1a2e),
        contentColor = Color(0xFFe2e8f0)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add complaint",
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
fun FilterChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    val bgColor = if (isSelected) Color(0xFF1a1a2e) else Color.White
    val textColor = if (isSelected) Color(0xFFe2e8f0) else Color(0xFF64748b)
    val borderColor = if (isSelected) Color(0xFF1a1a2e) else Color(0xFFe2e8f0)

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ComplaintCard(complaint: Complaint, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 11.dp)
    ) {
        Column {
            Text(
                text = complaint.title,
                color = Color(0xFF1e293b),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = complaint.name,
                color = Color(0xFF64748b),
                fontSize = 10.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = complaint.roll,
                    color = Color(0xFF94a3b8),
                    fontSize = 10.sp
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    TagBadge(label = complaint.category, type = complaint.category)
                    TagBadge(label = complaint.priority, type = "priority_${complaint.priority}")
                }
            }
        }
    }
}

@Composable
fun TagBadge(label: String, type: String) {
    val (bgColor, textColor) = when (type) {
        "IT" -> Color(0xFFe2e8f0) to Color(0xFF3730a3)
        "Library" -> Color(0xFFecfdf5) to Color(0xFF065f46)
        "Accounts" -> Color(0xFFfef3c7) to Color(0xFF92400e)
        "Hostel" -> Color(0xFFfce7f3) to Color(0xFF9d174d)
        "Transport" -> Color(0xFFeff6ff) to Color(0xFF1d4ed8)
        "Examination" -> Color(0xFFfffbeb) to Color(0xFFb45309)
        "Cafeteria" -> Color(0xFFfffbeb) to Color(0xFFb45309)
        "Administration" -> Color(0xFFf1f5f9) to Color(0xFF475569)
        "priority_Urgent" -> Color(0xFFfef2f2) to Color(0xFFb91c1c)
        "priority_High" -> Color(0xFFfff1ee) to Color(0xFF9a3412)
        "priority_Medium" -> Color(0xFFfffbeb) to Color(0xFFb45309)
        "priority_Low" -> Color(0xFFeff6ff) to Color(0xFF1d4ed8)
        else -> Color(0xFFf1f5f9) to Color(0xFF475569)
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .padding(horizontal = 7.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
