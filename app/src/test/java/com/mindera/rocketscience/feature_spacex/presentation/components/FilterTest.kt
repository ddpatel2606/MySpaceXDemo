package com.mindera.rocketscience.feature_spacex.presentation.components

import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.model.Links
import com.mindera.rocketscience.feature_spacex.domain.model.Rocket
import com.mindera.rocketscience.feature_spacex.domain.utils.FilterAndSortLaunches
import org.junit.Test

class FilterTest {

    private val launch1 = Launch(
        flightNumber = 1,
        missionName = "FalconSat",
        launchDate = "2006-03-24T22:30:00",
        launchYear = "2006",
        launchSuccess = true,
        links = Links(null, null, null, null),
        rocket = Rocket("falcon1", "Falcon 1", "Merlin A")
    )

    private val launch2 = Launch(
        flightNumber = 2,
        missionName = "DemoSat",
        launchDate = "2007-03-21T22:30:00",
        launchYear = "2007",
        launchSuccess = false,
        links = Links(null, null, null, null),
        rocket = Rocket("falcon2", "Falcon 2", "Merlin B")
    )

    private val launch3 = Launch(
        flightNumber = 3,
        missionName = "TestSat",
        launchDate = "2008-03-21T22:30:00",
        launchYear = "2008",
        launchSuccess = null,
        links = Links(null, null, null, null),
        rocket = Rocket("falcon3", "Falcon 3", "Merlin C")
    )

    private val launches = listOf(launch1, launch2, launch3)

    @Test
    fun `Filter ALL Sort DEFAULT returns original list`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.ALL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEqualTo(launches)
    }

    @Test
    fun `Filter SUCCESSFUL Sort DEFAULT returns only successful launches`() {
        val result =FilterAndSortLaunches(launches, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DEFAULT)
        assertThat(result).containsExactly(launch1)
    }

    @Test
    fun `Filter FAILED Sort DEFAULT returns only failed launches`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.FAILED, Filter.SortOrder.DEFAULT)
        assertThat(result).containsExactly(launch2)
    }

    @Test
    fun `Filter ALL Sort ASC sorts by launchYear ascending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)
        assertThat(result).containsExactly(launch1, launch2, launch3).inOrder()
    }

    @Test
    fun `Filter ALL Sort DESC sorts by launchYear descending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.ALL, Filter.SortOrder.DESC)
        assertThat(result).containsExactly(launch3, launch2, launch1).inOrder()
    }

    @Test
    fun `Filter SUCCESSFUL Sort ASC returns successful launches sorted ascending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.ASC)
        assertThat(result).containsExactly(launch1)
    }

    @Test
    fun `Filter SUCCESSFUL Sort DESC returns successful launches sorted descending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DESC)
        assertThat(result).containsExactly(launch1)
    }

    @Test
    fun `Filter FAILED Sort ASC returns failed launches sorted ascending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.FAILED, Filter.SortOrder.ASC)
        assertThat(result).containsExactly(launch2)
    }

    @Test
    fun `Filter FAILED Sort DESC returns failed launches sorted descending`() {
        val result = FilterAndSortLaunches(launches, Filter.FilterSuccess.FAILED, Filter.SortOrder.DESC)
        assertThat(result).containsExactly(launch2)
    }

    @Test
    fun `Edge Case Empty input list returns empty list`() {
        val result = FilterAndSortLaunches(emptyList(), Filter.FilterSuccess.ALL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEmpty()
    }

    @Test
    fun `Edge Case All launches successful Filter SUCCESSFUL returns all`() {
        val allSuccessful = listOf(launch1.copy(launchSuccess = true), launch2.copy(launchSuccess = true))
        val result = FilterAndSortLaunches(allSuccessful, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEqualTo(allSuccessful)
    }

    @Test
    fun `Edge Case All launches failed Filter FAILED returns all`() {
        val allFailed = listOf(launch1.copy(launchSuccess = false), launch2.copy(launchSuccess = false))
        val result = FilterAndSortLaunches(allFailed, Filter.FilterSuccess.FAILED, Filter.SortOrder.DEFAULT)
        assertThat(result).isEqualTo(allFailed)
    }

    @Test
    fun `Edge Case No successful launches Filter SUCCESSFUL returns empty list`() {
        val noSuccess = listOf(launch2.copy(launchSuccess = false), launch3.copy(launchSuccess = null))
        val result = FilterAndSortLaunches(noSuccess, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEmpty()
    }

    @Test
    fun `Edge Case No failed launches Filter FAILED returns empty list`() {
        val noFailed = listOf(launch1.copy(launchSuccess = true), launch3.copy(launchSuccess = null))
        val result = FilterAndSortLaunches(noFailed, Filter.FilterSuccess.FAILED, Filter.SortOrder.DEFAULT)
        assertThat(result).isEmpty()
    }

    @Test
    fun `Edge Case Launches with null launchSuccess Filter SUCCESSFUL excludes nulls`() {
        val withNull = listOf(launch3)
        val result = FilterAndSortLaunches(withNull, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEmpty()
    }

    @Test
    fun `Edge Case Launches with null launchSuccess Filter FAILED excludes nulls`() {
        val withNull = listOf(launch3)
        val result = FilterAndSortLaunches(withNull, Filter.FilterSuccess.FAILED, Filter.SortOrder.DEFAULT)
        assertThat(result).isEmpty()
    }

    @Test
    fun `Edge Case Launches with null launchYear Sort ASC DESC`() {
        val launchWithNullYear = launch1.copy(launchYear = "")
        val list = listOf(launchWithNullYear, launch2)
        val asc = FilterAndSortLaunches(list, Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)
        val desc = FilterAndSortLaunches(list, Filter.FilterSuccess.ALL, Filter.SortOrder.DESC)
        assertThat(asc.first().launchYear).isEmpty()
        assertThat(desc.last().launchYear).isEmpty()
    }

    @Test
    fun `Edge Case Launches with same launchYear Sort ASC DESC`() {
        val sameYear = launch1.copy(launchYear = "2006")
        val list = listOf(sameYear, launch1)
        val asc = FilterAndSortLaunches(list, Filter.FilterSuccess.ALL, Filter.SortOrder.ASC)
        val desc = FilterAndSortLaunches(list, Filter.FilterSuccess.ALL, Filter.SortOrder.DESC)
        assertThat(asc).containsExactly(sameYear, launch1).inOrder()
        assertThat(desc).containsExactly(sameYear, launch1).inOrder()
    }

    @Test
    fun `Edge Case List with single launch all filter sort combinations`() {
        val single = listOf(launch1)
        val resultAllDefault = FilterAndSortLaunches(single, Filter.FilterSuccess.ALL, Filter.SortOrder.DEFAULT)
        val resultSuccessAsc = FilterAndSortLaunches(single, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.ASC)
        val resultFailedDesc = FilterAndSortLaunches(single, Filter.FilterSuccess.FAILED, Filter.SortOrder.DESC)

        assertThat(resultAllDefault).containsExactly(launch1)
        assertThat(resultSuccessAsc).containsExactly(launch1)
        assertThat(resultFailedDesc).isEmpty()
    }

    @Test
    fun `Filter ALL Sort DEFAULT mixed launch success preserves original order`() {
        val mixed = listOf(launch1, launch2, launch3)
        val result = FilterAndSortLaunches(mixed, Filter.FilterSuccess.ALL, Filter.SortOrder.DEFAULT)
        assertThat(result).isEqualTo(mixed)
    }

    @Test
    fun `Filter SUCCESSFUL Sort DEFAULT mixed launch success keeps only successful`() {
        val mixed = listOf(launch1, launch2, launch3)
        val result = FilterAndSortLaunches(mixed, Filter.FilterSuccess.SUCCESSFUL, Filter.SortOrder.DEFAULT)
        assertThat(result).containsExactly(launch1)
    }

    @Test
    fun `Filter FAILED Sort DEFAULT mixed launch success keeps only failed`() {
        val mixed = listOf(launch1, launch2, launch3)
        val result = FilterAndSortLaunches(mixed, Filter.FilterSuccess.FAILED, Filter.SortOrder.DEFAULT)
        assertThat(result).containsExactly(launch2)
    }
}