package com.ivor.openstream.presentation.tv

import android.content.Context
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/** Dedicated Android TV / Google TV edition: always runs in 16:9 widescreen D-pad remote mode. */
object TvDetect {
    fun isTv(context: Context): Boolean = true

    /** Honor the system animator scale: no focus zoom when the user disabled animation. */
    fun animationsEnabled(context: Context): Boolean = runCatching {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE, 1f
        ) != 0f
    }.getOrDefault(true)
}

/** Always returns true for Karan TV Edition. */
@Composable
fun rememberTvMode(): Boolean {
    return remember { true }
}
