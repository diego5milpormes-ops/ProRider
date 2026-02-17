package com.prorider.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.prorider.data.model.FuelLog
import com.prorider.data.model.MaintenanceItem
import com.prorider.data.model.Motorcycle
import kotlinx.coroutines.flow.Flow

@Dao
interface ProRiderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMotorcycle(motorcycle: Motorcycle): Long

    @Query("SELECT * FROM motorcycles ORDER BY id DESC LIMIT 1")
    fun observeCurrentMotorcycle(): Flow<Motorcycle?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFuelLog(fuelLog: FuelLog)

    @Query("SELECT * FROM fuel_logs WHERE motorcycleId = :motorcycleId ORDER BY dateIso DESC")
    fun observeFuelLogs(motorcycleId: Long): Flow<List<FuelLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMaintenanceItem(item: MaintenanceItem)

    @Query("SELECT * FROM maintenance_items WHERE motorcycleId = :motorcycleId")
    fun observeMaintenanceItems(motorcycleId: Long): Flow<List<MaintenanceItem>>
}
