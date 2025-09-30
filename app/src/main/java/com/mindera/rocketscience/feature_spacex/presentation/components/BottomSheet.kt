package com.mindera.rocketscience.feature_spacex.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mindera.rocketscience.R


@Composable
@Preview
fun FiltersBottomSheetContent(
    onApply: (Filter.FilterSuccess, Filter.SortOrder) -> Unit = { _, _ -> }
) {
    var selectedSuccess by remember { mutableStateOf(Filter.FilterSuccess.ALL) }
    var selectedOrder by remember { mutableStateOf(Filter.SortOrder.DEFAULT) }
    val customTextColor = if (isSystemInDarkTheme()) Color.White else Color.DarkGray

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(stringResource(R.string.filter_by_launch_status), style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor))
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Filter.FilterSuccess.entries.forEach { option ->
                FilterChip(
                    selected = selectedSuccess == option,
                    onClick = { selectedSuccess = option },
                    label = {
                        Text(
                            option.name.uppercase(), style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor))
                    }
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(stringResource(R.string.sort_by_year), style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor))
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Filter.SortOrder.entries.forEach { option ->
                FilterChip(
                    selected = selectedOrder == option,
                    onClick = { selectedOrder = option },
                    label = { Text(option.name, style = MaterialTheme.typography.bodyMedium.copy(color = customTextColor)) }
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonDefaults.outlinedButtonColors(containerColor =Color.White,
                contentColor =MaterialTheme.colorScheme.surfaceTint),
            onClick = { selectedSuccess = Filter.FilterSuccess.ALL; selectedOrder = Filter.SortOrder.DEFAULT }
        ) {
            Text(stringResource(R.string.reset_filter))
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { onApply(selectedSuccess, selectedOrder) }
        ) {
            Text(stringResource(R.string.apply_filter))
        }
    }
}