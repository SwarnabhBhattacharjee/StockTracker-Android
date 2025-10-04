package com.stocktracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: CategoryType,
    val description: String? = null,
    val defaultRate: Double? = null, // For percentage-based charges/taxes
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

enum class CategoryType {
    TAX,
    CHARGE
}