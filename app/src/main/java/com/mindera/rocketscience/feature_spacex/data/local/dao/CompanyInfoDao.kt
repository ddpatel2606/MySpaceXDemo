package com.mindera.rocketscience.feature_spacex.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mindera.rocketscience.feature_spacex.data.local.entities.CompanyInfoEntity

@Dao
interface CompanyInfoDao {

    @Query("SELECT * FROM companyinfoentity")
    suspend fun getCompanyInfo(): List<CompanyInfoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompanyInfo(infoEntity: CompanyInfoEntity)

    @Delete
    suspend fun deleteCompanyInfo(infoEntity: CompanyInfoEntity)
}