package com.mindera.rocketscience.feature_spacex.presentation.launcheslists

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.domain.model.Launch
import com.mindera.rocketscience.feature_spacex.domain.model.Links
import com.mindera.rocketscience.feature_spacex.domain.model.Rocket
import com.mindera.rocketscience.feature_spacex.presentation.components.CenterTitleAlignedTopAppBar
import com.mindera.rocketscience.feature_spacex.presentation.components.CompanyInfoCard
import com.mindera.rocketscience.feature_spacex.presentation.components.EmptyView
import com.mindera.rocketscience.feature_spacex.presentation.components.Filter
import com.mindera.rocketscience.feature_spacex.presentation.components.FiltersBottomSheetContent
import com.mindera.rocketscience.feature_spacex.presentation.components.HeaderTitle
import com.mindera.rocketscience.feature_spacex.presentation.components.LaunchInfoCard
import com.mindera.rocketscience.feature_spacex.presentation.components.LoadingComponent
import com.mindera.rocketscience.feature_spacex.presentation.navigation.DefaultLaunchNavigator
import com.mindera.rocketscience.feature_spacex.presentation.theme.SpacexTheme
import com.mindera.rocketscience.feature_spacex.presentation.theme.dimens
import kotlinx.coroutines.launch

@Composable
fun LaunchesListScreen(
    viewModel: LaunchesListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalContext.current

    val lifeCycle = LocalLifecycleOwner.current
    LaunchedEffect(lifeCycle) {
        lifeCycle.repeatOnLifecycle(state = Lifecycle.State.STARTED) {
            with(viewModel) {
                getCompanyInfoList()
                getLaunchesList()
            }
        }
    }

    LaunchesListContent(state = state, navigateToDetails = { launch ->
        DefaultLaunchNavigator().openLaunchDetails(activity, launch)
    }, navigateToFilter = {
        viewModel.setFilterBottomSheetVisibility(true)
    }, toggleBottomSheet = { isVisible, filterResult ->
        filterResult?.let {
            viewModel.applyFilter(it.first, it.second)
        }
        viewModel.setFilterBottomSheetVisibility(isVisible)
    })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LaunchesListContent(
    state: LaunchesListViewModel.UiState,
    navigateToDetails: (Launch) -> Unit,
    navigateToFilter: () -> Unit,
    toggleBottomSheet: (shouldShowBottomSheet: Boolean, Pair<Filter.FilterSuccess, Filter.SortOrder>?) -> Unit,
) {
    Box(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .fillMaxSize()
    ) {
        val snackBarHostState = remember { SnackbarHostState() }
        val coroutineScope = rememberCoroutineScope()
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        var filterResult by remember { mutableStateOf<Pair<Filter.FilterSuccess, Filter.SortOrder>?>(null) }

        val scrollBehavior =
            TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
        val isCollapsed =
            remember { derivedStateOf { scrollBehavior.state.collapsedFraction > 0.5 } }
        val topAppBarElementColor = if (isCollapsed.value) {
            MaterialTheme.colorScheme.onSurface
        } else {
            MaterialTheme.colorScheme.onPrimary
        }

        val topAppBarAlpha = 1 - scrollBehavior.state.overlappedFraction

        LaunchedEffect(state.errorLaunchesList) {
            if (state.errorLaunchesList.isNotEmpty()) {
                coroutineScope.launch {
                    snackBarHostState.showSnackbar(
                        message = state.errorLaunchesList,
                        duration = SnackbarDuration.Short
                    )
                }
            }
        }

        LaunchedEffect(state.errorCompanyInfo) {
            if (state.errorCompanyInfo.isNotEmpty()) {
                coroutineScope.launch {
                    snackBarHostState.showSnackbar(
                        message = state.errorCompanyInfo,
                        duration = SnackbarDuration.Short
                    )
                }
            }
        }

        Scaffold(modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection), topBar = {
            Column {
                CenterTitleAlignedTopAppBar(
                    topAppBarElementColor = topAppBarElementColor, titleContent = {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(id = R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Start,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }, scrollBehavior = scrollBehavior, onIconClick = navigateToFilter
                )
                AnimatedVisibility(topAppBarAlpha > 0.0F) {
                    CompanyInfoCard(state.companyInfo.company, state.errorCompanyInfo)
                }
            }
        }, snackbarHost = {
            SnackbarHost(
                modifier = Modifier, hostState = snackBarHostState
            )
        }) { scaffoldPadding ->
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(
                        scaffoldPadding
                    )
                    .fillMaxSize()
            ) {
                if (state.isLoadingLaunchesList) {
                    LoadingComponent()
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        item {
                            // Header
                            HeaderTitle(stringResource(R.string.launches))
                        }
                        if (state.launchesLists.isEmpty()) {
                            item {
                                EmptyView(
                                    modifier = Modifier.fillMaxSize(),
                                    stringResource(R.string.no_launches_to_show)
                                )
                            }
                        } else {
                            items(state.launchesLists.size) { index ->
                                if (index == 0) {
                                    Spacer(modifier = Modifier.height(MaterialTheme.dimens.xs))
                                }
                                LaunchInfoCard(
                                    modifier = Modifier.animateItem(
                                        fadeInSpec = tween(
                                            durationMillis = 500, easing = LinearOutSlowInEasing
                                        )
                                    ), launchObj = state.launchesLists[index]
                                ) {
                                    navigateToDetails(state.launchesLists[index])
                                }
                            }
                        }
                    }
                }
            }
        }
        if (state.isFilterBottomSheetVisible) {
            ModalBottomSheet(
                onDismissRequest = { toggleBottomSheet(false,null) },
                sheetState = sheetState
            ) {
                FiltersBottomSheetContent(
                    onApply = { success, order ->
                        coroutineScope.launch {
                            sheetState.hide()
                            filterResult = success to order
                            toggleBottomSheet.invoke(false, filterResult)
                        }
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val testLaunchInfo = Launch(
        flightNumber = 1,
        launchDate = "",
        launchYear = "2006",
        launchSuccess = true,
        links = Links("", "", "", ""),
        missionName = "test",
        rocket = Rocket("", "", "")
    )
    SpacexTheme {
        LaunchesListContent(
            state = LaunchesListViewModel.UiState(
                launchesLists = listOf(testLaunchInfo)
            ), navigateToDetails = {}, navigateToFilter = {},
            {_, _ ->}
        )


    }
}

@Preview
@Composable
private fun EmptyPreview() {
    SpacexTheme {
        LaunchesListContent(
            state = LaunchesListViewModel.UiState(
                launchesLists = listOf(),
                errorCompanyInfo = "true"
            ), navigateToDetails = {}, navigateToFilter = {},
            toggleBottomSheet = {_, _ ->}
        )
    }
}
