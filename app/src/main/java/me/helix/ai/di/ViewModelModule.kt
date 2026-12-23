package me.helix.ai.di

import me.helix.ai.ui.pages.assistant.AssistantVM
import me.helix.ai.ui.pages.assistant.detail.AssistantDetailVM
import me.helix.ai.ui.pages.backup.BackupVM
import me.helix.ai.ui.pages.chat.ChatDrawerVM
import me.helix.ai.ui.pages.chat.ChatVM
import me.helix.ai.ui.pages.debug.DebugVM
import me.helix.ai.ui.pages.extensions.PromptVM
import me.helix.ai.ui.pages.extensions.QuickMessagesVM
import me.helix.ai.ui.pages.extensions.skills.SkillDetailVM
import me.helix.ai.ui.pages.extensions.skills.SkillsVM
import me.helix.ai.ui.pages.extensions.workspace.WorkspaceDetailVM
import me.helix.ai.ui.pages.extensions.workspace.WorkspaceSshEditorVM
import me.helix.ai.ui.pages.extensions.workspace.WorkspaceVM
import me.helix.ai.ui.pages.favorite.FavoriteVM
import me.helix.ai.ui.pages.history.HistoryVM
import me.helix.ai.ui.pages.home.HomeVM
import me.helix.ai.ui.pages.home.ProfileVM
import me.helix.ai.ui.pages.imggen.ImgGenVM
import me.helix.ai.ui.pages.mediacreation.MediaCreationSessionsVM
import me.helix.ai.ui.pages.mediacreation.MediaCreationVM
import me.helix.ai.ui.pages.memory.MemoryFileVM
import me.helix.ai.ui.pages.quickstart.QuickStartVM
import me.helix.ai.ui.pages.search.SearchVM
import me.helix.ai.ui.pages.setting.SettingVM
import me.helix.ai.ui.pages.share.handler.ShareHandlerVM
import me.helix.ai.ui.pages.stats.StatsVM
import me.helix.ai.ui.pages.translator.TranslatorVM
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModel<ChatVM> { params ->
        ChatVM(
            id = params[0],
            assistantId = params[1],
            context = get(),
            settingsStore = get(),
            chatService = get(),
            updateChecker = get(),
            analytics = get(),
            filesManager = get(),
            favoriteRepository = get(),
            backgroundShellManager = get(),
            draftStore = get(),
            appScope = get(),
        )
    }
    viewModelOf(::ChatDrawerVM)
    viewModelOf(::HomeVM)
    viewModelOf(::ProfileVM)
    viewModelOf(::SettingVM)
    viewModelOf(::DebugVM)
    viewModelOf(::HistoryVM)
    viewModelOf(::AssistantVM)
    viewModel<AssistantDetailVM> {
        AssistantDetailVM(
            id = it.get(),
            settingsStore = get(),
            memoryRepository = get(),
            memoryConsolidationScheduler = get(),
            filesManager = get(),
            skillManager = get(),
            workspaceRepository = get(),
        )
    }
    viewModel<MemoryFileVM> {
        MemoryFileVM(
            memoryId = it[0],
            path = it[1],
            memoryRepository = get(),
        )
    }
    viewModelOf(::TranslatorVM)
    viewModel<ShareHandlerVM> {
        ShareHandlerVM(
            text = it.get(),
            settingsStore = get(),
        )
    }
    viewModelOf(::BackupVM)
    viewModelOf(::QuickStartVM)
    viewModelOf(::ImgGenVM)
    viewModelOf(::MediaCreationSessionsVM)
    viewModel<MediaCreationVM> {
        MediaCreationVM(
            id = it.get(),
            context = get(),
            settingsStore = get(),
            repository = get(),
            service = get(),
            remoteFileStore = get(),
            appScope = get(),
        )
    }
    viewModelOf(::PromptVM)
    viewModelOf(::QuickMessagesVM)
    viewModelOf(::SkillsVM)
    viewModelOf(::SkillDetailVM)
    viewModelOf(::WorkspaceVM)
    viewModel<WorkspaceDetailVM> {
        WorkspaceDetailVM(
            id = it.get(),
            repository = get(),
            terminalSessionManager = get(),
            backgroundShellManager = get(),
        )
    }
    viewModel<WorkspaceSshEditorVM> {
        WorkspaceSshEditorVM(
            id = it.getOrNull(),
            repository = get(),
        )
    }
    viewModelOf(::FavoriteVM)
    viewModelOf(::SearchVM)
    viewModelOf(::StatsVM)
}
