package com.mindera.rocketscience.feature_spacex.presentation.launcheslists

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasData
import androidx.test.espresso.intent.matcher.IntentMatchers.isInternal
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mindera.rocketscience.HiltTestActivity
import com.mindera.rocketscience.feature_spacex.utils.IntentsRule
import com.mindera.rocketscience.utils.fakeCompanyInfo
import com.mindera.rocketscience.utils.fakeLaunchesList
import com.mindera.rocketscience.utils.runUnconfinedTest
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.not
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class LaunchesListScreenUiTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<HiltTestActivity>()

    @get:Rule(order = 2)
    val intentsTestRule = IntentsRule() // custom rule that calls Intents.init() / release()

    private lateinit var viewModel: LaunchesListViewModel

    @Before
    fun setup() {
        hiltRule.inject()
        viewModel = mockk(relaxed = true)
    }

    @Test
    fun launchesListScreen_showsLoading_whenStateIsLoading() {
        val fakeState = LaunchesListViewModel.UiState(
            isLoadingLaunchesList = true
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNodeWithTag("LoadingComponent").assertIsDisplayed()
        composeTestRule.onNodeWithText("Launches").assertDoesNotExist()
    }

    @Test //
    fun launchesListScreen_showsEmptyView_whenNoLaunchesAvailable() {
        val fakeState = LaunchesListViewModel.UiState(
            launchesLists = emptyList()
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNodeWithText("Looks like you don\'t have any launches").assertIsDisplayed()
    }


    @Test
    fun launchesListScreen_displaysLaunches_whenDataAvailable() {
        val fakeState = LaunchesListViewModel.UiState(
            launchesLists = fakeLaunchesList.results
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNodeWithText("Mission: ${fakeLaunchesList.results[1].missionName}").assertIsDisplayed()
    }

    @Test
    fun launchesListScreen_showsSnackbar_whenLaunchesErrorOccurs() {
        val fakeState = LaunchesListViewModel.UiState(
            errorLaunchesList = "Failed to load launches"
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNodeWithText("Failed to load launches").assertIsDisplayed()
    }

    @Test
    fun launchesListScreen_showsFilterBottomSheet_whenStateIsTrue() {
        val fakeState = LaunchesListViewModel.UiState(
            isFilterBottomSheetVisible = true
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNodeWithText("Apply Filter").assertIsDisplayed()
    }

    @Test
    fun launchesListScreen_navigatesToDetails_whenLaunchItemClicked() = runUnconfinedTest {

        intending(not(isInternal())).respondWith(
            Instrumentation.ActivityResult(
                Activity.RESULT_OK,
                null
            )
        )
        val fakeState = LaunchesListViewModel.UiState(
            launchesLists = fakeLaunchesList.results
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }
        composeTestRule.awaitIdle()

        with(composeTestRule.onNodeWithText("Mission: ${fakeLaunchesList.results[0].missionName}")){
            assertIsDisplayed()
            performClick()
        }

        // Verify that detail navigation is triggered
        composeTestRule.awaitIdle()
        intended(
            allOf(
                hasAction(Intent.ACTION_VIEW),
                hasData("https://www.space.com/2196-spacex-inaugural-falcon-1-rocket-lost-launch.html")
            )
        )
    }

    @Test
    fun launchesListScreen_displaysCompanyInfo_whenAvailable() {
        val fakeState = LaunchesListViewModel.UiState(
            companyInfo = fakeCompanyInfo
        )
        every { viewModel.uiState } returns MutableStateFlow(fakeState)

        composeTestRule.setContent {
            LaunchesListScreen(viewModel)
        }

        composeTestRule.onNode(hasText("SpaceX")).assertIsDisplayed()
    }

}