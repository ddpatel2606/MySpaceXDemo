package com.mindera.rocketscience.feature_spacex.presentation.navigation

import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.core.net.toUri
import com.mindera.rocketscience.R
import com.mindera.rocketscience.feature_spacex.domain.model.Launch

class DefaultLaunchNavigator : LaunchNavigator {

    override fun openLaunchDetails(context: Context, launch: Launch) {
        // Pick first available link
        val firstAvailableLink =
            launch.links.articleLink ?: launch.links.wikipediaLink ?: launch.links.videoLink
        if (firstAvailableLink != null) {
            try {
                val browserIntent = Intent(Intent.ACTION_VIEW, firstAvailableLink.toUri())
                context.startActivity(browserIntent)
            } catch (e: Exception) {
                showToast(context, context.getString(R.string.generic_error))
            }
        } else {
            showToast(context, context.getString(R.string.no_links_available))
        }
    }

    override fun showToast(context: Context, message: String, duration: Int) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            // Already on main thread
            Toast.makeText(context, message, duration).show()
        } else {
            // Post to main thread
            Handler(Looper.getMainLooper()).post {
                Toast.makeText(context, message, duration).show()
            }
        }
    }
}