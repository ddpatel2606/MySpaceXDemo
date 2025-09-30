package com.mindera.rocketscience.feature_spacex.presentation.navigation

import android.content.Context
import android.widget.Toast
import com.mindera.rocketscience.feature_spacex.domain.model.Launch

interface LaunchNavigator {
    fun openLaunchDetails(context: Context, launch: Launch)
    fun showToast(context: Context, message: String, duration: Int = Toast.LENGTH_SHORT)
}