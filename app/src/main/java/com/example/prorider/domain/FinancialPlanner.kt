package com.prorider.domain

import kotlin.math.max

object FinancialPlanner {
    fun reservePerKm(totalMaintenanceCost: Double, kilometersCovered: Int): Double {
        if (kilometersCovered <= 0) return totalMaintenanceCost
        return max(0.0, totalMaintenanceCost / kilometersCovered.toDouble())
    }

    fun averageConsumptionKmPerLiter(distanceKm: Double, liters: Double): Double {
        if (liters <= 0.0) return 0.0
        return distanceKm / liters
    }
}
