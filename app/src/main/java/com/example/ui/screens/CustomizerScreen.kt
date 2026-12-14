package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Wallpaper
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AquoraThemeConfig
import com.example.model.CustomizerTab
import com.example.model.WidgetPosition
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.WallpaperLayer
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.HyperBlue
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.viewmodel.AquoraUiState

@Composable
fun CustomizerScreen(
  uiState: AquoraUiState,
  onSelectTab: (CustomizerTab) -> Unit,
  onUpdateDraft: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
  onToggleWidget: (String) -> Unit,
  onCommitChanges: () -> Unit,
  onCancelChanges: () -> Unit,
) {
  val draft = uiState.draftConfig
  val activeTab = uiState.activeCustomizerTab
  var pickerTargetSlot by remember { mutableIntStateOf(0) } // 0 = wallpaper, 1 = widget1, 2 = widget2

  val photoPickerLauncher =
    rememberLauncherForActivityResult(contract = ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri != null) {
        val uriStr = uri.toString()
        when (pickerTargetSlot) {
          0 -> onUpdateDraft { it.copy(selectedWallpaperId = "custom_upload", customWallpaperUri = uriStr) }
          1 -> onUpdateDraft { it.copy(customWidgetImageUri1 = uriStr) }
          2 -> onUpdateDraft { it.copy(customWidgetImageUri2 = uriStr) }
        }
      }
    }

  BackHandler { onCancelChanges() }

  Scaffold(
    containerColor = ObsidianBg,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    bottomBar = {
      // Liquid Glass 5-Tab Bottom Bar
      Surface(
        color = ObsidianSurface.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
      ) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .windowInsetsPadding(WindowInsets.navigationBars)
              .padding(horizontal = 10.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceAround,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          CustomizerTab.entries.forEach { tab ->
            val selected = tab == activeTab
            val icon = tabIcon(tab)
            Column(
              modifier =
                Modifier.clip(RoundedCornerShape(14.dp))
                  .clickable { onSelectTab(tab) }
                  .padding(horizontal = 10.dp, vertical = 6.dp)
                  .testTag("customizer_tab_${tab.name.lowercase()}"),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              if (selected) {
                LiquidGlassSurface(cornerRadius = 12.dp, fillAlpha = 0.45f, fillColor = HyperBlue) {
                  Icon(
                    imageVector = icon,
                    contentDescription = tab.navLabel,
                    tint = AquoraCyan,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp).size(20.dp),
                  )
                }
              } else {
                Icon(
                  imageVector = icon,
                  contentDescription = tab.navLabel,
                  tint = TextMuted,
                  modifier = Modifier.padding(vertical = 4.dp).size(20.dp),
                )
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = tab.navLabel,
                color = if (selected) TextPrimary else TextMuted,
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
              )
            }
          }
        }
      }
    },
  ) { innerPadding ->
    Column(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .windowInsetsPadding(WindowInsets.statusBars)
          .padding(horizontal = 14.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Top Header (< Title ✓)
      Row(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        IconButton(
          onClick = onCancelChanges,
          modifier =
            Modifier.size(40.dp)
              .clip(CircleShape)
              .background(Color(0xFF1F2430))
              .minimumInteractiveComponentSize()
              .testTag("customizer_back_button"),
        ) {
          Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Batal", tint = TextPrimary)
        }

        Text(
          text = activeTab.title,
          color = TextPrimary,
          fontSize = 18.sp,
          fontWeight = FontWeight.SemiBold,
        )

        IconButton(
          onClick = onCommitChanges,
          modifier =
            Modifier.size(40.dp)
              .clip(CircleShape)
              .background(HyperBlue)
              .minimumInteractiveComponentSize()
              .testTag("customizer_apply_button"),
        ) {
          Icon(Icons.Rounded.Check, contentDescription = "Terapkan", tint = Color.White)
        }
      }

      // Live Real-Time Lock Screen Preview Card
      LiveLockScreenMiniPreview(
        config = draft,
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(vertical = 8.dp),
      )

      // Scrollable Active Tab Controls
      Column(
        modifier =
          Modifier.weight(1f)
            .fillMaxWidth()
            .widthIn(max = 600.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 12.dp),
      ) {
        AnimatedContent(targetState = activeTab, label = "customizer_tab_content") { tab ->
          when (tab) {
            CustomizerTab.WALLPAPER ->
              WallpaperSettingsTabContent(
                config = draft,
                onUpdate = onUpdateDraft,
                onLaunchPhotoPicker = {
                  pickerTargetSlot = 0
                  photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
              )
            CustomizerTab.TIME -> TimeSettingsTabContent(config = draft, onUpdate = onUpdateDraft)
            CustomizerTab.DATE -> DateSettingsTabContent(config = draft, onUpdate = onUpdateDraft)
            CustomizerTab.WIDGET ->
              WidgetSettingsTabContent(
                config = draft,
                onUpdate = onUpdateDraft,
                onToggleWidget = onToggleWidget,
                onPickWidgetImage = { slot ->
                  pickerTargetSlot = slot
                  photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
              )
            CustomizerTab.MORE -> MoreSettingsTabContent(config = draft, onUpdate = onUpdateDraft)
          }
        }
      }
    }
  }
}

@Composable
private fun LiveLockScreenMiniPreview(
  config: AquoraThemeConfig,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .height(176.dp)
        .clip(RoundedCornerShape(24.dp))
        .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(24.dp)),
  ) {
    WallpaperLayer(
      wallpaper = config.activeWallpaper,
      customUriString = config.customWallpaperUri,
      blurEnabled = config.wallpaperBlur,
      darkeningEnabled = config.wallpaperDarkening,
      darkOverlayLevel = config.darkOverlayLevel,
    )

    Column(
      modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      LockClockAndDateBlock(config = config, compactScale = 0.44f)

      if (config.widgetPosition == WidgetPosition.TOP) {
        PreviewStatusPillRow(config)
      }

      // Live Notification Opacity Preview Strip
      val notifFill = if (config.notificationBgDark) Color(0xFF0E131E) else Color.White
      val notifText = if (config.notificationTextLight) Color.White else Color.Black
      val notifAlpha = (config.notificationBgOpacity / 100f).coerceIn(0.14f, 0.88f)
      LiquidGlassSurface(
        modifier = Modifier.fillMaxWidth(0.9f),
        cornerRadius = 14.dp,
        fillAlpha = notifAlpha + 0.15f,
        fillColor = notifFill,
        prismaticRim = false,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 7.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text("Rekam Layar • Pratinjau Langsung", color = notifText, fontSize = 11.sp, fontWeight = FontWeight.Medium)
          Text("20.20", color = notifText.copy(alpha = 0.7f), fontSize = 10.sp)
        }
      }

      if (config.widgetPosition == WidgetPosition.BOTTOM) {
        PreviewStatusPillRow(config)
      }
    }
  }
}

@Composable
private fun PreviewStatusPillRow(config: AquoraThemeConfig) {
  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    config.selectedWidgetIds.take(2).forEach { id ->
      LiquidGlassSurface(cornerRadius = 10.dp, fillAlpha = 0.34f, prismaticRim = false) {
        Text(
          text =
            when {
              id.contains("battery") -> "86% Battery"
              id.contains("weather") -> "29° Berawan"
              id.contains("rain") -> "24/10 Hujan"
              else -> id.replace("_", " ")
            },
          color = Color.White,
          fontSize = 10.sp,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        )
      }
    }
  }
}

private fun tabIcon(tab: CustomizerTab): ImageVector =
  when (tab) {
    CustomizerTab.WALLPAPER -> Icons.Rounded.Wallpaper
    CustomizerTab.TIME -> Icons.Rounded.Schedule
    CustomizerTab.DATE -> Icons.Rounded.CalendarMonth
    CustomizerTab.WIDGET -> Icons.Rounded.Widgets
    CustomizerTab.MORE -> Icons.Rounded.Tune
  }
