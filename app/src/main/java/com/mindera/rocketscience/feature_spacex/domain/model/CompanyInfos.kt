package com.mindera.rocketscience.feature_spacex.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class CompanyInfos(
    val company: CompanyInfo
)

@Parcelize
data class CompanyInfo(
    val id: Int,
    val name: String,
    val founder: String,
    val foundedYear: Int,
    val employees: Int,
    val launchSites: Int,
    val ceo: String,
    val valuation: Long,
) : Parcelable {
    companion object {
        val empty = CompanyInfo(
            id = 0,
            name = "",
            founder = "",
            foundedYear = 0,
            employees = 0,
            launchSites = 0,
            ceo = "",
            valuation = 0L,
        )
    }

    fun formatValuation(): String {
        return when {
            valuation >= 1_000_000_000 -> "$${"%.1f".format(valuation / 1_000_000_000.0)}B"
            valuation >= 1_000_000 -> "$${"%.1f".format(valuation / 1_000_000.0)}M"
            valuation >= 1_000 -> "$${"%.1f".format(valuation / 1_000.0)}K"
            else -> "$$valuation"
        }
    }
}