package com.stocktracker.app.data.database

import androidx.room.TypeConverter
import com.stocktracker.app.data.entity.CategoryType
import com.stocktracker.app.data.entity.TransactionType

class Converters {
    
    @TypeConverter
    fun fromCategoryType(type: CategoryType): String {
        return type.name
    }
    
    @TypeConverter
    fun toCategoryType(type: String): CategoryType {
        return CategoryType.valueOf(type)
    }
    
    @TypeConverter
    fun fromTransactionType(type: TransactionType): String {
        return type.name
    }
    
    @TypeConverter
    fun toTransactionType(type: String): TransactionType {
        return TransactionType.valueOf(type)
    }
}