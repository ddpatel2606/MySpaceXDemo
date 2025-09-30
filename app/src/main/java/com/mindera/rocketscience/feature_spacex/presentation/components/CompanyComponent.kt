package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.domain.model.CompanyInfo

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CompanyInfoCard(
    companyInfo: CompanyInfo,
    errorCompanyInfo: String
) {
    val customTextColor= if (isSystemInDarkTheme()) Color.White else Color.DarkGray

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(0.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Header
            HeaderTitle(stringResource(R.string.company))

            if(errorCompanyInfo.isNotEmpty()) {
                EmptyView(modifier = Modifier.fillMaxWidth(),"")
            }else  {
                Spacer(modifier = Modifier.height(8.dp))
                // Body text with formatted string
                Text(
                    text = stringResource(
                        R.string.was_founded_by_in_it_has_now_employees_launch_sites_and_is_valued_at_usd,
                        companyInfo.name,
                        companyInfo.founder,
                        companyInfo.foundedYear,
                        companyInfo.employees,
                        companyInfo.launchSites,
                        companyInfo.formatValuation()
                    ),
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 17.sp,
                        lineHeight = 22.sp,
                        color = customTextColor
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
            }
        }
    }
}

@Composable
fun HeaderTitle(title: String) {
    val customTextColor = if (isSystemInDarkTheme()) Color.Black else Color.DarkGray
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(color = customTextColor),
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.inversePrimary)
            .padding(8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewCompanyInfoCard() {
    Column {
        CompanyInfoCard(
            companyInfo = CompanyInfo(1, "Tesla", "Elon Musk", 2003, 1000, 4, "Elon Musk", 23223L),
            errorCompanyInfo = ""
        )
        Spacer(Modifier.height(16.dp))
        CompanyInfoCard(
            companyInfo = CompanyInfo(1, "Tesla", "Elon Musk", 2003, 1000, 4, "Elon Musk", 23223L),
            errorCompanyInfo = "No data"
        )
    }
}