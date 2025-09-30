package com.mindera.rocketscience.feature_spacex.domain.model

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class CompanyInfosTest {

    @Test
    fun `empty companion object returns default values`() {
        val empty = CompanyInfo.empty
        assertThat(empty.id).isEqualTo(0)
        assertThat(empty.name).isEmpty()
        assertThat(empty.founder).isEmpty()
        assertThat(empty.foundedYear).isEqualTo(0)
        assertThat(empty.employees).isEqualTo(0)
        assertThat(empty.launchSites).isEqualTo(0)
        assertThat(empty.ceo).isEmpty()
        assertThat(empty.valuation).isEqualTo(0L)
    }

    @Test
    fun `formatValuation returns billions correctly`() {
        val company = CompanyInfo(id = 1, name = "BigCo", founder = "Alice", foundedYear = 2000,
            employees = 5000, launchSites = 2, ceo = "Alice", valuation = 3_500_000_000)
        assertThat(company.formatValuation()).isEqualTo("$3.5B")
    }

    @Test
    fun `formatValuation returns millions correctly`() {
        val company = CompanyInfo(id = 2, name = "MidCo", founder = "Bob", foundedYear = 2010,
            employees = 300, launchSites = 1, ceo = "Bob", valuation = 42_500_000)
        assertThat(company.formatValuation()).isEqualTo("$42.5M")
    }

    @Test
    fun `formatValuation returns thousands correctly`() {
        val company = CompanyInfo(id = 3, name = "SmallCo", founder = "Charlie", foundedYear = 2015,
            employees = 10, launchSites = 1, ceo = "Charlie", valuation = 75_000)
        assertThat(company.formatValuation()).isEqualTo("$75.0K")
    }

    @Test
    fun `formatValuation returns exact value for less than thousand`() {
        val company = CompanyInfo(id = 4, name = "NanoCo", founder = "Dana", foundedYear = 2020,
            employees = 2, launchSites = 1, ceo = "Dana", valuation = 500)
        assertThat(company.formatValuation()).isEqualTo("$500")
    }

    @Test
    fun `CompanyInfos wraps CompanyInfo correctly`() {
        val info = CompanyInfo(id = 1, name = "SpaceX", founder = "Elon", foundedYear = 2002,
            employees = 12000, launchSites = 3, ceo = "Elon", valuation = 150_000_000_000)
        val companyInfos = CompanyInfos(company = info)

        assertThat(companyInfos.company.name).isEqualTo("SpaceX")
        assertThat(companyInfos.company.employees).isEqualTo(12000)
        assertThat(companyInfos.company.formatValuation()).isEqualTo("$150.0B")
    }
}