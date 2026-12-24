package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Festival
import androidx.compose.material.icons.outlined.TempleHindu
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Festival
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.AppLanguage
import com.example.data.model.AppTab
import com.example.ui.screens.CharDhamScreen
import com.example.ui.screens.CultureScreen
import com.example.ui.screens.DestinationDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.GuideScreen
import com.example.ui.state.DevbhoomiUiState
import com.example.ui.state.DevbhoomiViewModel
import com.example.ui.theme.DevbhoomiTheme

class MainActivity : ComponentActivity() {
    private val viewModel: DevbhoomiViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = uiState.darkModeOverride ?: isSystemInDarkTheme()

            DevbhoomiTheme(darkTheme = darkTheme) {
                DevbhoomiApp(
                    uiState = uiState,
                    viewModel = viewModel
                )
            }
        }
    }
}

private data class NavDestinationItem(
    val tab: AppTab,
    val labelResHi: Int,
    val labelResEn: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navItems = listOf(
    NavDestinationItem(AppTab.EXPLORE, R.string.nav_explore_hi, R.string.nav_explore_en, Icons.Rounded.Explore, Icons.Outlined.Explore),
    NavDestinationItem(AppTab.CHAR_DHAM, R.string.nav_chardham_hi, R.string.nav_chardham_en, Icons.Rounded.TempleHindu, Icons.Outlined.TempleHindu),
    NavDestinationItem(AppTab.CULTURE, R.string.nav_culture_hi, R.string.nav_culture_en, Icons.Rounded.Festival, Icons.Outlined.Festival),
    NavDestinationItem(AppTab.GUIDE, R.string.nav_saved_hi, R.string.nav_saved_en, Icons.Rounded.Bookmark, Icons.Outlined.BookmarkBorder)
)

@Composable
private fun DevbhoomiApp(
    uiState: DevbhoomiUiState,
    viewModel: DevbhoomiViewModel
) {
    val isHindi = uiState.language == AppLanguage.HI
    val selectedDetail = uiState.selectedDestination

    AnimatedContent(
        targetState = selectedDetail,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "detail_transition"
    ) { destination ->
        if (destination != null) {
            DestinationDetailScreen(
                destination = destination,
                language = uiState.language,
                isSaved = uiState.savedPlaceIds.contains(destination.id),
                onBack = viewModel::closeDestination,
                onToggleSave = { viewModel.toggleSavePlace(destination.id) }
            )
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavRail = maxWidth >= 600.dp

                if (useNavRail) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            navItems.forEach { item ->
                                val selected = uiState.currentTab == item.tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(item.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(if (isHindi) item.labelResHi else item.labelResEn)
                                        )
                                    },
                                    label = {
                                        Text(text = stringResource(if (isHindi) item.labelResHi else item.labelResEn))
                                    },
                                    modifier = Modifier.testTag("nav_${item.tab.name.lowercase()}")
                                )
                            }
                        }

                        TabContentHost(
                            uiState = uiState,
                            viewModel = viewModel,
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        contentWindowInsets = WindowInsets(0, 0, 0, 0),
                        bottomBar = {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 3.dp
                            ) {
                                navItems.forEach { item ->
                                    val selected = uiState.currentTab == item.tab
                                    val label = stringResource(if (isHindi) item.labelResHi else item.labelResEn)
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(item.tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = label
                                            )
                                        },
                                        label = { Text(text = label) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                        ),
                                        modifier = Modifier.testTag("nav_${item.tab.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = innerPadding.calculateBottomPadding())
                        ) {
                            TabContentHost(
                                uiState = uiState,
                                viewModel = viewModel,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabContentHost(
    uiState: DevbhoomiUiState,
    viewModel: DevbhoomiViewModel,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = uiState.currentTab,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "tab_switch",
        modifier = modifier
    ) { tab ->
        when (tab) {
            AppTab.EXPLORE -> ExploreScreen(
                uiState = uiState,
                onSearchChange = viewModel::updateSearchQuery,
                onSelectCategory = viewModel::selectCategory,
                onOpenDestination = viewModel::openDestination,
                onToggleSave = viewModel::toggleSavePlace,
                onToggleLanguage = viewModel::toggleLanguage
            )

            AppTab.CHAR_DHAM -> CharDhamScreen(
                uiState = uiState,
                shrines = viewModel.repository.shrines,
                checklist = viewModel.repository.checklistItems,
                onToggleShrineVisited = viewModel::toggleShrineVisited,
                onToggleChecklistItem = viewModel::toggleChecklistItem,
                onOpenDestination = viewModel::openDestination,
                onToggleLanguage = viewModel::toggleLanguage
            )

            AppTab.CULTURE -> CultureScreen(
                uiState = uiState,
                dishes = viewModel.repository.dishes,
                festivals = viewModel.repository.festivals,
                districts = viewModel.repository.districts,
                phrases = viewModel.repository.phrases,
                onSelectSection = viewModel::selectCultureSection,
                onOpenDish = viewModel::openDish,
                onCloseDish = viewModel::closeDish,
                onToggleLanguage = viewModel::toggleLanguage
            )

            AppTab.GUIDE -> GuideScreen(
                uiState = uiState,
                helplines = viewModel.repository.helplines,
                onOpenDestination = viewModel::openDestination,
                onRemoveSaved = viewModel::toggleSavePlace,
                onExploreClick = { viewModel.selectTab(AppTab.EXPLORE) },
                onToggleLanguage = viewModel::toggleLanguage,
                onToggleTheme = viewModel::toggleTheme
            )
        }
    }
}
