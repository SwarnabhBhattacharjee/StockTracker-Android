package com.stocktracker.app

import android.app.Application
import com.stocktracker.app.data.database.StockTrackerDatabase
import com.stocktracker.app.repository.StockTrackerRepository

class StockTrackerApplication : Application() {
    
    val database by lazy { StockTrackerDatabase.getDatabase(this) }
    val repository by lazy {
        StockTrackerRepository(
            database.stockDao(),
            database.brokerageAccountDao(),
            database.categoryDao(),
            database.transactionDao(),
            database.transactionChargeDao()
        )
    }
}