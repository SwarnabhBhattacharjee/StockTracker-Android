package com.stocktracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.stocktracker.app.data.entity.BrokerageAccount

@Dao
interface BrokerageAccountDao {
    
    @Query("SELECT * FROM brokerage_accounts ORDER BY name ASC")
    fun getAllAccounts(): LiveData<List<BrokerageAccount>>
    
    @Query("SELECT * FROM brokerage_accounts WHERE isActive = 1 ORDER BY name ASC")
    fun getActiveAccounts(): LiveData<List<BrokerageAccount>>
    
    @Query("SELECT * FROM brokerage_accounts ORDER BY name ASC")
    suspend fun getAllAccountsList(): List<BrokerageAccount>
    
    @Query("SELECT * FROM brokerage_accounts WHERE isActive = 1 ORDER BY name ASC")
    suspend fun getActiveAccountsList(): List<BrokerageAccount>
    
    @Query("SELECT * FROM brokerage_accounts WHERE id = :id LIMIT 1")
    suspend fun getAccount(id: Long): BrokerageAccount?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccount(account: BrokerageAccount): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccounts(accounts: List<BrokerageAccount>)
    
    @Update
    suspend fun updateAccount(account: BrokerageAccount)
    
    @Delete
    suspend fun deleteAccount(account: BrokerageAccount)
    
    @Query("UPDATE brokerage_accounts SET isActive = 0 WHERE id = :id")
    suspend fun deactivateAccount(id: Long)
    
    @Query("UPDATE brokerage_accounts SET isActive = 1 WHERE id = :id")
    suspend fun activateAccount(id: Long)
}