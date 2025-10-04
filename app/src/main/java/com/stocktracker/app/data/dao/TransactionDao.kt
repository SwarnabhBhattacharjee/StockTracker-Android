package com.stocktracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.stocktracker.app.data.entity.Transaction
import com.stocktracker.app.data.entity.TransactionType
import com.stocktracker.app.data.model.PortfolioHolding
import com.stocktracker.app.data.model.RealizedPnL

@Dao
interface TransactionDao {
    
    @Query("SELECT * FROM transactions ORDER BY transactionDate DESC")
    fun getAllTransactions(): LiveData<List<Transaction>>
    
    @Query("SELECT * FROM transactions ORDER BY transactionDate DESC")
    suspend fun getAllTransactionsList(): List<Transaction>
    
    @Query("SELECT * FROM transactions WHERE id = :id LIMIT 1")
    suspend fun getTransaction(id: Long): Transaction?
    
    @Query("SELECT * FROM transactions WHERE stockSymbol = :symbol ORDER BY transactionDate DESC")
    suspend fun getTransactionsByStock(symbol: String): List<Transaction>
    
    @Query("SELECT * FROM transactions WHERE brokerageAccountId = :accountId ORDER BY transactionDate DESC")
    suspend fun getTransactionsByAccount(accountId: Long): List<Transaction>
    
    @Query("SELECT * FROM transactions WHERE transactionDate BETWEEN :startDate AND :endDate ORDER BY transactionDate DESC")
    suspend fun getTransactionsByDateRange(startDate: Long, endDate: Long): List<Transaction>
    
    @Query("""
        SELECT 
            t.stockSymbol,
            s.name as stockName,
            SUM(CASE WHEN t.transactionType = 'BUY' THEN t.quantity ELSE -t.quantity END) as totalQuantity,
            CASE 
                WHEN SUM(CASE WHEN t.transactionType = 'BUY' THEN t.quantity ELSE 0 END) > 0 
                THEN SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END) / SUM(CASE WHEN t.transactionType = 'BUY' THEN t.quantity ELSE 0 END)
                ELSE 0 
            END as averagePrice,
            SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE -t.totalAmount END) as totalInvestment,
            null as currentPrice,
            null as currentValue,
            null as unrealizedPnL,
            null as unrealizedPnLPercentage
        FROM transactions t
        INNER JOIN stocks s ON t.stockSymbol = s.symbol
        GROUP BY t.stockSymbol, s.name
        HAVING totalQuantity > 0
        ORDER BY s.symbol
    """)
    suspend fun getPortfolioHoldings(): List<PortfolioHolding>
    
    @Query("""
        SELECT 
            t.stockSymbol,
            s.name as stockName,
            SUM(CASE WHEN t.transactionType = 'BUY' THEN t.quantity ELSE 0 END) as totalBoughtQuantity,
            SUM(CASE WHEN t.transactionType = 'SELL' THEN t.quantity ELSE 0 END) as totalSoldQuantity,
            SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END) as totalBuyAmount,
            SUM(CASE WHEN t.transactionType = 'SELL' THEN t.totalAmount ELSE 0 END) as totalSellAmount,
            (SUM(CASE WHEN t.transactionType = 'SELL' THEN t.totalAmount ELSE 0 END) - SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END)) as realizedPnL,
            CASE 
                WHEN SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END) > 0
                THEN ((SUM(CASE WHEN t.transactionType = 'SELL' THEN t.totalAmount ELSE 0 END) - SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END)) * 100.0 / SUM(CASE WHEN t.transactionType = 'BUY' THEN t.totalAmount ELSE 0 END))
                ELSE 0
            END as realizedPnLPercentage,
            t.brokerageAccountId,
            b.name as brokerageAccountName
        FROM transactions t
        INNER JOIN stocks s ON t.stockSymbol = s.symbol
        INNER JOIN brokerage_accounts b ON t.brokerageAccountId = b.id
        GROUP BY t.stockSymbol, s.name, t.brokerageAccountId, b.name
        HAVING totalSoldQuantity > 0
        ORDER BY realizedPnL DESC
    """)
    suspend fun getRealizedPnL(): List<RealizedPnL>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransactions(transactions: List<Transaction>)
    
    @Update
    suspend fun updateTransaction(transaction: Transaction)
    
    @Delete
    suspend fun deleteTransaction(transaction: Transaction)
    
    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteTransaction(id: Long)
}