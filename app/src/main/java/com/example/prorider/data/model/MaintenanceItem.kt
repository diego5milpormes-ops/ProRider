package com.prorider.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "maintenance_items",
    foreignKeys = [
        ForeignKey(
            entity = Motorcycle::class,
            parentColumns = ["id"],
            childColumns = ["motorcycleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("motorcycleId")]
)
data class MaintenanceItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val motorcycleId: Long,
    val name: String,
    val intervalKm: Int,
    val lastChangeKm: Int,
    val marketplaceHint: String
) {
    fun remainingKm(currentKm: Int): Int = intervalKm - (currentKm - lastChangeKm)
}
