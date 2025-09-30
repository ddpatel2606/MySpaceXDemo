package com.mindera.rocketscience.feature_spacex.data.remote.models

import com.google.gson.annotations.SerializedName

data class LaunchesListModel(
    @SerializedName("flight_number") val flightNumber: Int,
    @SerializedName("mission_name") val missionName: String,
    @SerializedName("launch_date_utc") val launchDate: String,
    @SerializedName("rocket") val rocket: RocketModel,
    @SerializedName("launch_success") val launchSuccess: Boolean,
    @SerializedName("links") val links: LinksModel,
    @SerializedName("launch_year") val launchYear: String,
)

data class RocketModel(
    @SerializedName("rocket_id") val rocketId: String,
    @SerializedName("rocket_name") val rocketName: String,
    @SerializedName("rocket_type") val rocketType: String,
)

data class LinksModel(
    @SerializedName("mission_patch_small") val missionPatchSmall: String?,
    @SerializedName("article_link") val articleLink: String?,
    @SerializedName("wikipedia") val wikipediaLink: String?,
    @SerializedName("video_link") val videoLink: String?,
)
