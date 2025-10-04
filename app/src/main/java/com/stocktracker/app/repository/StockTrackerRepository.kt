package com.stocktracker.app.repository

import androidx.lifecycle.LiveData
import com.stocktracker.app.data.dao.*
import com.stocktracker.app.data.entity.*
import com.stocktracker.app.data.model.PortfolioHolding
import com.stocktracker.app.data.model.RealizedPnL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class StockTrackerRepository(
    private val stockDao: StockDao,
    private val brokerageAccountDao: BrokerageAccountDao,
    private val categoryDao: CategoryDao,
    private val transactionDao: TransactionDao,
    private val transactionChargeDao: TransactionChargeDao
) {
    
    // Stock operations
    fun getAllStocks(): LiveData<List<Stock>> = stockDao.getAllStocks()
    
    suspend fun insertStock(stock: Stock) = withContext(Dispatchers.IO) {
        stockDao.insertStock(stock)
    }
    
    suspend fun updateStock(stock: Stock) = withContext(Dispatchers.IO) {
        stockDao.updateStock(stock)
    }
    
    suspend fun deleteStock(stock: Stock) = withContext(Dispatchers.IO) {
        stockDao.deleteStock(stock)
    }
    
    suspend fun getStock(symbol: String): Stock? = withContext(Dispatchers.IO) {
        stockDao.getStock(symbol)
    }
    
    suspend fun searchStocks(query: String): List<Stock> = withContext(Dispatchers.IO) {
        stockDao.searchStocks(query)
    }
    
    // Brokerage Account operations
    fun getAllAccounts(): LiveData<List<BrokerageAccount>> = brokerageAccountDao.getAllAccounts()
    
    fun getActiveAccounts(): LiveData<List<BrokerageAccount>> = brokerageAccountDao.getActiveAccounts()
    
    suspend fun insertAccount(account: BrokerageAccount): Long = withContext(Dispatchers.IO) {
        brokerageAccountDao.insertAccount(account)
    }
    
    suspend fun updateAccount(account: BrokerageAccount) = withContext(Dispatchers.IO) {
        brokerageAccountDao.updateAccount(account)
    }
    
    suspend fun deleteAccount(account: BrokerageAccount) = withContext(Dispatchers.IO) {
        brokerageAccountDao.deleteAccount(account)
    }
    
    suspend fun getAccount(id: Long): BrokerageAccount? = withContext(Dispatchers.IO) {
        brokerageAccountDao.getAccount(id)
    }
    
    // Category operations
    fun getAllCategories(): LiveData<List<Category>> = categoryDao.getAllCategories()
    
    fun getActiveCategories(): LiveData<List<Category>> = categoryDao.getActiveCategories()
    
    fun getCategoriesByType(type: CategoryType): LiveData<List<Category>> = 
        categoryDao.getCategoriesByType(type)
    
    suspend fun insertCategory(category: Category): Long = withContext(Dispatchers.IO) {
        categoryDao.insertCategory(category)
    }
    
    suspend fun updateCategory(category: Category) = withContext(Dispatchers.IO) {
        categoryDao.updateCategory(category)
    }
    
    suspend fun deleteCategory(category: Category) = withContext(Dispatchers.IO) {
        categoryDao.deleteCategory(category)
    }
    
    // Transaction operations
    fun getAllTransactions(): LiveData<List<Transaction>> = transactionDao.getAllTransactions()
    
    suspend fun insertTransaction(transaction: Transaction): Long = withContext(Dispatchers.IO) {
        transactionDao.insertTransaction(transaction)
    }
    
    suspend fun updateTransaction(transaction: Transaction) = withContext(Dispatchers.IO) {
        transactionDao.updateTransaction(transaction)
    }
    
    suspend fun deleteTransaction(transaction: Transaction) = withContext(Dispatchers.IO) {
        transactionDao.deleteTransaction(transaction)
    }
    
    suspend fun getTransaction(id: Long): Transaction? = withContext(Dispatchers.IO) {
        transactionDao.getTransaction(id)
    }
    
    suspend fun getTransactionsByStock(symbol: String): List<Transaction> = withContext(Dispatchers.IO) {
        transactionDao.getTransactionsByStock(symbol)
    }
    
    suspend fun getTransactionsByAccount(accountId: Long): List<Transaction> = withContext(Dispatchers.IO) {
        transactionDao.getTransactionsByAccount(accountId)
    }
    
    suspend fun getTransactionsByDateRange(startDate: Long, endDate: Long): List<Transaction> = 
        withContext(Dispatchers.IO) {
            transactionDao.getTransactionsByDateRange(startDate, endDate)
        }
    
    // Transaction Charge operations
    fun getChargesForTransaction(transactionId: Long): LiveData<List<TransactionCharge>> = 
        transactionChargeDao.getChargesForTransaction(transactionId)
    
    suspend fun insertCharge(charge: TransactionCharge): Long = withContext(Dispatchers.IO) {
        transactionChargeDao.insertCharge(charge)
    }
    
    suspend fun insertCharges(charges: List<TransactionCharge>) = withContext(Dispatchers.IO) {
        transactionChargeDao.insertCharges(charges)
    }
    
    suspend fun deleteChargesForTransaction(transactionId: Long) = withContext(Dispatchers.IO) {
        transactionChargeDao.deleteChargesForTransaction(transactionId)
    }
    
    // Portfolio and P&L operations
    suspend fun getPortfolioHoldings(): List<PortfolioHolding> = withContext(Dispatchers.IO) {
        transactionDao.getPortfolioHoldings()
    }
    
    suspend fun getRealizedPnL(): List<RealizedPnL> = withContext(Dispatchers.IO) {
        transactionDao.getRealizedPnL()
    }
    
    // Business logic for adding a complete transaction with charges
    suspend fun addCompleteTransaction(
        transaction: Transaction,
        charges: List<TransactionCharge>
    ): Long = withContext(Dispatchers.IO) {
        val transactionId = transactionDao.insertTransaction(transaction)
        if (charges.isNotEmpty()) {
            val chargesWithTransactionId = charges.map { it.copy(transactionId = transactionId) }
            transactionChargeDao.insertCharges(chargesWithTransactionId)
        }
        transactionId
    }
    
    // Export all data
    suspend fun exportAllData(): Map<String, Any> = withContext(Dispatchers.IO) {
        mapOf(
            "stocks" to stockDao.getAllStocksList(),
            "brokerage_accounts" to brokerageAccountDao.getAllAccountsList(),
            "categories" to categoryDao.getAllCategoriesList(),
            "transactions" to transactionDao.getAllTransactionsList(),
            "transaction_charges" to getAllTransactionCharges(),
            "exported_at" to System.currentTimeMillis()
        )
    }
    
    private suspend fun getAllTransactionCharges(): List<TransactionCharge> {
        val transactions = transactionDao.getAllTransactionsList()
        val allCharges = mutableListOf<TransactionCharge>()
        transactions.forEach { transaction ->
            allCharges.addAll(transactionChargeDao.getChargesForTransactionList(transaction.id))
        }
        return allCharges
    }
    
    // Import data
    suspend fun importData(data: Map<String, Any>) = withContext(Dispatchers.IO) {
        // Import in order to maintain foreign key constraints
        data["stocks"]?.let { stocks ->
            if (stocks is List<*>) {
                @Suppress("UNCHECKED_CAST")
                stockDao.insertStocks(stocks as List<Stock>)
            }
        }
        
        data["brokerage_accounts"]?.let { accounts ->
            if (accounts is List<*>) {
                @Suppress("UNCHECKED_CAST")
                brokerageAccountDao.insertAccounts(accounts as List<BrokerageAccount>)
            }
        }
        
        data["categories"]?.let { categories ->
            if (categories is List<*>) {
                @Suppress("UNCHECKED_CAST")
                categoryDao.insertCategories(categories as List<Category>)
            }
        }
        
        data["transactions"]?.let { transactions ->
            if (transactions is List<*>) {
                @Suppress("UNCHECKED_CAST")
                transactionDao.insertTransactions(transactions as List<Transaction>)
            }
        }
        
        data["transaction_charges"]?.let { charges ->
            if (charges is List<*>) {
                @Suppress("UNCHECKED_CAST")
                transactionChargeDao.insertCharges(charges as List<TransactionCharge>)
            }
        }
    }
}