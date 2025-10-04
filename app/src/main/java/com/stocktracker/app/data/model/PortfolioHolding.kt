package com.stocktracker.app.data.model

data class PortfolioHolding(
    val stockSymbol: String,
    val stockName: String,
    val totalQuantity: Int,
    val averagePrice: Double,
    val totalInvestment: Double,
    val currentPrice: Double? = null,
    val currentValue: Double? = null,
    val unrealizedPnL: Double? = null,
    val unrealizedPnLPercentage: Double? = null
)