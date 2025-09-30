package com.mindera.rocketscience.feature_spacex.data.remote.models

import com.google.gson.annotations.SerializedName

data class CompanyInfoModel(
    @SerializedName("name") val name: String,
    @SerializedName("founder") val founder: String,
    @SerializedName("founded") val founded: Int,
    @SerializedName("employees") val employees: Int,
    @SerializedName("launch_sites") val launchSites: Int,
    @SerializedName("ceo") val ceo: String,
    @SerializedName("valuation") val valuation: Long,
)