package me.helix.ai.ui.pages.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.helix.ai.R
import me.helix.ai.Screen
import me.helix.ai.ui.components.nav.BackButton
import me.helix.ai.ui.context.LocalNavController
import me.helix.ai.ui.context.Navigator

@Composable
fun AgentCodePage(navController: Navigator = LocalNavController.current) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.agent_code_title)) },
                navigationIcon = { BackButton() }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(stringResource(R.string.agent_code_description))
            HubItem(
                title = stringResource(R.string.agent_code_item_assistants),
                onClick = { navController.navigate(Screen.Assistant) }
            )
            HubItem(
                title = stringResource(R.string.agent_code_item_workspace),
                onClick = { navController.navigate(Screen.Workspaces) }
            )
        }
    }
}

@Composable
fun LibraryPage(navController: Navigator = LocalNavController.current) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.library_title)) },
                navigationIcon = { BackButton() }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(stringResource(R.string.library_description))
            HubItem(
                title = stringResource(R.string.library_item_saved),
                onClick = { navController.navigate(Screen.Favorite) }
            )
            HubItem(
                title = stringResource(R.string.library_item_files),
                onClick = { navController.navigate(Screen.SettingFiles) }
            )
        }
    }
}

@Composable
fun ProjectsPage(navController: Navigator = LocalNavController.current) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.projects_title)) },
                navigationIcon = { BackButton() }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(stringResource(R.string.projects_description))
            HubItem(
                title = stringResource(R.string.projects_item_workspaces),
                onClick = { navController.navigate(Screen.Workspaces) }
            )
            HubItem(
                title = stringResource(R.string.projects_item_conversations),
                onClick = { navController.navigate(Screen.Home) }
            )
        }
    }
}

@Composable
private fun HubItem(title: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = title,
            style = androidx.compose.material3.MaterialTheme.typography.titleMedium
        )
    }
}
