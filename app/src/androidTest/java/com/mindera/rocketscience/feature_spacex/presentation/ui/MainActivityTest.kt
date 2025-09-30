package com.mindera.rocketscience.feature_spacex.presentation.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun appLaunches_displaysHomeScreen() {
        // Wait until Compose content is set
        composeTestRule.waitForIdle()
        // Verify that HomeScreen content is displayed
        composeTestRule.onNodeWithText("SpaceX").assertIsDisplayed()
    }

    @Test
    fun launchesList_displaysSampleLaunch() {
        // Wait until Compose content is set
        composeTestRule.waitForIdle()
        val sampleLaunchName = "SpaceX"

        composeTestRule.onNodeWithText(sampleLaunchName).assertIsDisplayed()
    }
}