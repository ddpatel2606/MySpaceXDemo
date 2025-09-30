package com.mindera.rocketscience.feature_spacex.domain.usecases

import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCompanyInfoUseCase @Inject constructor(
    private val spaceXRepository: SpaceXRepository
) {
    operator fun invoke(): Flow<Resource<CompanyInfos>> = flow {
        emit(
            spaceXRepository.getCompanyInfo()
        )
    }
}