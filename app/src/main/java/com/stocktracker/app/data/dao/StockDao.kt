package com.stocktracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.stocktracker.app.data.entity.Stock

@Dao
interface StockDao {
    
    @Query("SELECT * FROM stocks ORDER BY symbol ASC")
    fun getAllStocks(): LiveData<List<Stock>>
    
    @Query("SELECT * FROM stocks ORDER BY symbol ASC")
    suspend fun getAllStocksList(): List<Stock>
    
    @Query("SELECT * FROM stocks WHERE symbol = :symbol LIMIT 1")
    suspend fun getStock(symbol: String): Stock?
    
    @Query("SELECT * FROM stocks WHERE symbol LIKE '%' || :query || '%' OR name LIKE '%' || :query || '%'")
    suspend fun searchStocks(query: String): List<Stock>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStock(stock: Stock)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStocks(stocks: List<Stock>)
    
    @Update
    suspend fun updateStock(stock: Stock)
    
    @Delete
    suspend fun deleteStock(stock: Stock)
    
    @Query("DELETE FROM stocks WHERE symbol = :symbol")
    suspend fun deleteStock(symbol: String)
}