package com.mindera.rocketscience.feature_spacex.data.mapper

import com.mindera.rocketscience.feature_spacex.data.local.entities.CompanyInfoEntity
import com.mindera.rocketscience.feature_spacex.data.remote.models.CompanyInfoModel
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfo
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos

object CompanyInfoMapper {

    fun CompanyInfoEntity.toCompanyInfo() = CompanyInfos(
            company = CompanyInfo(
                id = id,
                name = name,
                founder = founder,
                foundedYear = founded,
                employees = employees,
                launchSites = launchSites,
                ceo = ceo,
                valuation = valuation
            )
        )

    fun CompanyInfoModel.toEntity()= CompanyInfoEntity(
        name = name,
        founder = founder,
        founded = founded,
        employees = employees,
        ceo = ceo,
        valuation = valuation,
        launchSites = launchSites
    )

    fun CompanyInfoModel.toCompanyInfo()= CompanyInfos(
            company = CompanyInfo(
                id = 0, // fixed row id for DB
                name = name,
                founder = founder,
                foundedYear = founded,
                employees = employees,
                launchSites = launchSites,
                ceo = ceo,
                valuation = valuation
            )
        )
}