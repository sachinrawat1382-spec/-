package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "saved_places")
data class SavedPlaceEntity(
    @PrimaryKey val destinationId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "visited_shrines")
data class VisitedShrineEntity(
    @PrimaryKey val shrineId: String,
    val visitedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "checked_checklist_items")
data class CheckedItemEntity(
    @PrimaryKey val itemId: String,
    val checkedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_preferences")
data class AppPreferenceEntity(
    @PrimaryKey val prefKey: String,
    val prefValue: String
)

@Dao
interface DevbhoomiDao {
    @Query("SELECT destinationId FROM saved_places ORDER BY savedAt DESC")
    fun observeSavedPlaceIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePlace(entity: SavedPlaceEntity)

    @Query("DELETE FROM saved_places WHERE destinationId = :id")
    suspend fun removeSavedPlace(id: String)

    @Query("SELECT shrineId FROM visited_shrines")
    fun observeVisitedShrineIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markShrineVisited(entity: VisitedShrineEntity)

    @Query("DELETE FROM visited_shrines WHERE shrineId = :id")
    suspend fun unmarkShrineVisited(id: String)

    @Query("SELECT itemId FROM checked_checklist_items")
    fun observeCheckedItemIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun checkItem(entity: CheckedItemEntity)

    @Query("DELETE FROM checked_checklist_items WHERE itemId = :id")
    suspend fun uncheckItem(id: String)

    @Query("SELECT prefValue FROM app_preferences WHERE prefKey = :key LIMIT 1")
    fun observePreference(key: String): Flow<String?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setPreference(entity: AppPreferenceEntity)
}

@Database(
    entities = [
        SavedPlaceEntity::class,
        VisitedShrineEntity::class,
        CheckedItemEntity::class,
        AppPreferenceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DevbhoomiDatabase : RoomDatabase() {
    abstract fun dao(): DevbhoomiDao

    companion object {
        @Volatile
        private var INSTANCE: DevbhoomiDatabase? = null

        fun getInstance(context: Context): DevbhoomiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DevbhoomiDatabase::class.java,
                    "devbhoomi_offline.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
