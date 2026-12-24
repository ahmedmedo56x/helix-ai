package me.helix.ai.ui.pages.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.Book01
import me.rerere.hugeicons.stroke.BubbleChat
import me.rerere.hugeicons.stroke.ComputerTerminal01
import me.rerere.hugeicons.stroke.Database02
import me.rerere.hugeicons.stroke.Folder01
import me.rerere.hugeicons.stroke.GlobalSearch
import me.rerere.hugeicons.stroke.InLove
import me.rerere.hugeicons.stroke.ImageUpload
import me.rerere.hugeicons.stroke.LookTop
import me.rerere.hugeicons.stroke.Package
import me.rerere.hugeicons.stroke.Rocket01
import me.rerere.hugeicons.stroke.TransactionHistory
import me.helix.ai.R
import me.helix.ai.Screen
import me.helix.ai.data.files.FilesManager
import me.helix.ai.data.repository.FavoriteRepository
import me.helix.ai.data.repository.WorkspaceRepository
import me.helix.ai.ui.components.nav.BackButton
import me.helix.ai.ui.components.ui.CardGroup
import me.helix.ai.ui.components.ui.CardGroupIcon
import me.helix.ai.ui.context.LocalNavController
import me.helix.ai.ui.context.Navigator
import me.helix.ai.ui.theme.CustomColors
import me.helix.ai.utils.plus
import org.koin.compose.koinInject

@Composable
fun AgentCodePage(navController: Navigator = LocalNavController.current) {
    val workspaceRepository: WorkspaceRepository = koinInject()
    val workspaces by workspaceRepository.listFlow().collectAsStateWithLifecycle(initialValue = emptyList())

    HubScaffold(
        title = stringResource(R.string.agent_code_title),
    ) {
        item {
            CardGroup(title = { Text(stringResource(R.string.agent_code_tools)) }) {
                item(
                    onClick = { navController.navigate(Screen.Assistant) },
                    leadingContent = { CardGroupIcon(HugeIcons.LookTop) },
                    headlineContent = { Text(stringResource(R.string.agent_code_item_assistants)) },
                    supportingContent = { Text(stringResource(R.string.agent_code_item_assistants_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.Workspaces) },
                    leadingContent = { CardGroupIcon(HugeIcons.ComputerTerminal01) },
                    headlineContent = { Text(stringResource(R.string.agent_code_item_workspace)) },
                    supportingContent = { Text(stringResource(R.string.agent_code_item_workspace_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.Extensions) },
                    leadingContent = { CardGroupIcon(HugeIcons.Package) },
                    headlineContent = { Text(stringResource(R.string.agent_code_item_tools)) },
                    supportingContent = { Text(stringResource(R.string.agent_code_item_tools_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.SettingMcp) },
                    leadingContent = { CardGroupIcon(HugeIcons.Rocket01) },
                    headlineContent = { Text(stringResource(R.string.agent_code_item_mcp)) },
                    supportingContent = { Text(stringResource(R.string.agent_code_item_mcp_desc)) },
                )
            }
        }

        item {
            CardGroup(title = { Text(stringResource(R.string.hub_active_workspaces)) }) {
                if (workspaces.isEmpty()) {
                    item(
                        onClick = { navController.navigate(Screen.Workspaces) },
                        headlineContent = { Text(stringResource(R.string.hub_workspaces_empty)) },
                    )
                } else {
                    workspaces.forEach { workspace ->
                        item(
                            onClick = { navController.navigate(Screen.WorkspaceDetail(workspace.id)) },
                            leadingContent = { CardGroupIcon(HugeIcons.Folder01) },
                            headlineContent = { Text(workspace.name) },
                            supportingContent = { Text(workspace.type) },
                        )
                    }
                    item(
                        onClick = { navController.navigate(Screen.Workspaces) },
                        headlineContent = { Text(stringResource(R.string.hub_manage_workspaces)) },
                    )
                }
            }
        }
    }
}

@Composable
fun LibraryPage(navController: Navigator = LocalNavController.current) {
    val favoriteRepository: FavoriteRepository = koinInject()
    val filesManager: FilesManager = koinInject()
    val favoriteCount by favoriteRepository.listAll()
        .collectAsStateWithLifecycle(initialValue = emptyList())
    val storageState by produceState(-1 to 0L) {
        value = filesManager.countChatFiles()
    }

    HubScaffold(
        title = stringResource(R.string.library_title),
    ) {
        item {
            CardGroup(title = { Text(stringResource(R.string.library_title)) }) {
                item(
                    onClick = { navController.navigate(Screen.Favorite) },
                    leadingContent = { CardGroupIcon(HugeIcons.InLove) },
                    headlineContent = { Text(stringResource(R.string.library_item_saved)) },
                    supportingContent = {
                        Text(
                            if (favoriteCount.isEmpty()) {
                                stringResource(R.string.hub_saved_empty)
                            } else {
                                stringResource(R.string.hub_saved_count, favoriteCount.size)
                            }
                        )
                    },
                )
                item(
                    onClick = { navController.navigate(Screen.SettingFiles) },
                    leadingContent = { CardGroupIcon(HugeIcons.ImageUpload) },
                    headlineContent = { Text(stringResource(R.string.library_item_files)) },
                    supportingContent = {
                        if (storageState.first < 0) {
                            Text(stringResource(R.string.calculating))
                        } else {
                            Text(
                                stringResource(
                                    R.string.hub_files_count,
                                    storageState.first,
                                    storageState.second / 1024 / 1024.0,
                                )
                            )
                        }
                    },
                )
                item(
                    onClick = { navController.navigate(Screen.MessageSearch) },
                    leadingContent = { CardGroupIcon(HugeIcons.GlobalSearch) },
                    headlineContent = { Text(stringResource(R.string.chat_page_search_chats)) },
                    supportingContent = { Text(stringResource(R.string.library_item_search_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.History) },
                    leadingContent = { CardGroupIcon(HugeIcons.TransactionHistory) },
                    headlineContent = { Text(stringResource(R.string.chat_page_history)) },
                    supportingContent = { Text(stringResource(R.string.library_item_history_desc)) },
                )
            }
        }
    }
}

@Composable
fun ProjectsPage(navController: Navigator = LocalNavController.current) {
    val workspaceRepository: WorkspaceRepository = koinInject()
    val workspaces by workspaceRepository.listFlow().collectAsStateWithLifecycle(initialValue = emptyList())

    HubScaffold(
        title = stringResource(R.string.projects_title),
    ) {
        item {
            CardGroup(title = { Text(stringResource(R.string.projects_title)) }) {
                item(
                    onClick = { navController.navigate(Screen.Workspaces) },
                    leadingContent = { CardGroupIcon(HugeIcons.Folder01) },
                    headlineContent = { Text(stringResource(R.string.projects_item_workspaces)) },
                    supportingContent = { Text(stringResource(R.string.projects_item_workspaces_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.History) },
                    leadingContent = { CardGroupIcon(HugeIcons.BubbleChat) },
                    headlineContent = { Text(stringResource(R.string.projects_item_conversations)) },
                    supportingContent = { Text(stringResource(R.string.projects_item_conversations_desc)) },
                )
                item(
                    onClick = { navController.navigate(Screen.Backup) },
                    leadingContent = { CardGroupIcon(HugeIcons.Database02) },
                    headlineContent = { Text(stringResource(R.string.setting_page_data_backup)) },
                    supportingContent = { Text(stringResource(R.string.setting_page_data_backup_desc)) },
                )
            }
        }

        item {
            CardGroup(title = { Text(stringResource(R.string.hub_active_workspaces)) }) {
                if (workspaces.isEmpty()) {
                    item(
                        onClick = { navController.navigate(Screen.Workspaces) },
                        headlineContent = { Text(stringResource(R.string.hub_workspaces_empty)) },
                    )
                } else {
                    workspaces.forEach { workspace ->
                        item(
                            onClick = { navController.navigate(Screen.WorkspaceDetail(workspace.id)) },
                            leadingContent = { CardGroupIcon(HugeIcons.Book01) },
                            headlineContent = { Text(workspace.name) },
                            supportingContent = { Text(workspace.type) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HubScaffold(
    title: String,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        topBar = {
            LargeFlexibleTopAppBar(
                title = { Text(title) },
                navigationIcon = { BackButton() },
                scrollBehavior = scrollBehavior,
                colors = CustomColors.topBarColors,
            )
        },
        containerColor = CustomColors.topBarColors.containerColor,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding + PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = content,
        )
    }
}
