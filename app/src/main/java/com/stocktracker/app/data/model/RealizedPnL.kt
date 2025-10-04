package com.stocktracker.app.data.model

data class RealizedPnL(
    val stockSymbol: String,
    val stockName: String,
    val totalBoughtQuantity: Int,
    val totalSoldQuantity: Int,
    val totalBuyAmount: Double,
    val totalSellAmount: Double,
    val realizedPnL: Double,
    val realizedPnLPercentage: Double,
    val brokerageAccountId: Long,
    val brokerageAccountName: String
)