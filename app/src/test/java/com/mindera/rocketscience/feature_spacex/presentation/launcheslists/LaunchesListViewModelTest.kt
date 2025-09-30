package com.mindera.rocketscience.feature_spacex.presentation.launcheslists

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.domain.usecases.GetCompanyInfoUseCase
import com.mindera.rocketscience.feature_spacex.domain.usecases.GetLaunchesListUseCase
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import com.mindera.rocketscience.utils.MainCoroutineRule
import com.mindera.rocketscience.utils.fakeCompanyInfo
import com.mindera.rocketscience.utils.fakeLaunchesList
import com.mindera.rocketscience.utils.testDispatcher
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LaunchesListViewModelTest {

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private lateinit var viewModel: LaunchesListViewModel
    private val getLaunchesListUseCase: GetLaunchesListUseCase = mockk()
    private val getCompanyInfoUseCase: GetCompanyInfoUseCase = mockk()

    @Before
    fun setup() {
        viewModel = LaunchesListViewModel(
            testDispatcher,
            getLaunchesListUseCase,
            getCompanyInfoUseCase
        )
    }

    @Test
    fun `when getLaunchesList returns success, state contains launches`() = runTest {

        coEvery { getLaunchesListUseCase(any(), any()) } returns flowOf(
            Resource.Success(fakeLaunchesList)
        )

        viewModel.getLaunchesList()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.launchesLists).isEqualTo(fakeLaunchesList.results)
            assertThat(state.isLoadingLaunchesList).isFalse()
        }
    }

    @Test
    fun `when getLaunchesList returns error, state contains error message`() = runTest {
        coEvery { getLaunchesListUseCase(any(), any()) } returns flowOf(
            Resource.Error("Network error")
        )

        viewModel.getLaunchesList()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.errorLaunchesList).isEqualTo("Network error")
            assertThat(state.isLoadingLaunchesList).isFalse()
        }
    }

    @Test
    fun `when getCompanyInfo returns success, state contains company info`() = runTest {
        coEvery { getCompanyInfoUseCase() } returns flowOf(Resource.Success(fakeCompanyInfo))

        viewModel.getCompanyInfoList()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.companyInfo).isEqualTo(fakeCompanyInfo)
            assertThat(state.isLoadingCompanyInfo).isFalse()
        }
    }

    @Test
    fun `when getCompanyInfo returns error, state contains error message`() = runTest {
        coEvery { getCompanyInfoUseCase() } returns flowOf(
            Resource.Error("Network error")
        )

        viewModel.getCompanyInfoList()

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.errorCompanyInfo).isEqualTo("Network error")
            assertThat(state.isLoadingCompanyInfo).isFalse()
        }
    }

    @Test
    fun `applyFilter updates state and triggers launches fetch`() = runTest {
        coEvery { getLaunchesListUseCase(any(), any()) } returns flowOf(
            Resource.Success(fakeLaunchesList)
        )

        viewModel.applyFilter(Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.filterSuccess).isEqualTo(Filter.FilterSuccess.ALL)
            assertThat(state.sortOrder).isEqualTo(Filter.SortOrder.ASC)
        }
    }

    @Test
    fun `setFilterBottomSheetVisibility changes visibility`() = runTest {
        viewModel.setFilterBottomSheetVisibility(true)

        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state.isFilterBottomSheetVisible).isTrue()
        }
    }
}