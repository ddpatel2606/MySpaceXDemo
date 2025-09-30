package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.presentation.theme.SpacexTheme

@Preview
@Composable
fun EmptyView(
    modifier: Modifier = Modifier,
    data: String = ""
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier.size(48.dp),
            painter = painterResource(id = R.drawable.outline_broken_image_24),
            contentDescription = stringResource(
                id = R.string.no_stays_image_content_desc
            )
        )
        if (data.isNotEmpty()) {
            Text(
                text = data,
                lineHeight = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    SpacexTheme {
        EmptyView(modifier = Modifier,"Empty Data")
    }
}
