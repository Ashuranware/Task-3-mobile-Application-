package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [EnquiryEntity::class], version = 1, exportSchema = false)
abstract class AgroDatabase : RoomDatabase() {
    abstract fun enquiryDao(): EnquiryDao

    companion object {
        @Volatile
        private var INSTANCE: AgroDatabase? = null

        fun getInstance(context: Context): AgroDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AgroDatabase::class.java,
                    "agrosathi_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
