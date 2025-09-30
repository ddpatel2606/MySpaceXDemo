package com.mindera.rocketscience.feature_spacex.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mindera.rocketscience.feature_spacex.data.local.dao.CompanyInfoDao
import com.mindera.rocketscience.feature_spacex.data.local.dao.LaunchesDao
import com.mindera.rocketscience.feature_spacex.data.local.entities.CompanyInfoEntity
import com.mindera.rocketscience.feature_spacex.data.local.entities.LaunchesEntity

@Database(entities = [LaunchesEntity::class, CompanyInfoEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun launchesDao(): LaunchesDao
    abstract fun companyInfoDao(): CompanyInfoDao

    companion object {
        const val DATABASE_NAME = "spacex_db"
    }
}