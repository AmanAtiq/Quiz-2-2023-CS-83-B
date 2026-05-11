package com.example.complaintapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.complaintapp.models.Complaint

@Composable
fun ComplaintDetailScreen(
    complaint: Complaint,
    onNavigateBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFf6f7fb))
    ) {
        // Dark hero section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1a1a2e))
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFF94a3b8),
                        modifier = Modifier.size(15.dp)
                    )
                }
                Text(
                    text = "Complaint Detail",
                    color = Color(0xFF64748b),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Badges
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                TagBadge(label = complaint.category, type = complaint.category)
                TagBadge(label = complaint.priority, type = "priority_${complaint.priority}")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = complaint.title,
                color = Color(0xFFe2e8f0),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 1.4.sp
            )
        }

        // Detail card
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 16.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White)
                        .padding(14.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(0.dp)
                    ) {
                        DetailRow("Student", complaint.name)
                        DetailRow("Roll No", complaint.roll)
                        DetailRow("Category", complaint.category)
                        DetailRow("Priority", complaint.priority)
                        DetailRow("Status", complaint.status)
                        DetailRow("Submitted", complaint.date)

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Description".uppercase(),
                            color = Color(0xFF94a3b8),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 0.05.sp
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = complaint.description,
                            color = Color(0xFF475569),
                            fontSize = 11.sp,
                            lineHeight = 1.6.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label.uppercase(),
                color = Color(0xFF94a3b8),
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.05.sp
            )
            Text(
                text = value,
                color = Color(0xFF334155),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                textAlign = androidx.compose.ui.text.style.TextAlign.End,
                modifier = Modifier.fillMaxWidth(0.5f)
            )
        }
        if (label != "Submitted") {
            Divider(
                color = Color(0xFFf1f5f9),
                thickness = 0.5.dp
            )
        }
    }
}
