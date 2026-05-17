package com.reshmenammapride.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.reshmenammapride.data.local.dao.ReshmeDao
import com.reshmenammapride.data.local.entity.BatchEntity
import com.reshmenammapride.data.local.entity.ClimateEntryEntity

@Database(entities = [BatchEntity::class, ClimateEntryEntity::class], version = 1, exportSchema = false)
abstract class ReshmeDatabase : RoomDatabase() {
    abstract fun reshmeDao(): ReshmeDao
}
