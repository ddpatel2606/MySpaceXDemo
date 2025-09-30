package com.mindera.rocketscience.feature_spacex.data.local.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.data.local.database.AppDatabase
import com.mindera.rocketscience.utils.fakeCompanyInfoEntity1
import com.mindera.rocketscience.utils.fakeCompanyInfoEntity2
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CompanyInfoDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: CompanyInfoDao

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        )
            .allowMainThreadQueries() // only for tests
            .build()

        dao = db.companyInfoDao()
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun insertAndGetCompanyInfo_returnsInsertedEntity() = runTest {
        dao.insertCompanyInfo(fakeCompanyInfoEntity1)

        val result = dao.getCompanyInfo()

        assertThat(result).hasSize(1)
        assertThat(result.first().name).isEqualTo("SpaceX")
        assertThat(result.first().ceo).isEqualTo("Elon Musk")
    }

    @Test
    fun insertCompanyInfo_replacesOnConflict() = runTest {
        dao.insertCompanyInfo(fakeCompanyInfoEntity1)
        dao.insertCompanyInfo(fakeCompanyInfoEntity2) // should replace

        val result = dao.getCompanyInfo()

        assertThat(result).hasSize(2)
        assertThat(result.first().name).isEqualTo("SpaceX")
        assertThat(result.first().employees).isEqualTo(9500)
    }

    @Test
    fun deleteCompanyInfo_removesEntity() = runTest {
        dao.insertCompanyInfo(fakeCompanyInfoEntity1)
        dao.deleteCompanyInfo(fakeCompanyInfoEntity2)

        val result = dao.getCompanyInfo()
        assertThat(result).isNotEmpty()

        dao.deleteCompanyInfo(fakeCompanyInfoEntity1)

        val result1 = dao.getCompanyInfo()
        assertThat(result1).isEmpty()
    }
}