package com.stocktracker.app.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.stocktracker.app.data.dao.*
import com.stocktracker.app.data.entity.*

@Database(
    entities = [
        Stock::class,
        BrokerageAccount::class,
        Category::class,
        Transaction::class,
        TransactionCharge::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class StockTrackerDatabase : RoomDatabase() {
    
    abstract fun stockDao(): StockDao
    abstract fun brokerageAccountDao(): BrokerageAccountDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transactionDao(): TransactionDao
    abstract fun transactionChargeDao(): TransactionChargeDao
    
    companion object {
        @Volatile
        private var INSTANCE: StockTrackerDatabase? = null
        
        fun getDatabase(context: Context): StockTrackerDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StockTrackerDatabase::class.java,
                    "stock_tracker_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}