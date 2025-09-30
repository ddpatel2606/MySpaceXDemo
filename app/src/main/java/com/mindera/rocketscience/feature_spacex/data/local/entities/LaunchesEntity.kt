package com.mindera.rocketscience.feature_spacex.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class LaunchesEntity(
    @PrimaryKey
    @ColumnInfo(name = "flight_number")
    val flightNumber: Int = 0,
    @ColumnInfo(name = "mission_name")
    var missionName: String = "",
    @ColumnInfo(name = "rocket_id")
    var rocketId: String = "",
    @ColumnInfo(name = "rocket_name")
    var rocketName: String = "",
    @ColumnInfo(name = "rocket_type")
    var rocketType: String = "",
    @ColumnInfo(name = "mission_patch_small")
    var missionPatchSmallImg: String = "",
    @ColumnInfo(name = "article_link")
    var articleLink: String = "",
    @ColumnInfo(name = "wikipedia")
    var wikipediaLink: String = "",
    @ColumnInfo(name = "video_link")
    var videoLink: String = "",
    @ColumnInfo(name = "launch_success")
    var isLaunchSuccess: Boolean = false,
    @ColumnInfo(name = "launch_date_unix")
    var launchDate: String = "",
    @ColumnInfo(name = "launch_year")
    var launchYear: String = "",
)