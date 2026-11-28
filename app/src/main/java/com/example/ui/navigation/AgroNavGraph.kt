package com.example.ui.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Agriculture
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.i18n.AgroLocalization
import com.example.ui.AgroViewModel
import com.example.ui.components.WhatsappConfigDialog
import com.example.ui.screens.AssistantScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ReportsScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroSoftGreenContainer
import com.example.util.WhatsappHelper
import kotlinx.coroutines.launch

object AgroRoutes {
    const val WELCOME = "welcome"
    const val DASHBOARD = "dashboard"
    const val ASSISTANT = "assistant"
    const val REPORTS = "reports"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun AgroSathiRoot(viewModel: AgroViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val strings = remember(uiState.profile.language) {
        AgroLocalization.forLanguage(uiState.profile.language)
    }

    if (!uiState.isProfileLoaded) {
        return
    }

    val startDestination = remember(uiState.isProfileLoaded) {
        if (uiState.profile.isOnboarded) AgroRoutes.DASHBOARD else AgroRoutes.WELCOME
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(AgroRoutes.DASHBOARD) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun launchWhatsapp(message: String) {
        when (WhatsappHelper.launchWhatsappIntent(context, uiState.whatsappNumber, message)) {
            WhatsappHelper.LaunchResult.Launched -> Unit
            WhatsappHelper.LaunchResult.NeedsConfiguration -> {
                viewModel.openWhatsappConfigDialog(pendingMessage = message)
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(strings.whatsappNeedConfigMsg)
                }
            }
            WhatsappHelper.LaunchResult.NoAppAvailable -> {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(strings.whatsappUnavailableMsg)
                }
            }
        }
    }

    val tabs = listOf(
        BottomNavTab(
            route = AgroRoutes.DASHBOARD,
            label = strings.navDashboard,
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_dashboard"
        ),
        BottomNavTab(
            route = AgroRoutes.ASSISTANT,
            label = strings.navAssistant,
            selectedIcon = Icons.Filled.Agriculture,
            unselectedIcon = Icons.Outlined.Agriculture,
            testTag = "nav_assistant"
        ),
        BottomNavTab(
            route = AgroRoutes.REPORTS,
            label = strings.navReports,
            selectedIcon = Icons.Filled.Assessment,
            unselectedIcon = Icons.Outlined.Assessment,
            testTag = "nav_reports"
        )
    )

    val showNavigationChrome = currentRoute != null && currentRoute != AgroRoutes.WELCOME

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 840.dp && showNavigationChrome

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = if (currentRoute == AgroRoutes.WELCOME) {
                WindowInsets(0, 0, 0, 0)
            } else {
                WindowInsets.safeDrawing
            },
            bottomBar = {
                if (showNavigationChrome && !useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 6.dp
                    ) {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    val iconVector = if (selected) tab.selectedIcon else tab.unselectedIcon
                                    if (tab.route == AgroRoutes.ASSISTANT && uiState.totalCartItems > 0) {
                                        BadgedBox(badge = { Badge { Text("${uiState.totalCartItems}") } }) {
                                            Icon(iconVector, contentDescription = tab.label)
                                        }
                                    } else {
                                        Icon(iconVector, contentDescription = tab.label)
                                    }
                                },
                                label = { Text(tab.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = AgroForestGreen,
                                    selectedTextColor = AgroForestGreen,
                                    indicatorColor = AgroSoftGreenContainer
                                ),
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    val iconVector = if (selected) tab.selectedIcon else tab.unselectedIcon
                                    if (tab.route == AgroRoutes.ASSISTANT && uiState.totalCartItems > 0) {
                                        BadgedBox(badge = { Badge { Text("${uiState.totalCartItems}") } }) {
                                            Icon(iconVector, contentDescription = tab.label)
                                        }
                                    } else {
                                        Icon(iconVector, contentDescription = tab.label)
                                    }
                                },
                                label = { Text(tab.label, maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(AgroRoutes.WELCOME) {
                        WelcomeScreen(
                            currentProfile = uiState.profile,
                            onSelectLanguage = viewModel::selectLanguage,
                            onContinue = { name, mobile, language ->
                                viewModel.saveFarmerProfile(name, mobile, language)
                                navController.navigate(AgroRoutes.DASHBOARD) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        inclusive = true
                                    }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(AgroRoutes.DASHBOARD) {
                        DashboardScreen(
                            uiState = uiState,
                            onSelectLanguage = viewModel::selectLanguage,
                            onEditProfile = {
                                navController.navigate(AgroRoutes.WELCOME) {
                                    launchSingleTop = true
                                }
                            },
                            onSearchSubmit = { query ->
                                viewModel.openAssistantWithSearch(query)
                                navigateTopTab(AgroRoutes.ASSISTANT)
                            },
                            onCategoryClick = { category ->
                                viewModel.openAssistantWithCategory(category)
                                navigateTopTab(AgroRoutes.ASSISTANT)
                            },
                            onOpenAssistant = { navigateTopTab(AgroRoutes.ASSISTANT) },
                            onOpenReports = { navigateTopTab(AgroRoutes.REPORTS) },
                            onWhatsappAgency = {
                                val msg = WhatsappHelper.buildGeneralAgencyMessage(
                                    farmerName = uiState.profile.name,
                                    farmerMobile = uiState.profile.mobileNumber,
                                    language = uiState.profile.language
                                )
                                launchWhatsapp(msg)
                            },
                            onOpenWhatsappSetup = { viewModel.openWhatsappConfigDialog() }
                        )
                    }

                    composable(AgroRoutes.ASSISTANT) {
                        AssistantScreen(
                            uiState = uiState,
                            onSelectCrop = viewModel::updateCropFilter,
                            onSelectCategory = viewModel::updateCategoryFilter,
                            onSearchChange = viewModel::updateSearchQuery,
                            onResetFilters = viewModel::resetAssistantFilters,
                            onAddToCart = viewModel::addToCart,
                            onDecrementFromCart = viewModel::decrementFromCart,
                            onRemoveFromCart = viewModel::removeFromCart,
                            onSubmitEnquiry = { name, mobile, crop, notes, onSaved ->
                                viewModel.submitEnquiry(name, mobile, crop, notes, onSaved)
                            },
                            onLaunchWhatsappWithMessage = ::launchWhatsapp,
                            onNavigateToReports = { navigateTopTab(AgroRoutes.REPORTS) }
                        )
                    }

                    composable(AgroRoutes.REPORTS) {
                        ReportsScreen(
                            uiState = uiState,
                            onFilterStatus = viewModel::updateReportStatusFilter,
                            onCycleStatus = viewModel::cycleEnquiryStatus,
                            onDeleteEnquiry = viewModel::deleteEnquiry,
                            onWhatsappFollowUp = { enquiry ->
                                val msg = WhatsappHelper.buildHistoryEnquiryMessage(
                                    enquiry = enquiry,
                                    language = uiState.profile.language
                                )
                                launchWhatsapp(msg)
                            }
                        )
                    }
                }
            }
        }
    }

    if (uiState.showWhatsappConfigDialog) {
        WhatsappConfigDialog(
            currentNumber = uiState.whatsappNumber,
            isPlaceholder = uiState.isWhatsappPlaceholder,
            strings = strings,
            onDismiss = viewModel::dismissWhatsappConfigDialog,
            onSave = { tenDigits ->
                val pending = uiState.pendingWhatsappMessage
                viewModel.saveWhatsappNumber(tenDigits)
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(strings.whatsappSavedMsg)
                }
                if (pending != null) {
                    val result = WhatsappHelper.launchWhatsappIntent(context, "91$tenDigits", pending)
                    if (result is WhatsappHelper.LaunchResult.NoAppAvailable) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar(strings.whatsappUnavailableMsg)
                        }
                    }
                }
            },
            onResetPlaceholder = viewModel::resetWhatsappPlaceholder
        )
    }
}
