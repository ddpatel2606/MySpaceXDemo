package com.mindera.rocketscience.feature_spacex.domain.utils

import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter

fun FilterAndSortLaunches(
    launches: List<Launch>,
    filterSuccess: Filter.FilterSuccess,
    sortOrder: Filter.SortOrder
    ): List<Launch> {
        val filtered = launches.filter { launch ->
            when (filterSuccess) {
                Filter.FilterSuccess.ALL -> true
                Filter.FilterSuccess.SUCCESSFUL -> launch.launchSuccess == true
                Filter.FilterSuccess.FAILED -> launch.launchSuccess == false
            }
        }

        return when (sortOrder) {
            Filter.SortOrder.DEFAULT -> {
                filtered
            }
            Filter.SortOrder.ASC -> {
                filtered.sortedBy { it.launchYear }
            }
            Filter.SortOrder.DESC -> {
                filtered.sortedByDescending { it.launchYear }
            }
        }
    }