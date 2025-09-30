package com.mindera.rocketscience.feature_spacex.data.repositoryImpl

import com.mindera.rocketscience.feature_spacex.data.local.dao.CompanyInfoDao
import com.mindera.rocketscience.feature_spacex.data.local.dao.LaunchesDao
import com.mindera.rocketscience.feature_spacex.data.mapper.CompanyInfoMapper.toCompanyInfo
import com.mindera.rocketscience.feature_spacex.data.mapper.CompanyInfoMapper.toEntity
import com.mindera.rocketscience.feature_spacex.data.mapper.LaunchMapper.toLaunchList
import com.mindera.rocketscience.feature_spacex.data.mapper.LaunchMapper.toLaunchListEntity
import com.mindera.rocketscience.feature_spacex.data.mapper.LaunchMapper.toLaunchListModel
import com.mindera.rocketscience.feature_spacex.data.remote.api_interface.SpaceXInterface
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos
import com.mindera.rocketscience.feature_spacex.domain.model.LaunchesLists
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import com.mindera.rocketscience.feature_spacex.domain.utils.FilterAndSortLaunches
import com.mindera.rocketscience.feature_spacex.domain.utils.Resource
import com.mindera.rocketscience.feature_spacex.domain.utils.SafeApiCall
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
open class SpaceXRepositoryImpl @Inject constructor(
    private val apiInterface: SpaceXInterface,
    private val safeApiCall: SafeApiCall,
    private val launchesDao: LaunchesDao,
    private val companyInfoDao: CompanyInfoDao
) : SpaceXRepository {

    override suspend fun getLaunchesList(
        filterSuccess: Filter.FilterSuccess,
        sortOrder: Filter.SortOrder
    ): Resource<LaunchesLists> {
        return try {
            // 1. Load cached data first
            val cachedLaunches = launchesDao.getAllLaunches()
            if (cachedLaunches.isNotEmpty()) {
                return Resource.Success(
                    LaunchesLists(results = FilterAndSortLaunches(cachedLaunches.toLaunchList(),filterSuccess, sortOrder), totalResults = cachedLaunches.size)
                )
            }
            // 2. Fetch from API
            when (val response = safeApiCall.execute { apiInterface.getLaunchesList() }) {
                is Resource.Success -> {
                    // Save fresh data to DB
                    launchesDao.insertAllLaunches(response.data.toLaunchListEntity())
                    Resource.Success(
                        LaunchesLists(results = FilterAndSortLaunches(response.data.toLaunchListModel(),filterSuccess, sortOrder), totalResults = response.data.size)
                    )
                }
                is Resource.Error -> response
            }
        } catch (e: Exception) {
            Resource.Error("Failed to load launches: ${e.localizedMessage}")
        }
    }

    override suspend fun getCompanyInfo(): Resource<CompanyInfos> {
        return try {
            // 1. Load cached data first
            val cachedCompanyInfo = companyInfoDao.getCompanyInfo()
            if (cachedCompanyInfo.firstOrNull() != null) {
                return Resource.Success(cachedCompanyInfo.first().toCompanyInfo())
            }

            // 2. Fetch from API
            when (val response = safeApiCall.execute { apiInterface.getCompanyInfo() }) {
                is Resource.Success -> {
                    // Save fresh data to DB
                    companyInfoDao.insertCompanyInfo(response.data.toEntity())
                    Resource.Success(response.data.toCompanyInfo())
                }
                is Resource.Error -> response
            }
        } catch (e: Exception) {
            Resource.Error("Failed to load company info: ${e.localizedMessage}")
        }
    }
}