package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppScreen
import com.example.ui.screens.CustomizerScreen
import com.example.ui.screens.HomeScreenPreview
import com.example.ui.screens.LockScreenAndControlCenterScreen
import com.example.ui.screens.ThemeDetailScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.ObsidianBg
import com.example.viewmodel.AquoraViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        AquoraAppRoot()
      }
    }
  }
}

@Composable
fun AquoraAppRoot(viewModel: AquoraViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val snackbarHostState = remember { SnackbarHostState() }
  val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current

  androidx.compose.runtime.DisposableEffect(lifecycleOwner) {
    val observer =
      androidx.lifecycle.LifecycleEventObserver { _, event ->
        when (event) {
          androidx.lifecycle.Lifecycle.Event.ON_START -> viewModel.setAppForeground(true)
          androidx.lifecycle.Lifecycle.Event.ON_STOP -> viewModel.setAppForeground(false)
          else -> Unit
        }
      }
    lifecycleOwner.lifecycle.addObserver(observer)
    onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
  }

  LaunchedEffect(uiState.statusToast) {
    val msg = uiState.statusToast
    if (!msg.isNullOrBlank()) {
      snackbarHostState.showSnackbar(msg)
      viewModel.clearToast()
    }
  }

  val rootContent: @Composable () -> Unit = {
    AnimatedContent(
      targetState = uiState.currentScreen,
      transitionSpec = { fadeIn() togetherWith fadeOut() },
      label = "aquora_screen_router",
    ) { screen ->
      when (screen) {
        AppScreen.THEME_DETAIL ->
          ThemeDetailScreen(
            uiState = uiState,
            onOpenLockPreview = { viewModel.navigateTo(AppScreen.LOCK_SCREEN) },
            onOpenHomePreview = { viewModel.navigateTo(AppScreen.HOME_SCREEN) },
            onOpenCustomizer = { tab -> viewModel.openCustomizer(tab) },
            onToggleDescription = viewModel::toggleDescriptionExpanded,
            onToggleFollow = viewModel::toggleFollowCreator,
            onOpenApplySheet = { viewModel.setShowAdvancedApplySheet(true) },
            onDismissApplySheet = { viewModel.setShowAdvancedApplySheet(false) },
            onToggleApplyTarget = viewModel::toggleApplyTarget,
            onConfirmApply = viewModel::applyThemeAndLaunchSimulator,
            onTogglePhoneFrame = viewModel::togglePhoneFrameMode,
            onResetDefaults = viewModel::resetThemeDefaults,
            onShowToast = viewModel::showToast,
          )
        AppScreen.LOCK_SCREEN ->
          LockScreenAndControlCenterScreen(
            uiState = uiState,
            onBackToThemeStore = { viewModel.navigateTo(AppScreen.THEME_DETAIL) },
            onOpenHomeScreen = { viewModel.navigateTo(AppScreen.HOME_SCREEN) },
            onOpenCustomizer = { tab -> viewModel.openCustomizer(tab) },
            onSetControlCenterOpen = viewModel::setControlCenterOpen,
            onSetControlCenterPopup = viewModel::setControlCenterPopup,
            onToggleWifi = viewModel::toggleWifi,
            onToggleMobileData = viewModel::toggleMobileData,
            onToggleBluetooth = viewModel::toggleBluetooth,
            onToggleFlashlight = viewModel::toggleFlashlight,
            onSetBrightness = viewModel::setBrightness,
            onSetVolume = viewModel::setVolume,
            onSetRingerVolume = viewModel::setRingerVolume,
            onSetAlarmVolume = viewModel::setAlarmVolume,
            onToggleAutoBrightness = viewModel::toggleAutoBrightness,
            onToggleDarkModeTile = viewModel::toggleDarkModeTile,
            onToggleReadingMode = viewModel::toggleReadingMode,
            onToggleRingerTimer = viewModel::toggleRingerTimer,
            onToggleDndTimer = viewModel::toggleDndTimer,
            onTogglePlayPause = viewModel::togglePlayPause,
            onSeekTrack = viewModel::seekTrack,
            onSkipTrack = viewModel::skipTrack,
            onToggleQuickTile = viewModel::toggleQuickTile,
            onDismissNotification = viewModel::dismissNotification,
            onRestoreNotifications = viewModel::restoreNotifications,
            onShowToast = viewModel::showToast,
          )
        AppScreen.HOME_SCREEN ->
          HomeScreenPreview(
            uiState = uiState,
            onBackToLockScreen = { viewModel.navigateTo(AppScreen.LOCK_SCREEN) },
            onBackToThemeStore = { viewModel.navigateTo(AppScreen.THEME_DETAIL) },
            onOpenCustomizer = { tab -> viewModel.openCustomizer(tab) },
            onShowToast = viewModel::showToast,
          )
        AppScreen.CUSTOMIZER ->
          CustomizerScreen(
            uiState = uiState,
            onSelectTab = viewModel::selectCustomizerTab,
            onUpdateDraft = viewModel::updateDraftConfig,
            onToggleWidget = viewModel::toggleSelectedWidget,
            onCommitChanges = viewModel::commitCustomizerChanges,
            onCancelChanges = viewModel::cancelCustomizerChanges,
          )
      }
    }
  }

  Box(
    modifier = Modifier.fillMaxSize().background(ObsidianBg),
    contentAlignment = Alignment.Center,
  ) {
    if (uiState.showPhoneFrameMode) {
      Box(
        modifier =
          Modifier.padding(16.dp)
            .widthIn(max = 420.dp)
            .fillMaxSize()
            .clip(RoundedCornerShape(38.dp))
            .border(4.dp, Color(0xFF2D3342), RoundedCornerShape(38.dp))
      ) {
        rootContent()
      }
    } else {
      rootContent()
    }

    SnackbarHost(
      hostState = snackbarHostState,
      modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 78.dp),
    )
  }
}
