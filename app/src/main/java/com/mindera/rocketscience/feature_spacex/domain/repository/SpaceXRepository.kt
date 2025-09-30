package com.mindera.rocketscience.feature_spacex.domain.repository

import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos
import com.mindera.rocketscience.feature_spacex.domain.model.LaunchesLists
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter

interface SpaceXRepository {
    suspend fun getLaunchesList(filterSuccess: Filter.FilterSuccess, sortOrder: Filter.SortOrder): Resource<LaunchesLists>
    suspend fun getCompanyInfo(): Resource<CompanyInfos>
}