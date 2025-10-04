package com.stocktracker.app.service

import android.content.Context
import android.content.Intent
import android.util.Log
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.Scope
import com.google.api.client.extensions.android.http.AndroidHttp
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.json.gson.GsonFactory
import com.google.api.services.drive.Drive
import com.google.api.services.drive.DriveScopes
import com.google.api.services.drive.model.File
import com.google.api.services.drive.model.FileList
import com.stocktracker.app.repository.StockTrackerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.InputStreamReader
import java.util.*

class GoogleDriveSyncService(
    private val context: Context,
    private val repository: StockTrackerRepository,
    private val exportImportService: DataExportImportService
) {
    
    companion object {
        private const val TAG = "GoogleDriveSync"
        private const val BACKUP_FOLDER_NAME = "StockTracker"
        private const val BACKUP_FILE_NAME = "stock_tracker_data.json"
    }
    
    private var driveService: Drive? = null
    
    fun getSignInIntent(): Intent {
        val signInOptions = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(Scope(DriveScopes.DRIVE_FILE))
            .build()
            
        val client = GoogleSignIn.getClient(context, signInOptions)
        return client.signInIntent
    }
    
    fun isSignedIn(): Boolean {
        val account = GoogleSignIn.getLastSignedInAccount(context)
        return account != null && GoogleSignIn.hasPermissions(account, Scope(DriveScopes.DRIVE_FILE))
    }
    
    suspend fun initializeDriveService(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val account = GoogleSignIn.getLastSignedInAccount(context)
            if (account == null) {
                return@withContext Result.failure(Exception("Not signed in to Google"))
            }
            
            val credential = GoogleAccountCredential.usingOAuth2(
                context,
                Collections.singleton(DriveScopes.DRIVE_FILE)
            )
            credential.selectedAccount = account.account
            
            driveService = Drive.Builder(
                AndroidHttp.newCompatibleTransport(),
                GsonFactory(),
                credential
            )
                .setApplicationName("Stock Tracker")
                .build()
                
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize Drive service", e)
            Result.failure(e)
        }
    }
    
    suspend fun uploadBackup(): Result<String> = withContext(Dispatchers.IO) {
        try {
            val service = driveService ?: return@withContext Result.failure(Exception("Drive service not initialized"))
            
            // Create backup file
            val backupFileResult = exportImportService.createBackupFile()
            if (backupFileResult.isFailure) {
                return@withContext Result.failure(backupFileResult.exceptionOrNull()!!)
            }
            
            val backupFile = backupFileResult.getOrNull()!!
            
            // Find or create backup folder
            val folderId = findOrCreateBackupFolder(service)
            
            // Check if backup file already exists and delete it
            val existingFileId = findBackupFile(service, folderId)
            existingFileId?.let { fileId ->
                service.files().delete(fileId).execute()
            }
            
            // Upload new backup file
            val fileMetadata = File()
            fileMetadata.name = BACKUP_FILE_NAME
            fileMetadata.parents = Collections.singletonList(folderId)
            
            val mediaContent = com.google.api.client.http.FileContent("application/json", backupFile)
            
            val uploadedFile = service.files().create(fileMetadata, mediaContent)
                .setFields("id")
                .execute()
            
            // Clean up local backup file
            backupFile.delete()
            
            Log.d(TAG, "Backup uploaded successfully: ${uploadedFile.id}")
            Result.success(uploadedFile.id)
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to upload backup", e)
            Result.failure(e)
        }
    }
    
    suspend fun downloadBackup(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val service = driveService ?: return@withContext Result.failure(Exception("Drive service not initialized"))
            
            // Find backup folder
            val folderId = findBackupFolder(service) 
                ?: return@withContext Result.failure(Exception("Backup folder not found"))
            
            // Find backup file
            val fileId = findBackupFile(service, folderId)
                ?: return@withContext Result.failure(Exception("Backup file not found"))
            
            // Download backup file
            val outputStream = ByteArrayOutputStream()
            service.files().get(fileId).executeMediaAndDownloadTo(outputStream)
            
            val jsonData = outputStream.toString()
            
            // Import data
            exportImportService.importFromJsonString(jsonData)
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to download backup", e)
            Result.failure(e)
        }
    }
    
    private suspend fun findOrCreateBackupFolder(service: Drive): String = withContext(Dispatchers.IO) {
        // First, try to find existing folder
        findBackupFolder(service)?.let { return@withContext it }
        
        // Create new folder
        val folderMetadata = File()
        folderMetadata.name = BACKUP_FOLDER_NAME
        folderMetadata.mimeType = "application/vnd.google-apps.folder"
        
        val folder = service.files().create(folderMetadata)
            .setFields("id")
            .execute()
            
        folder.id
    }
    
    private suspend fun findBackupFolder(service: Drive): String? = withContext(Dispatchers.IO) {
        val result = service.files().list()
            .setQ("mimeType='application/vnd.google-apps.folder' and name='$BACKUP_FOLDER_NAME' and trashed=false")
            .setSpaces("drive")
            .setFields("files(id, name)")
            .execute()
            
        result.files.firstOrNull()?.id
    }
    
    private suspend fun findBackupFile(service: Drive, folderId: String): String? = withContext(Dispatchers.IO) {
        val result = service.files().list()
            .setQ("name='$BACKUP_FILE_NAME' and '$folderId' in parents and trashed=false")
            .setSpaces("drive")
            .setFields("files(id, name)")
            .execute()
            
        result.files.firstOrNull()?.id
    }
    
    suspend fun getBackupInfo(): Result<BackupInfo?> = withContext(Dispatchers.IO) {
        try {
            val service = driveService ?: return@withContext Result.failure(Exception("Drive service not initialized"))
            
            val folderId = findBackupFolder(service) ?: return@withContext Result.success(null)
            val fileId = findBackupFile(service, folderId) ?: return@withContext Result.success(null)
            
            val file = service.files().get(fileId)
                .setFields("id, name, modifiedTime, size")
                .execute()
                
            val backupInfo = BackupInfo(
                id = file.id,
                name = file.name,
                lastModified = file.modifiedTime?.value ?: 0,
                size = file.size ?: 0
            )
            
            Result.success(backupInfo)
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to get backup info", e)
            Result.failure(e)
        }
    }
}

data class BackupInfo(
    val id: String,
    val name: String,
    val lastModified: Long,
    val size: Long
)