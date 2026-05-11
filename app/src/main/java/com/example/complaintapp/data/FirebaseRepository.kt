package com.example.complaintapp.data

import com.example.complaintapp.models.Complaint
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    private val db = FirebaseFirestore.getInstance()
    private val complaintsCollection = db.collection("complaints")

    suspend fun getComplaints(): List<Complaint> = try {
        val snapshot = complaintsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .get()
            .await()
        snapshot.documents.mapNotNull { doc ->
            try {
                Complaint(
                    id = doc.getLong("id") ?: System.currentTimeMillis(),
                    name = doc.getString("name") ?: "",
                    roll = doc.getString("roll") ?: "",
                    title = doc.getString("title") ?: "",
                    category = doc.getString("category") ?: "",
                    priority = doc.getString("priority") ?: "",
                    description = doc.getString("description") ?: "",
                    status = doc.getString("status") ?: "Pending",
                    date = doc.getString("date") ?: ""
                )
            } catch (e: Exception) {
                null
            }
        }
    } catch (e: Exception) {
        emptyList()
    }

    suspend fun addComplaint(complaint: Complaint): Boolean = try {
        complaintsCollection.document(complaint.id.toString()).set(
            mapOf(
                "id" to complaint.id,
                "name" to complaint.name,
                "roll" to complaint.roll,
                "title" to complaint.title,
                "category" to complaint.category,
                "priority" to complaint.priority,
                "description" to complaint.description,
                "status" to complaint.status,
                "date" to complaint.date,
                "createdAt" to System.currentTimeMillis()
            )
        ).await()
        true
    } catch (e: Exception) {
        false
    }
}
