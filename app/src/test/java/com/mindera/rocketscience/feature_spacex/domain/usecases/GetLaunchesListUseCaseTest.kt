package com.mindera.rocketscience.feature_spacex.domain.usecases

import app.cash.turbine.test
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import com.mindera.rocketscience.utils.fakeLaunchesList

@OptIn(ExperimentalCoroutinesApi::class)
class GetLaunchesListUseCaseTest {

    private val repository: SpaceXRepository = mockk()
    private val useCase = GetLaunchesListUseCase(repository)

    @Test
    fun `invoke emits Resource Success`() = runTest {
        coEvery { repository.getLaunchesList(Filter.FilterSuccess.ALL, Filter.SortOrder.ASC) } returns Resource.Success(fakeLaunchesList)

        useCase(Filter.FilterSuccess.ALL, Filter.SortOrder.ASC).test {
            val emission = awaitItem()
            assertThat(emission).isInstanceOf(Resource.Success::class.java)
            val data = (emission as Resource.Success).data
            assertThat(data.results).hasSize(2)
            assertThat(data.results[0].missionName).isEqualTo("FalconSat")
            awaitComplete()
        }
    }

    @Test
    fun `invoke emits Resource Error`() = runTest {
        val errorMessage = "Failed to fetch launches"
        coEvery { repository.getLaunchesList(Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DESC) } returns Resource.Error(errorMessage)

        useCase(Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DESC).test {
            val emission = awaitItem()
            assertThat(emission).isInstanceOf(Resource.Error::class.java)
            val error = emission as Resource.Error
            assertThat(error.message).isEqualTo(errorMessage)
            awaitComplete()
        }
    }
}