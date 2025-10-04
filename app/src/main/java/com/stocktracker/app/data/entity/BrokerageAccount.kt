package com.stocktracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "brokerage_accounts")
data class BrokerageAccount(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val brokerName: String,
    val accountNumber: String,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)