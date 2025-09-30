package com.mindera.rocketscience.feature_spacex.data.local.dao

import androidx.room.*
import com.mindera.rocketscience.feature_spacex.data.local.entities.LaunchesEntity

@Dao
interface LaunchesDao {

    @Query("SELECT * FROM launchesentity")
    suspend fun getAllLaunches(): List<LaunchesEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLaunches(launchesEntity: LaunchesEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllLaunches(launchesEntityList: List<LaunchesEntity>)

    @Delete
    suspend fun deleteLaunches(launchesEntity: LaunchesEntity)
}