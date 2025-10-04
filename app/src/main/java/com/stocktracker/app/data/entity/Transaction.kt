package com.stocktracker.app.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = Stock::class,
            parentColumns = ["symbol"],
            childColumns = ["stockSymbol"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BrokerageAccount::class,
            parentColumns = ["id"],
            childColumns = ["brokerageAccountId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["stockSymbol"]),
        Index(value = ["brokerageAccountId"]),
        Index(value = ["transactionDate"])
    ]
)
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val stockSymbol: String,
    val brokerageAccountId: Long,
    val transactionType: TransactionType,
    val quantity: Int,
    val pricePerShare: Double,
    val transactionDate: Long,
    val totalAmount: Double, // quantity * pricePerShare + charges - taxes
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class TransactionType {
    BUY,
    SELL
}