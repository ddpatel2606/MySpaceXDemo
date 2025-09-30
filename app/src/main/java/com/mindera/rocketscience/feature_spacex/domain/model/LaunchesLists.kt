package com.mindera.rocketscience.feature_spacex.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import java.util.Locale

data class LaunchesLists(
    val results: List<Launch>,
    val totalResults: Int
)

@Parcelize
data class Launch(
    val flightNumber: Int,
    val missionName: String,
    val launchDate: String,
    val launchYear: String,
    val launchSuccess: Boolean?,
    val links: Links,
    val rocket: Rocket,
) : Parcelable {

    fun getFormattedDate(): String {
        val sourceFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        val targetFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())

        return try {
            val date = sourceFormat.parse(launchDate) ?: ""
            targetFormat.format(date)
        } catch (e: ParseException) {
            ""
        }
    }

    fun getFormattedTime(): String {
        val sourceFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        val targetFormat = SimpleDateFormat("h:mm a", Locale.getDefault())

        return try {
            val date = sourceFormat.parse(launchDate) ?: ""
            targetFormat.format(date)
        } catch (e: ParseException) {
            ""
        }
    }

    fun getSinceOrFromNowDays(): String {
        if(launchDate.isEmpty()) return ""
        val launchDate = Instant.parse(launchDate)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()

        val today = LocalDate.now()
        val days = ChronoUnit.DAYS.between(launchDate, today)

        return when {
            days > 0 -> "since $days days ago"
            days < 0 -> "from in ${-days} days"
            else -> "today"
        }
    }
}

@Parcelize
data class Links(
    val missionPatchSmall: String?,
    val articleLink: String?,
    val wikipediaLink: String?,
    val videoLink: String?
) : Parcelable

@Parcelize
data class Rocket(
    val rocketId: String,
    val rocketName: String,
    val rocketType: String,
) : Parcelable