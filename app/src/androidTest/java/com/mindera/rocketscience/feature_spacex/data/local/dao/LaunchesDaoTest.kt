package com.mindera.rocketscience.feature_spacex.data.local.dao

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.data.local.database.AppDatabase
import com.mindera.rocketscience.utils.fakeLaunchEntity1
import com.mindera.rocketscience.utils.fakeLaunchEntity2
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LaunchesDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: LaunchesDao

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context,
            AppDatabase::class.java
        )
            .allowMainThreadQueries() // only for tests
            .build()

        dao = db.launchesDao()
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun insertAndGetLaunches_returnsInsertedLaunch() = runTest {
        dao.insertLaunches(fakeLaunchEntity1)
        val launches = dao.getAllLaunches()

        assertThat(launches).hasSize(1)
        assertThat(launches.first().missionName).isEqualTo("FalconSat")
    }

    @Test
    fun insertAllLaunches_replacesDuplicates() = runTest {
        dao.insertAllLaunches(listOf(fakeLaunchEntity1))
        dao.insertAllLaunches(listOf(fakeLaunchEntity2)) // replaces old

        val launches = dao.getAllLaunches()
        assertThat(launches).hasSize(2)
        assertThat(launches.first().missionName).isEqualTo("FalconSat")
    }

    @Test
    fun deleteLaunches_removesEntity() = runTest {
        dao.insertLaunches(fakeLaunchEntity1)

        dao.deleteLaunches(fakeLaunchEntity1)

        val launches = dao.getAllLaunches()
        assertThat(launches).isEmpty()
    }
}