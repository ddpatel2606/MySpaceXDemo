package com.mindera.rocketscience.feature_spacex.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CompanyInfoEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Int = 0, // Always one row
    @ColumnInfo(name = "name")
    var name: String = "",
    @ColumnInfo(name = "founder")
    var founder: String = "",
    @ColumnInfo(name = "founded")
    var founded: Int = 0,
    @ColumnInfo(name = "employees")
    var employees: Int = 0,
    @ColumnInfo(name = "ceo")
    var ceo: String = "",
    @ColumnInfo(name = "valuation")
    var valuation: Long = 0,
    @ColumnInfo(name = "launch_sites")
    var launchSites: Int = 0
)