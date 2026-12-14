package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AquoraPreferencesRepository
import com.example.model.AppScreen
import com.example.model.AquoraThemeConfig
import com.example.model.BottomButtonGesture
import com.example.model.ControlCenterPopup
import com.example.model.ControlCenterState
import com.example.model.CustomizerTab
import com.example.model.DefaultNotifications
import com.example.model.DepthMode
import com.example.model.LockNotification
import com.example.model.MusicStyleMode
import com.example.model.SmallBarGesture
import com.example.model.WidgetPosition
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AquoraUiState(
  val currentScreen: AppScreen = AppScreen.THEME_DETAIL,
  val activeCustomizerTab: CustomizerTab = CustomizerTab.TIME,
  val showAdvancedApplySheet: Boolean = false,
  val isApplyingTheme: Boolean = false,
  val applyProgress: Float = 0f,
  val config: AquoraThemeConfig = AquoraThemeConfig(),
  val draftConfig: AquoraThemeConfig = AquoraThemeConfig(),
  val controlCenter: ControlCenterState = ControlCenterState(),
  val notifications: List<LockNotification> = DefaultNotifications,
  val isDescriptionExpanded: Boolean = false,
  val showPhoneFrameMode: Boolean = false,
  val isAppInForeground: Boolean = true,
  val statusToast: String? = null,
)

@OptIn(ExperimentalCoroutinesApi::class)
class AquoraViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = AquoraPreferencesRepository(application.applicationContext)

  private val _uiState = MutableStateFlow(AquoraUiState())
  val uiState: StateFlow<AquoraUiState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      val saved = repository.configFlow.first()
      _uiState.update { it.copy(config = saved, draftConfig = saved) }
    }
    // Zero-overhead ticker: suspends completely when backgrounded, paused, or off Lock Screen
    viewModelScope.launch {
      _uiState
        .map { state ->
          val batterySaver = state.controlCenter.quickActionStates["battery_saver"] == true
          state.isAppInForeground &&
            state.currentScreen == AppScreen.LOCK_SCREEN &&
            state.controlCenter.isPlaying &&
            !batterySaver
        }
        .distinctUntilChanged()
        .flatMapLatest { shouldTick ->
          flow {
            while (shouldTick) {
              delay(1000L)
              emit(Unit)
            }
          }
        }
        .collect {
          _uiState.update { state ->
            val dur = state.controlCenter.trackDurationSec.coerceAtLeast(1)
            val nextSec = (state.controlCenter.trackElapsedSec + 1) % dur
            state.copy(controlCenter = state.controlCenter.copy(trackElapsedSec = nextSec))
          }
        }
    }
  }

  fun setAppForeground(inForeground: Boolean) {
    _uiState.update { it.copy(isAppInForeground = inForeground) }
  }

  fun showToast(message: String) {
    _uiState.update { it.copy(statusToast = message) }
  }

  fun clearToast() {
    _uiState.update { it.copy(statusToast = null) }
  }

  fun togglePhoneFrameMode() {
    _uiState.update { it.copy(showPhoneFrameMode = !it.showPhoneFrameMode) }
  }

  fun toggleDescriptionExpanded() {
    _uiState.update { it.copy(isDescriptionExpanded = !it.isDescriptionExpanded) }
  }

  fun toggleFollowCreator() {
    updateAndSaveConfig {
      val nextFollow = !it.isFollowingCreator
      showToast(if (nextFollow) "Mengikuti Maidul Islam" else "Berhenti mengikuti Maidul Islam")
      it.copy(isFollowingCreator = nextFollow)
    }
  }

  fun setShowAdvancedApplySheet(show: Boolean) {
    _uiState.update { it.copy(showAdvancedApplySheet = show) }
  }

  fun toggleApplyTarget(lock: Boolean? = null, home: Boolean? = null, icons: Boolean? = null, system: Boolean? = null) {
    _uiState.update { state ->
      val c = state.config
      state.copy(
        config =
          c.copy(
            applyLockScreen = lock ?: c.applyLockScreen,
            applyHomeScreen = home ?: c.applyHomeScreen,
            applyIcons = icons ?: c.applyIcons,
            applySystem = system ?: c.applySystem,
          )
      )
    }
  }

  fun applyThemeAndLaunchSimulator() {
    if (_uiState.value.isApplyingTheme) return
    _uiState.update { it.copy(showAdvancedApplySheet = false, isApplyingTheme = true, applyProgress = 0.08f) }
    viewModelScope.launch {
      val steps = listOf(0.28f, 0.56f, 0.84f, 1.0f)
      for (p in steps) {
        delay(220L)
        _uiState.update { it.copy(applyProgress = p) }
      }
      delay(160L)
      val targetScreen =
        if (_uiState.value.config.applyLockScreen) AppScreen.LOCK_SCREEN else AppScreen.HOME_SCREEN
      _uiState.update {
        it.copy(
          isApplyingTheme = false,
          applyProgress = 0f,
          currentScreen = targetScreen,
          controlCenter = it.controlCenter.copy(isOpen = false, activePopup = ControlCenterPopup.NONE),
        )
      }
    }
  }

  fun navigateTo(screen: AppScreen) {
    _uiState.update {
      if (screen == AppScreen.CUSTOMIZER) {
        it.copy(
          currentScreen = screen,
          draftConfig = it.config,
          controlCenter = it.controlCenter.copy(isOpen = false, activePopup = ControlCenterPopup.NONE),
        )
      } else {
        it.copy(
          currentScreen = screen,
          controlCenter = it.controlCenter.copy(isOpen = false, activePopup = ControlCenterPopup.NONE),
        )
      }
    }
  }

  fun openCustomizer(tab: CustomizerTab = CustomizerTab.TIME) {
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.CUSTOMIZER,
        activeCustomizerTab = tab,
        draftConfig = it.config,
        controlCenter = it.controlCenter.copy(isOpen = false, activePopup = ControlCenterPopup.NONE),
      )
    }
  }

  fun selectCustomizerTab(tab: CustomizerTab) {
    _uiState.update { it.copy(activeCustomizerTab = tab) }
  }

  fun updateDraftConfig(transform: (AquoraThemeConfig) -> AquoraThemeConfig) {
    _uiState.update { state ->
      val updated = transform(state.draftConfig)
      state.copy(draftConfig = updated)
    }
  }

  fun commitCustomizerChanges() {
    val draft = _uiState.value.draftConfig
    _uiState.update {
      it.copy(
        config = draft,
        currentScreen = AppScreen.LOCK_SCREEN,
        statusToast = "Kustomisasi Aquora diterapkan",
      )
    }
    viewModelScope.launch { repository.saveConfig(draft) }
  }

  fun cancelCustomizerChanges() {
    _uiState.update {
      it.copy(
        draftConfig = it.config,
        currentScreen = AppScreen.LOCK_SCREEN,
      )
    }
  }

  private fun updateAndSaveConfig(transform: (AquoraThemeConfig) -> AquoraThemeConfig) {
    _uiState.update { state ->
      val next = transform(state.config)
      viewModelScope.launch { repository.saveConfig(next) }
      state.copy(config = next, draftConfig = next)
    }
  }

  // Control Center Controls
  fun setControlCenterOpen(open: Boolean) {
    _uiState.update {
      it.copy(
        controlCenter =
          it.controlCenter.copy(
            isOpen = open,
            activePopup = if (open) it.controlCenter.activePopup else ControlCenterPopup.NONE,
          )
      )
    }
  }

  fun setControlCenterPopup(popup: ControlCenterPopup) {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(activePopup = popup)) }
  }

  fun toggleWifi() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(wifiConnected = !it.controlCenter.wifiConnected)) }
  }

  fun toggleMobileData() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(mobileDataOn = !it.controlCenter.mobileDataOn)) }
  }

  fun toggleBluetooth() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(bluetoothOn = !it.controlCenter.bluetoothOn)) }
  }

  fun toggleFlashlight() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(flashlightOn = !it.controlCenter.flashlightOn)) }
  }

  fun setBrightness(value: Float) {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(brightness = value.coerceIn(0.15f, 1f))) }
  }

  fun setVolume(value: Float) {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(volume = value.coerceIn(0f, 1f))) }
  }

  fun setRingerVolume(value: Float) {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(ringerVolume = value.coerceIn(0f, 1f))) }
  }

  fun setAlarmVolume(value: Float) {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(alarmVolume = value.coerceIn(0f, 1f))) }
  }

  fun toggleAutoBrightness() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(autoBrightness = !it.controlCenter.autoBrightness)) }
  }

  fun toggleDarkModeTile() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(darkMode = !it.controlCenter.darkMode)) }
  }

  fun toggleReadingMode() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(readingMode = !it.controlCenter.readingMode)) }
  }

  fun toggleRingerTimer() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(ringerTimerSet = !it.controlCenter.ringerTimerSet)) }
  }

  fun toggleDndTimer() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(dndTimerSet = !it.controlCenter.dndTimerSet)) }
  }

  fun togglePlayPause() {
    _uiState.update { it.copy(controlCenter = it.controlCenter.copy(isPlaying = !it.controlCenter.isPlaying)) }
  }

  fun seekTrack(progress: Float) {
    _uiState.update { state ->
      val sec = (progress.coerceIn(0f, 1f) * state.controlCenter.trackDurationSec).toInt()
      state.copy(controlCenter = state.controlCenter.copy(trackElapsedSec = sec))
    }
  }

  fun skipTrack(deltaSec: Int) {
    _uiState.update { state ->
      val dur = state.controlCenter.trackDurationSec
      val next = ((state.controlCenter.trackElapsedSec + deltaSec) % dur + dur) % dur
      state.copy(controlCenter = state.controlCenter.copy(trackElapsedSec = next))
    }
  }

  fun toggleQuickTile(id: String) {
    _uiState.update { state ->
      val current = state.controlCenter.quickActionStates[id] ?: false
      val nextMap = state.controlCenter.quickActionStates.toMutableMap().apply { put(id, !current) }
      state.copy(controlCenter = state.controlCenter.copy(quickActionStates = nextMap))
    }
  }

  fun dismissNotification(id: String) {
    _uiState.update { state -> state.copy(notifications = state.notifications.filterNot { it.id == id }) }
  }

  fun restoreNotifications() {
    _uiState.update { it.copy(notifications = DefaultNotifications) }
  }

  // Convenience draft helpers for Customizer
  fun toggleSelectedWidget(widgetId: String) {
    updateDraftConfig { c ->
      val list = c.selectedWidgetIds.toMutableList()
      if (list.contains(widgetId)) {
        if (list.size > 1) list.remove(widgetId)
      } else {
        if (list.size >= 4) list.removeAt(0)
        list.add(widgetId)
      }
      c.copy(selectedWidgetIds = list)
    }
  }

  fun resetThemeDefaults() {
    val defaults = AquoraThemeConfig()
    _uiState.update {
      it.copy(
        config = defaults,
        draftConfig = defaults,
        notifications = DefaultNotifications,
        statusToast = "Tema Aquora dikembalikan ke awal",
      )
    }
    viewModelScope.launch { repository.saveConfig(defaults) }
  }
}
