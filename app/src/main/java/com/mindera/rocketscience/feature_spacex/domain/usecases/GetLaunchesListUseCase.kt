package com.mindera.rocketscience.feature_spacex.domain.usecases


import com.mindera.rocketscience.feature_spacex.domain.model.LaunchesLists
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetLaunchesListUseCase @Inject constructor(
    private val spaceXRepository: SpaceXRepository
) {
    operator fun invoke(filterSuccess: Filter.FilterSuccess, sortOrder: Filter.SortOrder): Flow<Resource<LaunchesLists>> = flow {
        emit(
            spaceXRepository.getLaunchesList(filterSuccess,sortOrder)
        )
    }
}