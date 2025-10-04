package com.stocktracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.stocktracker.app.data.entity.Category
import com.stocktracker.app.data.entity.CategoryType

@Dao
interface CategoryDao {
    
    @Query("SELECT * FROM categories ORDER BY type ASC, name ASC")
    fun getAllCategories(): LiveData<List<Category>>
    
    @Query("SELECT * FROM categories WHERE isActive = 1 ORDER BY type ASC, name ASC")
    fun getActiveCategories(): LiveData<List<Category>>
    
    @Query("SELECT * FROM categories WHERE type = :type AND isActive = 1 ORDER BY name ASC")
    fun getCategoriesByType(type: CategoryType): LiveData<List<Category>>
    
    @Query("SELECT * FROM categories ORDER BY type ASC, name ASC")
    suspend fun getAllCategoriesList(): List<Category>
    
    @Query("SELECT * FROM categories WHERE isActive = 1 ORDER BY type ASC, name ASC")
    suspend fun getActiveCategoriesList(): List<Category>
    
    @Query("SELECT * FROM categories WHERE type = :type AND isActive = 1 ORDER BY name ASC")
    suspend fun getCategoriesByTypeList(type: CategoryType): List<Category>
    
    @Query("SELECT * FROM categories WHERE id = :id LIMIT 1")
    suspend fun getCategory(id: Long): Category?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: Category): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategories(categories: List<Category>)
    
    @Update
    suspend fun updateCategory(category: Category)
    
    @Delete
    suspend fun deleteCategory(category: Category)
    
    @Query("UPDATE categories SET isActive = 0 WHERE id = :id")
    suspend fun deactivateCategory(id: Long)
    
    @Query("UPDATE categories SET isActive = 1 WHERE id = :id")
    suspend fun activateCategory(id: Long)
}