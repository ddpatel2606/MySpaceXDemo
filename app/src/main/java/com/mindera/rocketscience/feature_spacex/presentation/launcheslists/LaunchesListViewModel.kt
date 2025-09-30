package com.mindera.rocketscience.feature_spacex.presentation.launcheslists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfo
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.usecases.GetCompanyInfoUseCase
import com.mindera.rocketscience.feature_spacex.domain.usecases.GetLaunchesListUseCase
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LaunchesListViewModel @Inject constructor(
    private val coroutineDispatcher: CoroutineDispatcher,
    private val getLaunchesListUseCase: GetLaunchesListUseCase,
    private val getCompanyInfoUseCase: GetCompanyInfoUseCase
) : ViewModel() {

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState(isLoadingLaunchesList = true, isLoadingCompanyInfo = true))
    val uiState = _uiState.asStateFlow()

    fun getLaunchesList() = viewModelScope.launch(coroutineDispatcher) {
        getLaunchesListUseCase(_uiState.value.filterSuccess, _uiState.value.sortOrder).onEach { response ->
            when (response) {
                is Resource.Success -> {
                    handleLaunchesList(response.data.results)
                }

                is Resource.Error -> {
                    setLaunchesError(response.message)
                }
            }
        }.catch {
            setLaunchesError(it.message ?: GENERIC_ERROR)
        }.collect()
    }

    fun getCompanyInfoList() = viewModelScope.launch(coroutineDispatcher) {
        getCompanyInfoUseCase().onEach { response ->
            when (response) {
                is Resource.Success -> {
                    handleCompanyInfo(response.data)
                }

                is Resource.Error -> {
                    setCompanyInfoError(response.message)
                }
            }
        }.catch {
            setCompanyInfoError(it.message ?: GENERIC_ERROR)
        }.collect()
    }

    private fun handleLaunchesList(list: List<Launch>) {
        _uiState.update { it.copy(launchesLists = list) }
        stopLaunchesLoading()
    }

    private fun handleCompanyInfo(companyInfos: CompanyInfos) {
        _uiState.update { it.copy(companyInfo = companyInfos) }
        stopCompanyInfoLoading()
    }

    private fun setCompanyInfoError(message: String) {
        _uiState.update { it.copy(errorCompanyInfo = message) }
        stopCompanyInfoLoading()
    }

    private fun setLaunchesError(message: String) {
        _uiState.update { it.copy(errorLaunchesList = message) }
        stopLaunchesLoading()
    }

    fun setFilterBottomSheetVisibility(isShow: Boolean) {
        _uiState.update { it.copy(isFilterBottomSheetVisible = isShow) }
    }

    fun applyFilter(filterSuccess: Filter.FilterSuccess, sortOrder: Filter.SortOrder) {
        _uiState.update {
            it.copy(
                isLoadingLaunchesList = true,
                isFilterBottomSheetVisible = false,
                filterSuccess = filterSuccess,
                sortOrder = sortOrder
            )
        }
        getLaunchesList()
    }

    private fun stopLaunchesLoading() = _uiState.update { it.copy(isLoadingLaunchesList = false) }

    private fun stopCompanyInfoLoading() = _uiState.update { it.copy(isLoadingCompanyInfo = false) }

    data class UiState(
        val isLoadingLaunchesList: Boolean = false,
        val isLoadingCompanyInfo: Boolean = false,
        val errorLaunchesList: String = "",
        val errorCompanyInfo: String = "",
        val launchesLists: List<Launch> = listOf(),
        val companyInfo: CompanyInfos = CompanyInfos(CompanyInfo.empty),
        val isFilterBottomSheetVisible: Boolean = false,
        val filterSuccess: Filter.FilterSuccess = Filter.FilterSuccess.ALL,
        val sortOrder: Filter.SortOrder = Filter.SortOrder.DEFAULT
    )

    companion object {
        private const val GENERIC_ERROR = "Something went wrong"
    }
}
