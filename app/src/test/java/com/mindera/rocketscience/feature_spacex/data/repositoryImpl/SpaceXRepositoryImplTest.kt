package com.mindera.rocketscience.feature_spacex.data.repositoryImpl

import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.utils.fakeCompanyInfoModel1
import com.mindera.rocketscience.feature_spacex.data.local.dao.CompanyInfoDao
import com.mindera.rocketscience.feature_spacex.data.local.dao.LaunchesDao
import com.mindera.rocketscience.feature_spacex.data.remote.api_interface.SpaceXInterface
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.domain.utils.SafeApiCall
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import com.mindera.rocketscience.utils.fakeCompanyInfoEntity1
import com.mindera.rocketscience.utils.fakeCompanyInfoEntity2
import com.mindera.rocketscience.utils.fakeCompanyInfoEntity3
import com.mindera.rocketscience.utils.fakeLaunchEntity1
import com.mindera.rocketscience.utils.fakeLaunchEntity2
import com.mindera.rocketscience.utils.fakeLaunchModel1
import com.mindera.rocketscience.utils.fakeLaunchModel2
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SpaceXRepositoryImplTest {

    private lateinit var repository: SpaceXRepositoryImpl
    private val apiInterface: SpaceXInterface = mockk()
    private val safeApiCall: SafeApiCall = mockk()
    private val launchesDao: LaunchesDao = mockk()
    private val companyInfoDao: CompanyInfoDao = mockk()

    @Before
    fun setup() {
        repository = SpaceXRepositoryImpl(apiInterface, safeApiCall, launchesDao, companyInfoDao)
    }

    @Test
    fun `getLaunchesList returns cached data if available`() = runTest {
        // Arrange
        val fakeCached = listOf(fakeLaunchEntity1, fakeLaunchEntity2)
        coEvery { launchesDao.getAllLaunches() } returns fakeCached

        // Act
        val result = repository.getLaunchesList(Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)

        // Assert
        assertThat(result).isInstanceOf(Resource.Success::class.java)
        val success = result as Resource.Success
        assertThat(success.data.results).isNotEmpty()

        coVerify(exactly = 0) { apiInterface.getLaunchesList() } // API should not be called
    }

    @Test
    fun `getLaunchesList fetches from API if cache empty`() = runTest {
        // Arrange
        coEvery { launchesDao.getAllLaunches() } returns emptyList()
        val apiResponse = listOf(fakeLaunchModel1, fakeLaunchModel2)
        coEvery { safeApiCall.execute(any<suspend () -> Any>()) } answers {
            Resource.Success(apiResponse)
        }
        coEvery { launchesDao.insertAllLaunches(any()) } just Runs

        // Act
        val result = repository.getLaunchesList(Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)

        // Assert
        assertThat(result).isInstanceOf(Resource.Success::class.java)
        val success = result as Resource.Success
        assertThat(success.data.results.size).isEqualTo(2)
        coVerify { launchesDao.insertAllLaunches(any()) }
    }

    @Test
    fun `getCompanyInfo returns cached data if available`() = runTest {
        // Arrange
        coEvery { companyInfoDao.getCompanyInfo() } returns listOf(fakeCompanyInfoEntity1,fakeCompanyInfoEntity2,fakeCompanyInfoEntity3)

        // Act
        val result = repository.getCompanyInfo()

        // Assert
        assertThat(result).isInstanceOf(Resource.Success::class.java)
        val success = result as Resource.Success
        assertThat(success.data.company.name).isEqualTo("SpaceX")
        coVerify(exactly = 0) { apiInterface.getCompanyInfo() }
    }

    @Test
    fun `getCompanyInfo fetches from API if cache empty`() = runTest {
        // Arrange
        coEvery { companyInfoDao.getCompanyInfo() } returns emptyList()
        coEvery { safeApiCall.execute(any<suspend () -> Any>()) } coAnswers {
            Resource.Success(fakeCompanyInfoModel1)
        }

        coEvery { companyInfoDao.insertCompanyInfo(any()) } just Runs

        // Act
        val result = repository.getCompanyInfo()

        // Assert
        assertThat(result).isInstanceOf(Resource.Success::class.java)
        val success = result as Resource.Success
        assertThat(success.data.company.name).isEqualTo("SpaceX")
        coVerify { companyInfoDao.insertCompanyInfo(any()) }
    }
}