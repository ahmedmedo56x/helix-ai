package me.helix.ai.ui.context

import androidx.compose.runtime.compositionLocalOf
import me.helix.ai.data.datastore.Settings

val LocalSettings = compositionLocalOf<Settings> {
    error("No SettingsStore provided")
}
