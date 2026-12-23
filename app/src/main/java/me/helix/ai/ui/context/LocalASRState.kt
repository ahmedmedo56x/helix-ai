package me.helix.ai.ui.context

import androidx.compose.runtime.compositionLocalOf
import me.helix.ai.ui.hooks.CustomAsrState

val LocalASRState = compositionLocalOf<CustomAsrState> { error("Not provided yet") }

