package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.model.Links
import com.mindera.rocketscience.feature_spacex.domain.model.Rocket
import com.mindera.rocketscience.feature_spacex.presentation.theme.SpacexTheme

@Composable
fun LaunchInfoCard(
    modifier: Modifier = Modifier,
    launchObj: Launch,
    onClick: (Launch) -> Unit,
) {
    val customBackGroundColor = if (isSystemInDarkTheme()) Color.Black else Color.White
    val customTextColor = if (isSystemInDarkTheme()) Color.White else Color.DarkGray
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(indication = ripple(bounded = true), interactionSource = remember {
                MutableInteractionSource()
            }) { onClick(launchObj) },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = customBackGroundColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpaceXAsyncImage(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    data = launchObj.links.missionPatchSmall,
                    contentScale = ContentScale.Crop,
                    contentDescription = stringResource(R.string.logo_description),
                    error = painterResource(R.drawable.outline_broken_image_24)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        stringResource(R.string.mission, launchObj.missionName),
                        style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor)
                    )
                    Text(
                        stringResource(
                            R.string.date_time_at,
                            launchObj.getFormattedDate(),
                            launchObj.getFormattedTime()
                        ),
                        style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor)
                    )
                    Text(
                        stringResource(
                            R.string.rocket,
                            launchObj.rocket.rocketName,
                            launchObj.rocket.rocketType
                        ),
                        style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor)
                    )
                    Text(
                        stringResource(R.string.days, launchObj.getSinceOrFromNowDays()),
                        style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor)
                    )
                }
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.outline_rocket_24),
                    contentDescription = stringResource(R.string.launch_success),
                    tint = if (launchObj.launchSuccess == true) {
                        Color(0xFF008000)
                    } else Color.Red,
                    modifier = Modifier.size(32.dp),
                )
            }
        }
    }
}


@Preview
@Composable
private fun LaunchInfoItemPreview() {
    SpacexTheme {
        Column {
            LaunchInfoCard(
                launchObj = Launch(
                    flightNumber = 1, "test", "", "2006",false, Links(
                        "", "", "", ""
                    ), rocket = Rocket("", "", "")
                ), onClick = {})
            Spacer(Modifier.size(16.dp))
            LaunchInfoCard(
                launchObj = Launch(
                    flightNumber = 1, "test", "", "2006",true, Links(
                        "", "", "", ""
                    ), rocket = Rocket("", "", "")
                ), onClick = {})
        }
    }
}
