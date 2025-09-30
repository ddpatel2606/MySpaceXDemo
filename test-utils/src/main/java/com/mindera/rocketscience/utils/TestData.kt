package com.mindera.rocketscience.utils

import com.mindera.rocketscience.feature_spacex.data.local.entities.CompanyInfoEntity
import com.mindera.rocketscience.feature_spacex.data.local.entities.LaunchesEntity
import com.mindera.rocketscience.feature_spacex.data.remote.models.CompanyInfoModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.LaunchesListModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.LinksModel
import com.mindera.rocketscience.feature_spacex.data.remote.models.RocketModel
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfo
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfos
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.model.LaunchesLists
import com.mindera.rocketscience.feature_spacex.domain.model.Links
import com.mindera.rocketscience.feature_spacex.domain.model.Rocket

// Fake Entities and DTOs
val fakeLaunchEntity1 = LaunchesEntity(
    flightNumber = 1,
    missionName = "FalconSat",
    rocketId = "falcon1",
    rocketName = "Falcon 1",
    rocketType = "Merlin A",
    missionPatchSmallImg = "https://images2.imgbox.com/3c/0e/T8iJcSN3_o.png",
    articleLink = "https://www.space.com/2196-spacex-inaugural-falcon-1-rocket-lost-launch.html",
    wikipediaLink = "https://en.wikipedia.org/wiki/DemoSat",
    videoLink = "https://www.youtube.com/watch?v=0a_00nJ_Y88",
    isLaunchSuccess = false,
    launchDate = "2006-03-24T22:30:00.000Z",
    launchYear = "2006"
)

val fakeLaunchEntity2 = LaunchesEntity(
    flightNumber = 2,
    missionName = "Trailblazer",
    rocketId = "falcon1",
    rocketName = "Falcon 1",
    rocketType = "Merlin A",
    missionPatchSmallImg = "https://images2.imgbox.com/4f/e3/I0lkuJ2e_o.png",
    articleLink = "https://en.wikipedia.org/wiki/Trailblazer_(satellite)",
    wikipediaLink = "https://en.wikipedia.org/wiki/Trailblazer_(satellite)",
    videoLink = "https://www.youtube.com/watch?v=Lk4zQ2wP-Nc",
    isLaunchSuccess = false,
    launchDate = "2007-03-24T22:30:00.000Z",
    launchYear = "2008"
)


val fakeLaunchModel1 = LaunchesListModel(
    flightNumber = 1,
    missionName = "FalconSat",
    launchDate = "2006-03-24T22:30:00.000Z",
    rocket = RocketModel(
        rocketId = "falcon1",
        rocketName = "Falcon 1",
        rocketType = "Merlin A"
    ),
    launchSuccess = false,
    links = LinksModel(
        missionPatchSmall = "https://images2.imgbox.com/3c/0e/T8iJcSN3_o.png",
        articleLink = "https://www.space.com/2196-spacex-inaugural-falcon-1-rocket-lost-launch.html",
        wikipediaLink = "https://en.wikipedia.org/wiki/DemoSat",
        videoLink = "https://www.youtube.com/watch?v=0a_00nJ_Y88"
    ),
    launchYear = "2006"
)

val fakeLaunchModel2 = LaunchesListModel(
    flightNumber = 2,
    missionName = "Trailblazer",
    launchDate = "2008-08-03T03:34:00.000Z",
    rocket = RocketModel(
        rocketId = "falcon1",
        rocketName = "Falcon 1",
        rocketType = "Merlin A"
    ),
    launchSuccess = false,
    links = LinksModel(
        missionPatchSmall = "https://images2.imgbox.com/4f/e3/I0lkuJ2e_o.png",
        articleLink = "https://en.wikipedia.org/wiki/Trailblazer_(satellite)",
        wikipediaLink = "https://en.wikipedia.org/wiki/Trailblazer_(satellite)",
        videoLink = "https://www.youtube.com/watch?v=Lk4zQ2wP-Nc"
    ),
    launchYear = "2008"
)

val fakeCompanyInfoEntity1 = CompanyInfoEntity(
    id = 1,
    name = "SpaceX",
    founder = "Elon Musk",
    founded = 2002,
    employees = 9500,
    ceo = "Elon Musk",
    valuation = 74_000_000_000, // $74B
    launchSites = 3
)

val fakeCompanyInfoEntity2 = CompanyInfoEntity(
    id = 2,
    name = "SpaceX Test",
    founder = "Test Founder",
    founded = 2010,
    employees = 1200,
    ceo = "Jane Doe",
    valuation = 5_000_000_000, // $5B
    launchSites = 1
)

val fakeCompanyInfoEntity3 = CompanyInfoEntity(
    id = 3,
    name = "Mars Exploration Ltd",
    founder = "John Carter",
    founded = 2025,
    employees = 300,
    ceo = "Sarah Connor",
    valuation = 1_500_000_000, // $1.5B
    launchSites = 2
)

val fakeCompanyInfoModel1 = CompanyInfoModel(
    name = "SpaceX",
    founder = "Elon Musk",
    founded = 2002,
    employees = 9500,
    launchSites = 3,
    ceo = "Elon Musk",
    valuation = 74_000_000_000 // $74B
)

val fakeCompanyInfoModel2 = CompanyInfoModel(
    name = "Blue Origin",
    founder = "Jeff Bezos",
    founded = 2000,
    employees = 3500,
    launchSites = 2,
    ceo = "Bob Smith",
    valuation = 9_000_000_000 // $9B
)

val fakeCompanyInfoModel3 = CompanyInfoModel(
    name = "Rocket Lab",
    founder = "Peter Beck",
    founded = 2006,
    employees = 1500,
    launchSites = 1,
    ceo = "Peter Beck",
    valuation = 1_400_000_000 // $1.4B
)

val fakeLaunchesList = LaunchesLists(
    results = listOf(
        Launch(
            flightNumber = 1,
            missionName = "FalconSat",
            launchDate = "2006-03-24T22:30:00.000Z",
            launchYear = "2006",
            launchSuccess = true,
            links = Links(
                missionPatchSmall = "http://example.com/patch.png",
                articleLink = "https://www.space.com/2196-spacex-inaugural-falcon-1-rocket-lost-launch.html",
                wikipediaLink = "http://example.com/wiki",
                videoLink = "http://example.com/video"
            ),
            rocket = Rocket(
                rocketId = "falcon1",
                rocketName = "Falcon 1",
                rocketType = "Merlin A"
            )
        ),
        Launch(
            flightNumber = 2,
            missionName = "FalconTue",
            launchDate = "2006-03-23T22:30:00.000Z",
            launchYear = "2006",
            launchSuccess = true,
            links = Links(
                missionPatchSmall = "http://example.com/patch.png",
                articleLink = "https://www.space.com/2196-spacex-inaugural-falcon-1-rocket-lost-launch.html",
                wikipediaLink = "http://example.com/wiki",
                videoLink = "http://example.com/video"
            ),
            rocket = Rocket(
                rocketId = "falcon2",
                rocketName = "Falcon 2",
                rocketType = "Merlin B"
            )
        )
    ),
    totalResults = 2
)

val fakeCompanyInfo = CompanyInfos(
    company = CompanyInfo(
        id = 1,
        name = "SpaceX",
        founder = "Elon Musk",
        foundedYear = 2002,
        employees = 12000,
        launchSites = 3,
        ceo = "Elon Musk",
        valuation = 150_000_000_000
    )
)