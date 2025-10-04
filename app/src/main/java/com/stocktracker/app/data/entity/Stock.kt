package com.stocktracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stocks")
data class Stock(
    @PrimaryKey
    val symbol: String,
    val name: String,
    val sector: String? = null,
    val exchange: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)