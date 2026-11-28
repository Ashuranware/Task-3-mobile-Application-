package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "enquiries")
data class EnquiryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val farmerName: String,
    val farmerMobile: String,
    val selectedCrop: String,
    val productIdsCsv: String,
    val productNamesSummary: String,
    val itemCount: Int,
    val estimatedSampleTotalInr: Int,
    val notes: String,
    val status: String,
    val createdAtMillis: Long,
    val isSampleSeed: Boolean = false
)
