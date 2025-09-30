package com.mindera.rocketscience.feature_spacex.data.mapper

import com.mindera.rocketscience.feature_spacex.data.local.entities.LaunchesEntity
import com.mindera.rocketscience.feature_spacex.data.remote.models.LaunchesListModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.LinksModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.RocketModel
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.model.Links
import com.mindera.rocketscience.feature_spacex.domain.model.Rocket

object LaunchMapper {

    fun LaunchesEntity.toLaunch() = Launch(
            flightNumber = flightNumber,
            missionName = missionName,
            launchDate = launchDate,
            launchYear = launchYear,
            launchSuccess = isLaunchSuccess,
            rocket = Rocket(
                rocketId = rocketId,
                rocketName = rocketName,
                rocketType = rocketType
            ),
            links = Links(
                missionPatchSmall = missionPatchSmallImg,
                articleLink = articleLink,
                wikipediaLink = wikipediaLink,
                videoLink = videoLink
            )
        )

    fun LaunchesListModel.toEntity()= LaunchesEntity(
            flightNumber = flightNumber,
            missionName = missionName,
            rocketId = rocket.rocketId,
            rocketName = rocket.rocketName,
            rocketType = rocket.rocketType,
            launchDate = launchDate,
            launchYear = launchYear,
            isLaunchSuccess = launchSuccess,
            videoLink = links.videoLink ?: "",
            missionPatchSmallImg = links.missionPatchSmall ?: "",
            articleLink = links.articleLink ?: "",
            wikipediaLink = links.wikipediaLink ?: "",
        )

    fun List<LaunchesEntity>.toLaunchList() = this.map { it.toLaunch() }

    fun List<LaunchesListModel>.toLaunchListEntity() = this.map { it.toEntity() }

    fun List<LaunchesListModel>.toLaunchListModel() = this.map { it.toLaunch() }

    fun LaunchesListModel.toLaunch() = Launch(
            flightNumber = flightNumber,
            missionName = missionName,
            launchDate = launchDate,
            launchSuccess = launchSuccess,
            launchYear = launchYear,
            rocket = rocket.toRocket(),
            links = links.toLink()
        )

    fun RocketModel.toRocket() = Rocket(
            rocketId = rocketId, rocketName = rocketName, rocketType = rocketType
        )

    fun LinksModel.toLink()= Links(
            missionPatchSmall = missionPatchSmall,
            articleLink = articleLink,
            wikipediaLink = wikipediaLink,
            videoLink = videoLink
        )
}