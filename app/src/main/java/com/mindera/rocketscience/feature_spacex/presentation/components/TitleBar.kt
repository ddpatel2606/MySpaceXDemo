package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.presentation.theme.SpacexTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenterTitleAlignedTopAppBar(
    topAppBarElementColor: Color = Color.Unspecified,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    titleContent: @Composable () -> Unit = {},
    onIconClick: () -> Unit = {},
) {
    CenterAlignedTopAppBar(
        modifier = Modifier.fillMaxWidth(),
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            scrolledContainerColor = MaterialTheme.colorScheme.background,
            navigationIconContentColor = topAppBarElementColor,
            titleContentColor = topAppBarElementColor,
            actionIconContentColor = topAppBarElementColor,
            subtitleContentColor = topAppBarElementColor
        ),
        title = titleContent,
        actions = {
            IconButton(
                modifier = Modifier.semantics { testTagsAsResourceId = true }.testTag(stringResource(id = R.string.content_desc_filter)),
                onClick = onIconClick
            ) {
                Icon(
                    modifier = Modifier
                        .height(24.dp)
                        .width(24.dp),
                    painter = painterResource(
                        id = R.drawable.outline_filter_alt_24
                    ),
                    tint = MaterialTheme.colorScheme.surface,
                    contentDescription = stringResource(id = R.string.content_desc_filter)
                )
            }
        },
        scrollBehavior = scrollBehavior
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun Preview() {
    SpacexTheme {
        CenterTitleAlignedTopAppBar(
            scrollBehavior = null,
        )
    }
}
