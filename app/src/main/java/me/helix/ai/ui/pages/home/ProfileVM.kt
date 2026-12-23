package me.helix.ai.ui.pages.home

import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import me.helix.ai.data.datastore.DisplaySetting
import me.helix.ai.data.datastore.SettingsStore
import me.helix.ai.data.files.FilesManager
import me.helix.ai.data.model.Avatar
import me.helix.ai.utils.UiState
import me.helix.ai.utils.UpdateChecker
import me.helix.ai.utils.UpdateInfo

class ProfileVM(
    private val settingsStore: SettingsStore,
    private val filesManager: FilesManager,
    updateChecker: UpdateChecker,
) : ViewModel() {
    val updateState: StateFlow<UiState<UpdateInfo>> = updateChecker.visibleUpdateState(settingsStore.settingsFlow)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    fun updateDisplaySetting(transform: (DisplaySetting) -> DisplaySetting) {
        viewModelScope.launch {
            var oldAvatar: Avatar? = null
            var newAvatar: Avatar? = null
            settingsStore.update { old ->
                old.copy(displaySetting = transform(old.displaySetting)).also { new ->
                    oldAvatar = old.displaySetting.userAvatar
                    newAvatar = new.displaySetting.userAvatar
                }
            }
            // 换了用户头像图片时删掉旧图片文件，和抽屉里的逻辑一致
            val previous = oldAvatar
            if (previous is Avatar.Image && previous != newAvatar) {
                filesManager.deleteChatFiles(listOf(previous.url.toUri()))
            }
        }
    }
}
