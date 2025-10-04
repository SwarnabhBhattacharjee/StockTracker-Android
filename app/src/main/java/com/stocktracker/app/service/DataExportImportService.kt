package com.stocktracker.app.service

import android.content.Context
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.stocktracker.app.repository.StockTrackerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.*

class DataExportImportService(
    private val context: Context,
    private val repository: StockTrackerRepository
) {
    
    private val gson: Gson = GsonBuilder()
        .setPrettyPrinting()
        .create()
    
    suspend fun exportToJson(): Result<String> = withContext(Dispatchers.IO) {
        try {
            val data = repository.exportAllData()
            val json = gson.toJson(data)
            
            // Save to internal storage
            val fileName = "stock_tracker_export_${System.currentTimeMillis()}.json"
            val file = File(context.getExternalFilesDir(null), fileName)
            
            file.writeText(json)
            
            Result.success(file.absolutePath)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun exportToJsonString(): Result<String> = withContext(Dispatchers.IO) {
        try {
            val data = repository.exportAllData()
            val json = gson.toJson(data)
            Result.success(json)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun importFromJson(filePath: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val file = File(filePath)
            if (!file.exists()) {
                return@withContext Result.failure(FileNotFoundException("File not found: $filePath"))
            }
            
            val json = file.readText()
            importFromJsonString(json)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun importFromJsonString(json: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            @Suppress("UNCHECKED_CAST")
            val data = gson.fromJson(json, Map::class.java) as Map<String, Any>
            repository.importData(data)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createBackupFile(): Result<File> = withContext(Dispatchers.IO) {
        try {
            val data = repository.exportAllData()
            val json = gson.toJson(data)
            
            val fileName = "stock_tracker_backup_${System.currentTimeMillis()}.json"
            val file = File(context.cacheDir, fileName)
            file.writeText(json)
            
            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}