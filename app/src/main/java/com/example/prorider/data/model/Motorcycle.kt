package com.prorider.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "motorcycles")
data class Motorcycle(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nickname: String,
    val model: String,
    val year: Int,
    val plate: String,
    val currentKm: Int,
    val insurancePhone: String?,
    val originCity: String,
    val destinationCity: String
)
