package com.mindera.rocketscience.feature_spacex.domain.usecases

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.utils.fakeCompanyInfo
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetCompanyInfoUseCaseTest {

    private val repository: SpaceXRepository = mockk()
    private val useCase = GetCompanyInfoUseCase(repository)

    @Test
    fun `invoke emits Resource Success`() = runTest {

        coEvery { repository.getCompanyInfo() } returns Resource.Success(fakeCompanyInfo)

        useCase().test {
            val emission = awaitItem()
            assertThat(emission).isInstanceOf(Resource.Success::class.java)
            val data = (emission as Resource.Success).data
            assertThat(data.company.name).isEqualTo("SpaceX")
            assertThat(data.company.employees).isEqualTo(12000)
            awaitComplete()
        }
    }

    @Test
    fun `invoke emits Resource Error`() = runTest {
        val errorMessage = "Failed to fetch data"
        coEvery { repository.getCompanyInfo() } returns Resource.Error(errorMessage)

        useCase().test {
            val emission = awaitItem()
            assertThat(emission).isInstanceOf(Resource.Error::class.java)
            val error = emission as Resource.Error
            assertThat(error.message).isEqualTo(errorMessage)
            awaitComplete()
        }
    }
}