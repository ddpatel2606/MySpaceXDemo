package com.mindera.rocketscience.feature_spacex.presentation.navigation


sealed interface Screens {
    val route: String

    data object HomeScreen : Screens {
        override val route: String = "homeScreen"
    }
}
