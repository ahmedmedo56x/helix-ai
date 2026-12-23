package me.helix.ai.ui.context

import androidx.compose.runtime.compositionLocalOf
import me.helix.ai.ui.hooks.CustomTtsState

val LocalTTSState = compositionLocalOf<CustomTtsState> { error("Not provided yet") }
