package com.prorider.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.prorider.data.model.FuelLog
import com.prorider.data.model.MaintenanceItem
import com.prorider.data.model.Motorcycle

@Database(
    entities = [Motorcycle::class, FuelLog::class, MaintenanceItem::class],
    version = 1,
    exportSchema = true
)
abstract class ProRiderDatabase : RoomDatabase() {
    abstract fun proriderDao(): ProRiderDao
}
