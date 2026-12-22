package com.shark.kty

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Copyright
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RemoveModerator
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.core.content.FileProvider
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.withContext
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.entity.Library
import rikka.shizuku.Shizuku
import roro.stellar.Stellar
import roro.stellar.manager.StellarSettings
import roro.stellar.manager.adb.AdbPairingService
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Notes
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.CouiDialogActionStyle
import com.itos.coui.dialog.CouiDialogDefaults
import com.itos.coui.dialog.Dialog
import com.itos.coui.effect.CouiFloatingRenderer
import com.itos.coui.effect.couiButtonFeedback
import com.itos.coui.effect.couiNavigationFeedback
import com.itos.coui.icons.CouiIcons
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Divider
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.layout.Scaffold
import com.itos.coui.menu.CouiMenuItem
import com.itos.coui.menu.Menu
import com.itos.coui.menu.couiMenuAnchor
import com.itos.coui.menu.rememberCouiMenuAnchor
import com.itos.coui.navigation.CouiNavigationItem
import com.itos.coui.navigation.NavigationBar
import com.itos.coui.shape.CouiShape
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.text.rememberCouiTextStyle
import com.itos.coui.theme.CouiTheme
import com.itos.coui.theme.LocalCouiContentColor
import com.itos.coui.topappbar.TopAppBar
import com.itos.coui.topappbar.TopAppBarButton
import android.content.Context

private const val PROJECT_URL = "https://github.com/kpgc10kai/Shark-en"

private data class LicenseText(
    val name: String,
    val url: String?,
    val content: String? = null,
    val asset: String? = null,
)

private data class LicenseItem(
    val name: String,
    val version: String? = null,
    val author: String? = null,
    val website: String? = null,
    val licenses: List<LicenseText> = emptyList(),
)

private data class LocalLicense(
    val title: String,
    val summary: String,
    val licenseName: String,
    val asset: String,
    val url: String?,
)

private val localLicenses = listOf(
    LocalLicense(
        "Shark-en (this project)",
        "Project's own code",
        "GPL-3.0",
        "licenses/GPL-3.0.txt",
        "https://www.gnu.org/licenses/gpl-3.0.html"
    ),
    LocalLicense(
        "NOTICE",
        "Third-party sources, attribution and notices",
        "NOTICE",
        "licenses/NOTICE.txt",
        null
    ),
    LocalLicense(
        "SUSFS guard / Hybrid Mount",
        "Kernel modules shipped with the app",
        "GPL-2.0",
        "licenses/GPL-2.0.txt",
        "https://www.gnu.org/licenses/old-licenses/gpl-2.0.html"
    ),
    LocalLicense(
        "AzirX1337 CVE-2026-98260",
        "MIT-licensed reference implementation",
        "MIT",
        "licenses/MIT.txt",
        "https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak"
    ),
    LocalLicense(
        "YuKongA CVE-2026-98260",
        "MIT-licensed reference implementation",
        "MIT",
        "licenses/MIT.txt",
        "https://github.com/YuKongA/CVE-2026-98260"
    )
)

private fun Library.toLicenseItem(): LicenseItem = LicenseItem(
    name = name,
    version = artifactVersion,
    author = developers.joinToString(", ") { it.name.orEmpty() }
        .ifBlank { organization?.name.orEmpty() },
    website = website,
    licenses = licenses.map { LicenseText(it.name, it.url, it.licenseContent) },
)

private enum class AboutPage { HOME, LICENSES }

class MainActivity : ComponentActivity() {
    private val logs = mutableStateListOf<String>()
    private val timeFmt = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.US)
    private var busy by mutableStateOf(false)
    private var authorized by mutableStateOf(false)
    private var binderReady by mutableStateOf(false)
    private var ksuActive by mutableStateOf(false)
    private var exploit by mutableStateOf(ExploitKind.UNSUPPORTED)
    private var manager by mutableStateOf(ManagerKind.KERNELSU)
    private var kernelVersion by mutableStateOf("")
    private var deviceModel by mutableStateOf("")
    private var selinuxText by mutableStateOf("")
    private var antiRootGuard by mutableStateOf(true)
    private var softRebootAfter by mutableStateOf(false)
    private var softRebootDelayMin by mutableStateOf(0)
    private var softRebootJob: Job? = null
    private var autoRootOnBoot by mutableStateOf(false)
    private var autoRootRequested by mutableStateOf(false)
    private val softRebootDelays = listOf(0, 1, 2, 3)
    private var unloadGuard by mutableStateOf(true)
    private var susfsSupport by mutableStateOf(false)
    private var vfsSupport by mutableStateOf(false)
    private var dynamicSwitching by mutableStateOf(false)
    private var universalLoaded by mutableStateOf(false)
    private var hotManager by mutableStateOf(ManagerKind.KERNELSU)
    private var hotSwitchBusy by mutableStateOf(false)
    private var hotSwitchError by mutableStateOf<String?>(null)
    private var tab by mutableStateOf(AppTab.HOME)
    private var showManual by mutableStateOf(false)
    private var showExtras by mutableStateOf(false)
    private var historyEntries by mutableStateOf(listOf<HistoryStore.Entry>())
    private var historyDetail by mutableStateOf<HistoryStore.Entry?>(null)
    private var historyDetailText by mutableStateOf("")
    private var pendingUpdate by mutableStateOf<UpdateChecker.UpdateInfo?>(null)
    private var updateDialogVisible by mutableStateOf(false)
    private var updateDownloading by mutableStateOf(false)
    private var updateProgress by mutableStateOf(0f)
    private var updateError by mutableStateOf<String?>(null)
    private var pendingApk by mutableStateOf<File?>(null)
    private var updateCheckedThisForeground = false
    private var droidspacesDialogVisible by mutableStateOf(false)
    private var droidspacesLoading by mutableStateOf(false)
    private var droidspacesRelease by mutableStateOf<DroidspacesModule.Release?>(null)
    private var droidspacesDownloading by mutableStateOf(false)
    private var droidspacesProgress by mutableStateOf(0f)
    private var droidspacesError by mutableStateOf<String?>(null)
    private var droidspacesSavedPath by mutableStateOf<String?>(null)
    private var pairingHelperEnabled by mutableStateOf(false)
    /* UI-only state hoisted for the COUI top bar / dialogs. */
    private var aboutPage by mutableStateOf(AboutPage.HOME)
    private var aboutLicense by mutableStateOf<LocalLicense?>(null)
    private val permissionListener = Shizuku.OnRequestPermissionResultListener { code, result ->
        if (code == REQ_SHIZUKU) onPermissionResult(result == PackageManager.PERMISSION_GRANTED)
    }
    private val stellarPermissionListener = Stellar.OnRequestPermissionResultListener { code, allowed, _ ->
        if (code == REQ_SHIZUKU) onPermissionResult(allowed)
    }
    private val binderListener = Shizuku.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }
    private val stellarBinderListener = Stellar.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }
    private fun onPermissionResult(ok: Boolean) {
        authorized = ok
        addLog(if (ok) "${PrivService.pick()?.label ?: "Backend"} authorized" else "permission denied")
        if (ok) refreshKsuAsync()
    }
    override fun onResume() {
        super.onResume()
        pairingHelperEnabled = isPairingAccessibilityEnabled()
    }
    override fun onStart() {
        super.onStart()
        pairingHelperEnabled = isPairingAccessibilityEnabled()
        if (BuildConfig.VERSION_NAME.contains("exp", ignoreCase = true)) return
        if (updateCheckedThisForeground) return
        updateCheckedThisForeground = true
        if (updateDialogVisible || updateDownloading) return
        lifecycleScope.launch {
            when (val result = runCatching { UpdateChecker.check(applicationContext) }.getOrNull()) {
                is UpdateCheckResult.Available -> {
                    if (!updateDialogVisible) {
                        pendingUpdate = result.info
                        pendingApk = null
                        updateError = null
                        updateDialogVisible = true
                    }
                }
                else -> Unit
            }
        }
    }
    private fun checkForUpdatesManually() {
        if (updateDownloading) return
        Toast.makeText(this, getString(R.string.checking_updates), Toast.LENGTH_SHORT).show()
        lifecycleScope.launch {
            when (val result = runCatching { UpdateChecker.check(applicationContext) }.getOrNull()) {
                is UpdateCheckResult.Available -> {
                    pendingUpdate = result.info
                    pendingApk = null
                    updateError = null
                    updateDialogVisible = true
                }
                UpdateCheckResult.UpToDate -> {
                    Toast.makeText(this@MainActivity, getString(R.string.up_to_date), Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this@MainActivity, getString(R.string.update_check_failed), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    private fun openDroidspacesDialog() {
        if (droidspacesDownloading) return
        droidspacesDialogVisible = true
        droidspacesRelease = null
        droidspacesSavedPath = null
        droidspacesError = null
        loadDroidspacesRelease()
    }
    private fun loadDroidspacesRelease() {
        droidspacesLoading = true
        droidspacesError = null
        lifecycleScope.launch {
            runCatching { DroidspacesModule.latest() }
                .onSuccess { droidspacesRelease = it }
                .onFailure { droidspacesError = it.message ?: getString(R.string.release_fetch_failed) }
            droidspacesLoading = false
        }
    }
    private fun downloadDroidspacesModule() {
        val release = droidspacesRelease ?: return
        if (droidspacesDownloading) return
        droidspacesDownloading = true
        droidspacesProgress = 0f
        droidspacesError = null
        lifecycleScope.launch {
            runCatching {
                DroidspacesModule.download(applicationContext, release) { progress ->
                    droidspacesProgress = progress
                }
            }.onSuccess {
                droidspacesSavedPath = it
            }.onFailure {
                droidspacesError = it.message ?: getString(R.string.download_failed)
            }
            droidspacesDownloading = false
        }
    }
    private fun formatSize(bytes: Long): String = when {
        bytes <= 0 -> getString(R.string.unknown_size)
        bytes >= 1024 * 1024 -> "%.2f MB".format(bytes / 1024.0 / 1024.0)
        else -> "%.0f KB".format(bytes / 1024.0)
    }
    override fun onStop() {
        updateCheckedThisForeground = false
        super.onStop()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        window.isNavigationBarContrastEnforced = false
        super.onCreate(savedInstanceState)
        Shizuku.addRequestPermissionResultListener(permissionListener)
        Shizuku.addBinderReceivedListenerSticky(binderListener)
        Stellar.addRequestPermissionResultListener(stellarPermissionListener)
        Stellar.addBinderReceivedListenerSticky(stellarBinderListener)
        binderReady = PrivService.pick() != null
        refreshAuth()
        antiRootGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("antiroot_guard", true)
        softRebootAfter = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("soft_reboot_after", false)
        softRebootDelayMin = getSharedPreferences("pyb110", MODE_PRIVATE).getInt("soft_reboot_delay_min", 0)
        autoRootOnBoot = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean(AutoRootBootReceiver.KEY_ENABLED, false)
        autoRootRequested = intent?.getBooleanExtra(AutoRootBootReceiver.EXTRA_AUTO_ROOT, false) == true
        if (autoRootRequested) {
            addLog("Auto root on boot: starting")
        }
        StellarSettings.init(this)
        requestShellBinder()
        if (WirelessAdb.connected || PrivService.pick() != null) {
            ShellSupervisorService.start(this)
        }
        val adbPairingPort = intent?.getIntExtra("adb_pairing_port", -1) ?: -1
        if (adbPairingPort > 0) {
            lifecycleScope.launch(Dispatchers.IO) {
                val ok = WirelessAdb.connect(applicationContext, "127.0.0.1", adbPairingPort)
                withContext(Dispatchers.Main) {
                    if (ok) {
                        addLog("Wireless ADB connected (port $adbPairingPort)")
                        binderReady = true
                        authorized = true
                        AdbPairingService.cancel(this@MainActivity)
                    } else {
                        addLog("Wireless ADB connection failed (port $adbPairingPort)")
                    }
                }
            }
        }
        unloadGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("unload_guard", true)
        susfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("susfs_support", false)
        vfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("vfs_support", false)
        val savedManager = getSharedPreferences("pyb110", MODE_PRIVATE).getString("manager", null)
        manager = runCatching { ManagerKind.valueOf(savedManager ?: "") }.getOrDefault(ManagerKind.KERNELSU)
        kernelVersion = runCatching { android.system.Os.uname().release }.getOrDefault(getString(R.string.unknown))
        val mapped = PROFILE_BY_RELEASE[kernelVersion] ?: ExploitKind.UNSUPPORTED
        val resolved = if (isBlockedDevice()) ExploitKind.UNSUPPORTED
            else if (mapped == ExploitKind.V2562 && !isV2562Device()) ExploitKind.UNSUPPORTED
            else mapped
        exploit = when (resolved) {
            ExploitKind.CVE66118_HYPEROS4 -> resolveHyperOs4Variant()
            ExploitKind.CVE66118 -> resolveOnePlus13Variant()
            else -> resolved
        }
        // K80 was promoted to stable in 2.5.23 and must not be gated by the
        // experimental-only build flag. Keep the remaining unverified profiles
        // behind that flag.
        if (!BuildConfig.ALLOW_EXPERIMENTAL_PROFILES && (
                exploit == ExploitKind.CVE66118_X8PROMAX ||
                exploit == ExploitKind.CVE66118_PADMINI ||
                exploit == ExploitKind.CVE66118_HYPEROS4)
        ) {
            exploit = ExploitKind.UNSUPPORTED
        }
        // The CVE61157 family invokes its native runner with a hardcoded
        // "ksu" argument. FinaSU is now allowed for the OnePlus 13R
        // (CPH2691) specifically. Other managers remain blocked until the
        // native chain accepts a selectable manager.
        if (isCve61157Family() &&
            !(exploit == ExploitKind.CVE61157) &&
            manager != ManagerKind.KERNELSU &&
            manager != ManagerKind.FINASU
        ) {
            manager = ManagerKind.KERNELSU
        }
        // The X300 Ultra chain loads the LKM extracted from the selected
        // manager, so every manager is selectable; only the X300 Pro chain
        // still pairs its bundled KernelSU-Next image exclusively. A fresh
        // X300 Ultra install defaults to Next because it has the longest
        // on-device record on this kernel.
        if (exploit == ExploitKind.V2562 && savedManager == null) { manager = ManagerKind.NEXT }
        if (exploit == ExploitKind.CPH2841 && savedManager == null) { manager = ManagerKind.KERNELSU }
        if (exploit == ExploitKind.CVE99491_X300PRO && savedManager == null) { manager = ManagerKind.NEXT }
        if (exploit == ExploitKind.CVE61258_X300PRO) { manager = ManagerKind.NEXT }
        if (manager == ManagerKind.DYNAMIC && !supportsUniversal()) { manager = ManagerKind.KERNELSU }
        dynamicSwitching = manager == ManagerKind.DYNAMIC
        hotManager = if (dynamicSwitching) ManagerKind.KERNELSU else manager
        deviceModel = resolveDeviceName()
        refreshStaticStateAsync()
        refreshKsuAsync()
        setContent {
            CouiTheme(darkTheme = isSystemInDarkTheme()) {
                AppRoot()
            }
        }
    }
    /* ===== Root chrome ===== */
    @Composable
    private fun AppRoot() {
        val dark = CouiTheme.isDark
        val overlayVisible = showManual || showExtras
        BackHandler(
            enabled = aboutLicense != null || showManual || showExtras ||
                (tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES)
        ) {
            when {
                aboutLicense != null -> aboutLicense = null
                showManual -> showManual = false
                showExtras -> showExtras = false
                tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES -> aboutPage = AboutPage.HOME
            }
        }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                when {
                    showExtras -> AppTopBar(stringResource(R.string.extras), onBack = { showExtras = false })
                    showManual -> AppTopBar(stringResource(R.string.manual), onBack = { showManual = false })
                    tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES -> AppTopBar(
                        stringResource(R.string.licenses),
                        onBack = { aboutPage = AboutPage.HOME }
                    )
                    else -> AppTopBar(
                        title = if (tab == AppTab.HOME) "Shark-en" else stringResource(tab.labelRes),
                        large = tab == AppTab.HOME,
                        actions = if (tab == AppTab.LOGS) {
                            {
                                val label = stringResource(R.string.export_log)
                                TopAppBarButton(onClick = { shareCurrentLog() }) {
                                    AppIcon(Icons.Filled.Share, label, Modifier.size(24.dp))
                                }
                            }
                        } else {
                            null
                        }
                    )
                }
            },
            bottomBar = {
                if (!overlayVisible) {
                    AppBottomBar(selected = tab, onSelect = { tab = it })
                }
            }
        ) { inner ->
            Box(modifier = Modifier.fillMaxSize()) {
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = {
                        val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                        (slideInHorizontally(tween(240)) { it / 4 * dir } + fadeIn(tween(240)))
                            .togetherWith(
                                slideOutHorizontally(tween(240)) { -it / 4 * dir } + fadeOut(tween(240))
                            )
                    },
                    label = "tab",
                    modifier = Modifier.fillMaxSize()
                ) { current ->
                    when (current) {
                        AppTab.HOME -> HomeScreen(inner)
                        AppTab.LOGS -> LogScreen(inner)
                        AppTab.HISTORY -> HistoryScreen(inner)
                        AppTab.ABOUT -> AboutScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showManual,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) {
                                detectTapGestures { }
                            }
                    ) {
                        ManualScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showExtras,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) {
                                detectTapGestures { }
                            }
                    ) {
                        ExtrasScreen(inner)
                    }
                }
            }
        }
        UpdateDialog()
        DroidspacesDialog()
        LicenseDetailDialog()
    }
    @Composable
    private fun AppTopBar(
        title: String,
        onBack: (() -> Unit)? = null,
        large: Boolean = false,
        actions: (@Composable androidx.compose.foundation.layout.RowScope.() -> Unit)? = null,
    ) {
        TopAppBar(
            title = {
                if (large) {
                    // 1.5x the PageTitle size, then trimmed to 90%: the home
                    // header is the app title. BasicText does not inherit the
                    // COUI content colour, so set it explicitly.
                    val style = rememberCouiTextStyle(CouiTextKind.PageTitle).copy(
                        fontSize = 43.sp,
                        lineHeight = 47.sp,
                        color = CouiTheme.colorScheme.onSurface
                    )
                    BasicText(text = title, style = style, maxLines = 1, overflow = TextOverflow.Ellipsis)
                } else {
                    Text(
                        text = title,
                        kind = CouiTextKind.Toolbar,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start
                    )
                }
            },
            navigationIcon = {
                if (onBack != null) CouiBackButton(onBack)
            },
            actions = actions ?: {}
        )
    }
    @Composable
    private fun CouiBackButton(onBack: () -> Unit) {
        val backLabel = stringResource(R.string.back)
        if (Build.VERSION.SDK_INT >= 34) {
            TopAppBarButton(onClick = onBack) {
                AppIcon(CouiIcons.Back, backLabel, Modifier.size(24.dp))
            }
        } else {
            val dark = CouiTheme.isDark
            val source = remember { MutableInteractionSource() }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CouiShape(24.dp, 2f))
                    .couiButtonFeedback(dark, source, true)
                    .clickable(source, indication = null, role = Role.Button, onClick = onBack)
                    .semantics { contentDescription = backLabel },
                contentAlignment = Alignment.Center
            ) {
                AppIcon(CouiIcons.Back, null, Modifier.size(24.dp))
            }
        }
    }
    @Composable
    private fun AppBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        // Fixed bar, matching the original layout: the floating COUI material
        // looked different from the app's own screenshots.
        PlainBottomBar(selected = selected, onSelect = onSelect)
    }
    /* Floating bottom-bar material is unavailable on API 33, so use flat slots
       with the same COUI palette. */
    @Composable
    private fun PlainBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val dark = CouiTheme.isDark
        val scheme = CouiTheme.colorScheme
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(scheme.surface)
                .windowInsetsPadding(WindowInsets.navigationBars.only(WindowInsetsSides.Bottom))
                .height(64.dp)
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTab.entries.forEach { entry ->
                val source = remember { MutableInteractionSource() }
                val tint = if (entry == selected) scheme.accent else scheme.onSurfaceVariant
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(percent = 50))
                        .couiNavigationFeedback(dark, source)
                        .selectable(
                            selected = entry == selected,
                            interactionSource = source,
                            indication = null,
                            role = Role.Tab,
                            onClick = { onSelect(entry) }
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AppIcon(entry.icon, null, Modifier.size(24.dp), tint = tint)
                    Text(
                        text = stringResource(entry.labelRes),
                        kind = CouiTextKind.LabelSmall,
                        color = tint
                    )
                }
            }
        }
    }
}
