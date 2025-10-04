package com.stocktracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.stocktracker.app.data.entity.TransactionCharge

@Dao
interface TransactionChargeDao {
    
    @Query("SELECT * FROM transaction_charges WHERE transactionId = :transactionId")
    fun getChargesForTransaction(transactionId: Long): LiveData<List<TransactionCharge>>
    
    @Query("SELECT * FROM transaction_charges WHERE transactionId = :transactionId")
    suspend fun getChargesForTransactionList(transactionId: Long): List<TransactionCharge>
    
    @Query("SELECT * FROM transaction_charges WHERE categoryId = :categoryId")
    suspend fun getChargesByCategory(categoryId: Long): List<TransactionCharge>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharge(charge: TransactionCharge): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharges(charges: List<TransactionCharge>)
    
    @Update
    suspend fun updateCharge(charge: TransactionCharge)
    
    @Delete
    suspend fun deleteCharge(charge: TransactionCharge)
    
    @Query("DELETE FROM transaction_charges WHERE transactionId = :transactionId")
    suspend fun deleteChargesForTransaction(transactionId: Long)
    
    @Query("DELETE FROM transaction_charges WHERE id = :id")
    suspend fun deleteCharge(id: Long)
}