package com.mindera.rocketscience.di

import android.content.Context
import androidx.room.Room
import com.mindera.rocketscience.feature_spacex.data.local.dao.CompanyInfoDao
import com.mindera.rocketscience.feature_spacex.data.local.dao.LaunchesDao
import com.mindera.rocketscience.feature_spacex.data.local.database.AppDatabase
import com.mindera.rocketscience.feature_spacex.data.local.database.AppDatabase.Companion.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DBModule {

    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            DATABASE_NAME
        ).build()

    @Singleton
    @Provides
    fun provideLaunchesDao(appDatabase: AppDatabase): LaunchesDao = appDatabase.launchesDao()

    @Singleton
    @Provides
    fun provideCompanyInfoDao(appDatabase: AppDatabase): CompanyInfoDao = appDatabase.companyInfoDao()

}