package com.example.fish_pendapat.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.fish_pendapat.data.dao.TransferDao
import com.example.fish_pendapat.data.entity.TransferEntity

@Database(
    entities = [TransferEntity::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transferDao(): TransferDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "fish_pendapat_db"
                )
                    .fallbackToDestructiveMigration() // Untuk development
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}