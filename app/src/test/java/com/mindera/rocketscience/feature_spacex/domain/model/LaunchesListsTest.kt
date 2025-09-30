package com.mindera.rocketscience.feature_spacex.domain.model

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId


class LaunchesListsTest {

    private val rocket = Rocket(
        rocketId = "falcon9",
        rocketName = "Falcon 9",
        rocketType = "FT"
    )

    private val links = Links(
        missionPatchSmall = "http://example.com/patch.png",
        articleLink = "http://example.com/article",
        wikipediaLink = "http://example.com/wiki",
        videoLink = "http://example.com/video"
    )

    @Test
    fun `getFormattedDate returns correct dd-MM-yyyy`() {
        val launch = Launch(
            flightNumber = 1,
            missionName = "FalconSat",
            launchDate = "2006-03-24T22:30:00",
            launchYear = "2006",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getFormattedDate()).isEqualTo("24-03-2006")
    }

    @Test
    fun `getFormattedTime returns correct h mm a`() {
        val launch = Launch(
            flightNumber = 1,
            missionName = "FalconSat",
            launchDate = "2006-03-24T22:30:00",
            launchYear = "2006",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getFormattedTime()).isEqualTo("10:30 pm")
    }

    @Test
    fun `getSinceOrFromNowDays returns since X days ago for past date`() {
        val pastDate = LocalDate.now().minusDays(5).atStartOfDay(ZoneId.systemDefault()).toInstant().toString()
        val launch = Launch(
            flightNumber = 1,
            missionName = "FalconSat",
            launchDate = pastDate,
            launchYear = "2020",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getSinceOrFromNowDays()).isEqualTo("since 5 days ago")
    }

    @Test
    fun `getSinceOrFromNowDays returns from in X days for future date`() {
        val futureDate = LocalDate.now().plusDays(3).atStartOfDay(ZoneId.systemDefault()).toInstant().toString()
        val launch = Launch(
            flightNumber = 2,
            missionName = "Starlink",
            launchDate = futureDate,
            launchYear = "2025",
            launchSuccess = null,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getSinceOrFromNowDays()).isEqualTo("from in 3 days")
    }

    @Test
    fun `getSinceOrFromNowDays returns today for current date`() {
        val todayDate = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toString()
        val launch = Launch(
            flightNumber = 3,
            missionName = "TodayLaunch",
            launchDate = todayDate,
            launchYear = "2025",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getSinceOrFromNowDays()).isEqualTo("today")
    }

    @Test
    fun `getSinceOrFromNowDays returns empty for empty date`() {
        val launch = Launch(
            flightNumber = 4,
            missionName = "EmptyDate",
            launchDate = "",
            launchYear = "2025",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )

        assertThat(launch.getSinceOrFromNowDays()).isEmpty()
    }

    @Test
    fun `LaunchesLists wraps Launch list correctly`() {
        val launch1 = Launch(
            flightNumber = 1,
            missionName = "FalconSat",
            launchDate = "2006-03-24T22:30:00",
            launchYear = "2006",
            launchSuccess = true,
            links = links,
            rocket = rocket
        )
        val launch2 = Launch(
            flightNumber = 2,
            missionName = "DemoSat",
            launchDate = "2007-03-21T22:30:00",
            launchYear = "2007",
            launchSuccess = false,
            links = links,
            rocket = rocket
        )

        val launchesLists = LaunchesLists(
            results = listOf(launch1, launch2),
            totalResults = 2
        )

        assertThat(launchesLists.results).hasSize(2)
        assertThat(launchesLists.totalResults).isEqualTo(2)
        assertThat(launchesLists.results[0].missionName).isEqualTo("FalconSat")
    }
}

