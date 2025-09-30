package com.mindera.rocketscience.feature_spacex.data.remote.api_interface

import com.mindera.rocketscience.feature_spacex.data.remote.models.CompanyInfoModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.LaunchesListModel
import retrofit2.http.GET

interface SpaceXInterface {

    @GET("launches")
    suspend fun getLaunchesList(): List<LaunchesListModel>

    @GET("info")
    suspend fun getCompanyInfo(): CompanyInfoModel

}