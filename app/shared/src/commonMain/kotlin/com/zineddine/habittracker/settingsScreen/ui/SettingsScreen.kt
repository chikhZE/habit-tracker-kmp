package com.zineddine.habittracker.settingsScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.zineddine.habittracker.mainStructure.data.getCurrentUser
import com.zineddine.habittracker.mainStructure.data.rememberPlatformContext
import com.zineddine.habittracker.mainStructure.data.RewardedAdController
import com.zineddine.habittracker.mainStructure.data.signInWithGooglePlatform
import com.zineddine.habittracker.mainStructure.data.signOutFirebase
import com.zineddine.habittracker.mainStructure.ui.LocalAppStrings
import com.zineddine.habittracker.isMobilePlatform
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.*
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

private object DeveloperPortfolioInfo {
    const val developerName = "Zineddine Chikh Touami"
    const val roleAndTrack = "Cross-Platform KMP Developer (Android, iOS, Desktop, Web)"
    const val location = ""
    const val githubHandle = "@chikhZE"
    const val portfolioUrl = "https://chikhze.github.io/portfolio/"
    const val githubUrl = "https://github.com/chikhZE"
}

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = koinViewModel<SettingsViewModel>()
) {
    val uiState by viewModel.uiState.collectAsState()
    val strings = LocalAppStrings.current
    val uriHandler = LocalUriHandler.current
    val platformContext = rememberPlatformContext()
    val adController = remember { RewardedAdController() }
    var showResetDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showSupportPreviewDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        adController.preload(platformContext)
    }

    if (uiState.showThanksDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.onEvent(SettingsUiEvent.DismissThanksDialog) },
            title = { Text(strings.thanksDialogTitle) },
            text = { Text(strings.thanksForSupport) },
            confirmButton = {
                TextButton(onClick = { viewModel.onEvent(SettingsUiEvent.DismissThanksDialog) }) {
                    Text("OK")
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(strings.resetAllDataDialogTitle) },
            text = { Text(strings.resetAllDataDialogMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.onEvent(SettingsUiEvent.ResetAllDataClicked)
                        showResetDialog = false
                    }
                ) {
                    Text(strings.reset, color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text(strings.selectLanguage) },
            text = {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("en"))
                                showLanguageDialog = false
                            }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = uiState.language == "en",
                            onClick = {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("en"))
                                showLanguageDialog = false
                            }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("English", color = MaterialTheme.colorScheme.onSurface)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("fr"))
                                showLanguageDialog = false
                            }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = uiState.language == "fr",
                            onClick = {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("fr"))
                                showLanguageDialog = false
                            }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Français", color = MaterialTheme.colorScheme.onSurface)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("ar"))
                                showLanguageDialog = false
                            }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = uiState.language == "ar",
                            onClick = {
                                viewModel.onEvent(SettingsUiEvent.ChangeLanguage("ar"))
                                showLanguageDialog = false
                            }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("العربية", color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    // معاينة شكل الزر فقط (بدون تشغيل إعلان حقيقي)
    if (showSupportPreviewDialog) {
        AlertDialog(
            onDismissRequest = { showSupportPreviewDialog = false },
            title = { Text(strings.supportDeveloperDialogTitle) },
            text = {
                Text(strings.supportDeveloperDialogMessage)
            },
            confirmButton = {
                TextButton(onClick = { showSupportPreviewDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = TablerIcons.Outlined.Settings,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = strings.settings,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
            }
        }
        item {
            SettingsSectionTitle("Account")
        }
        item {
            AccountSyncCard(viewModel = viewModel, uiState = uiState)
        }
        item {
            SettingsSectionTitle(strings.preferences)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column {
                    SettingsSwitchRow(
                        icon = TablerIcons.Outlined.Moon,
                        title = strings.darkTheme,
                        subtitle = strings.darkThemeSubtitle,
                        checked = uiState.isDarkMode,
                        onCheckedChange = { viewModel.onEvent(SettingsUiEvent.ToggleDarkMode(it)) }
                    )
                    HorizontalDivider(color = Color.Gray.copy(alpha = 0.25f))
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.Settings,
                        title = strings.language,
                        subtitle = uiState.language,
                        onClick = { showLanguageDialog = true }
                    )
                }
            }
        }

        item {
            SettingsSectionTitle(strings.notifications)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column {
                    SettingsSwitchRow(
                        icon = TablerIcons.Outlined.Bell,
                        title = strings.dailyReminder,
                        subtitle = strings.dailyReminderSubtitle,
                        checked = uiState.isDailyReminderEnabled,
                        onCheckedChange = { viewModel.onEvent(SettingsUiEvent.ToggleDailyReminder(it)) }
                    )
                }
            }
        }

        item {
            SettingsSectionTitle(strings.dataAndStorage)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column {
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.Trash,
                        title = strings.resetAllData,
                        subtitle = strings.resetAllDataSubtitle,
                        titleColor = Color.Red,
                        iconTint = Color.Red,
                        onClick = { showResetDialog = true }
                    )
                }
            }
        }

        item {
            SettingsSectionTitle(strings.developerAndPortfolio)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column {
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.User,
                        title = DeveloperPortfolioInfo.developerName,
                        subtitle = if (DeveloperPortfolioInfo.location.isBlank()) {
                            DeveloperPortfolioInfo.roleAndTrack
                        } else {
                            "${DeveloperPortfolioInfo.roleAndTrack} • ${DeveloperPortfolioInfo.location}"
                        },
                        onClick = { uriHandler.openUri(DeveloperPortfolioInfo.portfolioUrl) }
                    )
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.World,
                        title = strings.portfolioWebsite,
                        subtitle = DeveloperPortfolioInfo.portfolioUrl,
                        trailingText = strings.open,
                        onClick = { uriHandler.openUri(DeveloperPortfolioInfo.portfolioUrl) }
                    )

                    if (isMobilePlatform) {
                        HorizontalDivider(color = Color.Gray.copy(alpha = 0.25f))
                        SettingsActionRow(
                            icon = TablerIcons.Outlined.Heart,
                            title = "${uiState.supporters} ${strings.peopleSupportedMe}",
                            iconTint = Color(0xFFE91E63),
                            onClick = {}
                        )

                        SupportDeveloperDummyButton(
                            text = strings.supportDeveloperByAd,
                            onClick = {
                                adController.showAd(
                                    activity = platformContext,
                                    onRewardEarned = { _, _ ->
                                        viewModel.onEvent(SettingsUiEvent.AdWatched)
                                    },
                                    onClosedOrFailed = {}
                                )
                            },
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${strings.appTitle} • ${uiState.appVersion}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
private fun SupportDeveloperDummyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF27C93F),
            contentColor = Color.White
        )
    ) {
        Icon(
            imageVector = TablerIcons.Outlined.Heart,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = Color.White
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(top = 4.dp)
    )
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF27C93F),
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Black,
                checkedTrackColor = Color(0xFF27C93F)
            )
        )
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    trailingText: String? = null,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
    iconTint: Color = Color(0xFF27C93F),
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = titleColor,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            }
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun AccountSyncCard(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = koinViewModel(),
    uiState: SettingsUiState = SettingsUiState()
) {
    val strings = LocalAppStrings.current
    val platformContext = rememberPlatformContext()
    val coroutineScope = rememberCoroutineScope()

    var currentUser by remember { mutableStateOf(getCurrentUser()) }
    var lastSyncedText by remember { mutableStateOf(strings.neverSynced) }
    var isSyncing by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showPullDialog by remember { mutableStateOf(false) }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(strings.logoutDialogTitle) },
            text = { Text(strings.logoutDialogMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        signOutFirebase()
                        currentUser = null
                        errorMessage = null
                        showLogoutDialog = false
                    }
                ) {
                    Text(strings.logout, color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (showPullDialog) {
        AlertDialog(
            onDismissRequest = { showPullDialog = false },
            title = { Text(strings.pullDataDialogTitle) },
            text = { Text(strings.pullDataDialogMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        coroutineScope.launch {
                            viewModel.onEvent(SettingsUiEvent.PullDataClicked)
                            lastSyncedText = strings.justNow
                            showPullDialog = false
                        }
                    }
                ) {
                    Text(strings.confirmPull, color = MaterialTheme.colorScheme.primary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showPullDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        if (currentUser == null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = strings.cloudBackupTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = strings.cloudBackupSubtitle,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f)
                )
                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        isLoading = true
                        errorMessage = null
                        coroutineScope.launch {
                            val result = signInWithGooglePlatform(platformContext)
                            result.onSuccess { user ->
                                currentUser = user
                                isLoading = false
                            }.onFailure { error ->
                                errorMessage = error.message ?: "Sign-in failed"
                                isLoading = false
                            }
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    contentPadding = PaddingValues(vertical = 12.dp, horizontal = 16.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = TablerIcons.Outlined.BrandGoogle,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = Color.White
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = strings.loginWithGoogle,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }

                if (errorMessage != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = errorMessage!!,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        } else {
            val user = currentUser!!
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (!user.photoUrl.isNullOrBlank()) {
                            AsyncImage(
                                model = user.photoUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        } else {
                            Icon(
                                imageVector = TablerIcons.Outlined.User,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = user.displayName ?: strings.userDefaultName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = user.email ?: "",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            isSyncing = true
                            coroutineScope.launch {
                                viewModel.onEvent(SettingsUiEvent.SyncDataClicked)
                                isSyncing = false
                                lastSyncedText = strings.justNow
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.small,
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF27C93F),
                            contentColor = Color.White
                        )
                    ) {
                        if (isSyncing) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = TablerIcons.Outlined.CloudUpload,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = strings.sync,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Button(
                        onClick = {
                            showPullDialog = true
                        },
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.small,
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF0288D1),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = TablerIcons.Outlined.CloudDownload,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = strings.pullData,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Button(
                        onClick = {
                            showLogoutDialog = true
                        },
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.small,
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE53935),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = TablerIcons.Outlined.Logout,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = strings.logout,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}