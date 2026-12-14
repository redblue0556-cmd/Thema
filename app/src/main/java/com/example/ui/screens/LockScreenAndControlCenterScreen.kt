package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AirplanemodeActive
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Bluetooth
import androidx.compose.material.icons.rounded.Brightness6
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.FiberManualRecord
import androidx.compose.material.icons.rounded.FlashlightOff
import androidx.compose.material.icons.rounded.FlashlightOn
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Nfc
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SignalCellularAlt
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Speaker
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WbCloudy
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material.icons.rounded.WifiTethering
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AquoraThemeConfig
import com.example.model.ControlCenterPopup
import com.example.model.ControlCenterState
import com.example.model.CustomizerTab
import com.example.model.LockNotification
import com.example.model.LockWidgetCatalog
import com.example.model.MusicStyleMode
import com.example.model.WidgetPosition
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.WallpaperLayer
import com.example.ui.theme.AquoraAmber
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.AquoraEmerald
import com.example.ui.theme.HyperBlue
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AquoraUiState
import kotlin.math.roundToInt

@Composable
fun LockScreenAndControlCenterScreen(
  uiState: AquoraUiState,
  onBackToThemeStore: () -> Unit,
  onOpenHomeScreen: () -> Unit,
  onOpenCustomizer: (CustomizerTab) -> Unit,
  onSetControlCenterOpen: (Boolean) -> Unit,
  onSetControlCenterPopup: (ControlCenterPopup) -> Unit,
  onToggleWifi: () -> Unit,
  onToggleMobileData: () -> Unit,
  onToggleBluetooth: () -> Unit,
  onToggleFlashlight: () -> Unit,
  onSetBrightness: (Float) -> Unit,
  onSetVolume: (Float) -> Unit,
  onSetRingerVolume: (Float) -> Unit,
  onSetAlarmVolume: (Float) -> Unit,
  onToggleAutoBrightness: () -> Unit,
  onToggleDarkModeTile: () -> Unit,
  onToggleReadingMode: () -> Unit,
  onToggleRingerTimer: () -> Unit,
  onToggleDndTimer: () -> Unit,
  onTogglePlayPause: () -> Unit,
  onSeekTrack: (Float) -> Unit,
  onSkipTrack: (Int) -> Unit,
  onToggleQuickTile: (String) -> Unit,
  onDismissNotification: (String) -> Unit,
  onRestoreNotifications: () -> Unit,
  onShowToast: (String) -> Unit,
) {
  val cc = uiState.controlCenter
  val config = uiState.config
  var showCameraIsland by remember { mutableStateOf(false) }

  BackHandler {
    when {
      cc.activePopup != ControlCenterPopup.NONE -> onSetControlCenterPopup(ControlCenterPopup.NONE)
      cc.isOpen -> onSetControlCenterOpen(false)
      else -> onBackToThemeStore()
    }
  }

  Box(
    modifier =
      Modifier.fillMaxSize()
        .pointerInput(cc.isOpen) {
          detectVerticalDragGestures { _, dragAmount ->
            if (!cc.isOpen && dragAmount > 26f) {
              onSetControlCenterOpen(true)
            } else if (cc.isOpen && dragAmount < -28f && cc.activePopup == ControlCenterPopup.NONE) {
              onSetControlCenterOpen(false)
            }
          }
        }
  ) {
    // Live Wallpaper Backdrop (automatically skips expensive GPU blur in Battery Saver mode)
    val batterySaverOn = cc.quickActionStates["battery_saver"] == true
    WallpaperLayer(
      wallpaper = config.activeWallpaper,
      customUriString = config.customWallpaperUri,
      blurEnabled = !batterySaverOn && (config.wallpaperBlur || cc.isOpen),
      darkeningEnabled = config.wallpaperDarkening,
      darkOverlayLevel = config.darkOverlayLevel,
    )

    // Flashlight Ambient Beam Glow
    if (cc.flashlightOn) {
      Box(
        modifier =
          Modifier.fillMaxSize()
            .background(
              Brush.radialGradient(
                colors = listOf(Color(0x55FFFBEB), Color.Transparent),
                center = Offset(300f, 1800f),
                radius = 900f,
              )
            )
      )
    }

    // Lock Screen Main Content
    Column(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Status Bar & Simulator Quick Bar
      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          LiquidGlassSurface(
            cornerRadius = 14.dp,
            fillAlpha = 0.34f,
            prismaticRim = false,
            onClick = onBackToThemeStore,
            modifier = Modifier.testTag("lock_back_store_chip"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali ke Toko Tema", tint = Color.White, modifier = Modifier.size(13.dp))
              Text("XL", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
          }
          if (showCameraIsland) {
            LiquidGlassSurface(cornerRadius = 18.dp, fillAlpha = 0.85f, fillColor = Color.Black) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = AquoraCyan, modifier = Modifier.size(13.dp))
                Text("Kamera Aktif", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Medium)
              }
            }
          }
        }

        // Right Status + Control Center Trigger Pill
        LiquidGlassSurface(
          cornerRadius = 16.dp,
          fillAlpha = 0.36f,
          onClick = { onSetControlCenterOpen(true) },
          modifier = Modifier.testTag("open_control_center_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text("2.34 KB/s", color = Color.White.copy(alpha = 0.9f), fontSize = 10.sp)
            if (cc.wifiConnected) {
              Icon(Icons.Rounded.Wifi, contentDescription = "WiFi", tint = Color.White, modifier = Modifier.size(13.dp))
            }
            Icon(Icons.Rounded.SignalCellularAlt, contentDescription = "Signal", tint = Color.White, modifier = Modifier.size(13.dp))
            Text("86%", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Buka Pusat Kontrol", tint = AquoraCyan, modifier = Modifier.size(14.dp))
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Clock & Date Header
      LockClockAndDateBlock(config = config)

      Spacer(modifier = Modifier.height(10.dp))

      // Scrollable Middle Area (Widgets, Media Player, Notifications)
      Column(
        modifier =
          Modifier.weight(1f)
            .fillMaxWidth()
            .widthIn(max = 540.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        if (config.widgetPosition == WidgetPosition.TOP) {
          LockWidgetsGrid(config = config)
        }

        // Frosted Glass Media Player Widget
        LockMediaPlayerCard(
          cc = cc,
          isFullStyle = config.fullScreenMusicStyle == MusicStyleMode.PERSONALIZED,
          clarity = config.glassClarity / 100f,
          prismaticRim = config.prismaticRefraction,
          onTogglePlayPause = onTogglePlayPause,
          onSeekTrack = onSeekTrack,
          onSkipTrack = onSkipTrack,
          onOpenOutputPopup = {
            onSetControlCenterOpen(true)
            onSetControlCenterPopup(ControlCenterPopup.MEDIA)
          },
        )

        // Notifications List
        if (uiState.notifications.isNotEmpty()) {
          if (config.autoStackNotifications && uiState.notifications.size > 1) {
            val first = uiState.notifications.first()
            NotificationGlassCard(
              notification = first,
              extraStackCount = uiState.notifications.size - 1,
              bgDark = config.notificationBgDark,
              textLight = config.notificationTextLight,
              bgOpacity = config.notificationBgOpacity,
              clarity = config.glassClarity / 100f,
              prismaticRim = config.prismaticRefraction,
              onTap = { onShowToast("${first.title}: ${first.body}") },
              onDismiss = { onDismissNotification(first.id) },
            )
          } else {
            uiState.notifications.forEach { notif ->
              NotificationGlassCard(
                notification = notif,
                extraStackCount = 0,
                bgDark = config.notificationBgDark,
                textLight = config.notificationTextLight,
                bgOpacity = config.notificationBgOpacity,
                clarity = config.glassClarity / 100f,
                prismaticRim = config.prismaticRefraction,
                onTap = { onShowToast("${notif.title}: ${notif.body}") },
                onDismiss = { onDismissNotification(notif.id) },
              )
            }
          }
        } else {
          LiquidGlassSurface(
            cornerRadius = 16.dp,
            fillAlpha = 0.25f,
            onClick = onRestoreNotifications,
            modifier = Modifier.align(Alignment.CenterHorizontally),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(Icons.Rounded.Refresh, contentDescription = null, tint = AquoraCyan, modifier = Modifier.size(14.dp))
              Text("Pulihkan Notifikasi", color = Color.White, fontSize = 12.sp)
            }
          }
        }

        if (config.widgetPosition == WidgetPosition.BOTTOM) {
          LockWidgetsGrid(config = config)
        }
      }

      // Bottom Shortcuts Row (Flashlight, Customizer + Home Screen, Camera)
      val btnFillAlpha = (config.bottomButtonBgOpacity / 100f).coerceIn(0.10f, 0.75f)
      val btnTint = if (config.bottomButtonIconLight) Color.White else Color.Black
      val btnBg = if (config.bottomButtonBgDark) Color(0xFF0E131F) else Color.White

      Row(
        modifier = Modifier.fillMaxWidth().widthIn(max = 540.dp).padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        LiquidGlassSurface(
          modifier = Modifier.size(48.dp).testTag("lock_flashlight_button"),
          cornerRadius = 24.dp,
          fillAlpha = if (cc.flashlightOn) 0.85f else btnFillAlpha,
          fillColor = if (cc.flashlightOn) HyperBlue else btnBg,
          onClick = onToggleFlashlight,
        ) {
          Icon(
            imageVector = if (cc.flashlightOn) Icons.Rounded.FlashlightOn else Icons.Rounded.FlashlightOff,
            contentDescription = "Senter",
            tint = btnTint,
            modifier = Modifier.align(Alignment.Center).size(22.dp),
          )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
          LiquidGlassSurface(
            cornerRadius = 22.dp,
            fillAlpha = 0.36f,
            onClick = { onOpenCustomizer(CustomizerTab.TIME) },
            modifier = Modifier.testTag("lock_customize_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(Icons.Rounded.Tune, contentDescription = "Customize", tint = AquoraCyan, modifier = Modifier.size(16.dp))
              Text("Custom", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
          }

          LiquidGlassSurface(
            cornerRadius = 22.dp,
            fillAlpha = 0.28f,
            onClick = onOpenHomeScreen,
            modifier = Modifier.testTag("lock_unlock_home_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
              Icon(Icons.Rounded.Home, contentDescription = "Layar Utama", tint = Color.White, modifier = Modifier.size(15.dp))
              Text("Beranda", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
          }
        }

        LiquidGlassSurface(
          modifier = Modifier.size(48.dp).testTag("lock_camera_button"),
          cornerRadius = 24.dp,
          fillAlpha = btnFillAlpha,
          fillColor = btnBg,
          onClick = {
            if (config.collapseIslandOnCamera) {
              showCameraIsland = !showCameraIsland
            } else {
              onShowToast("Kamera Layar Kunci")
            }
          },
        ) {
          Icon(
            imageVector = Icons.Rounded.CameraAlt,
            contentDescription = "Kamera",
            tint = btnTint,
            modifier = Modifier.align(Alignment.Center).size(21.dp),
          )
        }
      }
    }

    // Brightness & Reading Mode Display Filter Overlay
    val dimAlpha = ((1f - cc.brightness) * 0.65f).coerceIn(0f, 0.62f)
    if (dimAlpha > 0.01f) {
      Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = dimAlpha)))
    }
    if (cc.readingMode) {
      Box(modifier = Modifier.fillMaxSize().background(Color(0x28F59E0B)))
    }

    // Glass Control Center Overlay
    AnimatedVisibility(
      visible = cc.isOpen,
      enter = fadeIn() + slideInVertically(initialOffsetY = { -it / 2 }, animationSpec = spring(dampingRatio = 0.85f)),
      exit = fadeOut() + slideOutVertically(targetOffsetY = { -it / 2 }),
    ) {
      GlassControlCenterOverlay(
        cc = cc,
        onClose = { onSetControlCenterOpen(false) },
        onSetPopup = onSetControlCenterPopup,
        onToggleWifi = onToggleWifi,
        onToggleMobileData = onToggleMobileData,
        onToggleBluetooth = onToggleBluetooth,
        onToggleFlashlight = onToggleFlashlight,
        onSetBrightness = onSetBrightness,
        onSetVolume = onSetVolume,
        onSetRingerVolume = onSetRingerVolume,
        onSetAlarmVolume = onSetAlarmVolume,
        onToggleAutoBrightness = onToggleAutoBrightness,
        onToggleDarkModeTile = onToggleDarkModeTile,
        onToggleReadingMode = onToggleReadingMode,
        onToggleRingerTimer = onToggleRingerTimer,
        onToggleDndTimer = onToggleDndTimer,
        onTogglePlayPause = onTogglePlayPause,
        onSeekTrack = onSeekTrack,
        onSkipTrack = onSkipTrack,
        onToggleQuickTile = onToggleQuickTile,
        onShowToast = onShowToast,
      )
    }
  }
}

@Composable
fun LockClockAndDateBlock(
  config: AquoraThemeConfig,
  compactScale: Float = 1f,
) {
  val style = config.activeClockStyle
  val heightFactor = (config.overallTimeHeight / 693f).coerceIn(0.65f, 1.35f)
  val clockFontSize = (108f * heightFactor * compactScale).sp
  val dateText = config.activeDateFormat.shortHeader

  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    if (config.showTimeDateSameLine) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ClockDigitsText("20:20", clockFontSize * 0.68f, config)
        Text(
          text = dateText,
          color = config.dateColor,
          fontSize = (13f * compactScale).sp,
          fontWeight = FontWeight.Medium,
        )
      }
    } else {
      Text(
        text = dateText,
        color = config.dateColor,
        fontSize = (15f * compactScale).sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.3.sp,
      )
      Spacer(modifier = Modifier.height((2 * compactScale).dp))
      ClockDigitsText("20:20", clockFontSize, config)
    }
  }
}

@Composable
private fun ClockDigitsText(
  text: String,
  fontSize: androidx.compose.ui.unit.TextUnit,
  config: AquoraThemeConfig,
) {
  val style = config.activeClockStyle
  val textStyle =
    if (style.isOutlined) {
      TextStyle(
        fontFamily = style.fontFamily,
        fontSize = fontSize,
        color = config.timeColor,
        drawStyle = Stroke(width = 5f, join = StrokeJoin.Round),
        letterSpacing = if (style.isCondensed) (-2).sp else 0.sp,
      )
    } else {
      TextStyle(
        fontFamily = style.fontFamily,
        fontSize = fontSize,
        fontWeight = if (config.superTimeStyle) FontWeight.Bold else FontWeight.Normal,
        color = config.timeColor,
        letterSpacing = if (style.isCondensed) (-2).sp else 0.sp,
        shadow =
          androidx.compose.ui.graphics.Shadow(
            color = Color.Black.copy(alpha = 0.35f),
            offset = Offset(0f, 4f),
            blurRadius = 12f,
          ),
      )
    }

  Text(
    text = text,
    style = textStyle,
    lineHeight = fontSize,
    maxLines = 1,
  )
}

@Composable
private fun LockMediaPlayerCard(
  cc: ControlCenterState,
  isFullStyle: Boolean,
  clarity: Float,
  prismaticRim: Boolean,
  onTogglePlayPause: () -> Unit,
  onSeekTrack: (Float) -> Unit,
  onSkipTrack: (Int) -> Unit,
  onOpenOutputPopup: () -> Unit,
) {
  val progress = (cc.trackElapsedSec.toFloat() / cc.trackDurationSec.toFloat()).coerceIn(0f, 1f)
  LiquidGlassSurface(
    modifier = Modifier.fillMaxWidth().testTag("lock_media_card"),
    cornerRadius = 24.dp,
    fillAlpha = if (isFullStyle) 0.36f else 0.24f,
    fillColor = Color(0xFF151924),
    prismaticRim = prismaticRim,
    clarity = clarity,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_album_bleachers),
          contentDescription = "Bleachers Album Art",
          modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)),
          contentScale = ContentScale.Crop,
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "Merry Christmas, Please Don't Call",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "Bleachers",
            color = Color.White.copy(alpha = 0.72f),
            fontSize = 12.sp,
          )
        }
        LiquidGlassSurface(
          cornerRadius = 12.dp,
          fillAlpha = 0.25f,
          prismaticRim = false,
          onClick = onOpenOutputPopup,
        ) {
          Icon(
            imageVector = Icons.Rounded.Headphones,
            contentDescription = "Perangkat Audio",
            tint = AquoraCyan,
            modifier = Modifier.padding(8.dp).size(16.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(formatSeconds(cc.trackElapsedSec), color = Color.White.copy(alpha = 0.75f), fontSize = 11.sp)
        Slider(
          value = progress,
          onValueChange = onSeekTrack,
          modifier = Modifier.weight(1f).height(24.dp),
          colors =
            SliderDefaults.colors(
              thumbColor = Color.White,
              activeTrackColor = Color.White,
              inactiveTrackColor = Color.White.copy(alpha = 0.24f),
            ),
        )
        Text(formatSeconds(cc.trackDurationSec), color = Color.White.copy(alpha = 0.75f), fontSize = 11.sp)
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(onClick = { onSkipTrack(-15) }, modifier = Modifier.minimumInteractiveComponentSize()) {
          Icon(Icons.Rounded.SkipPrevious, contentDescription = "Sebelumnya", tint = Color.White, modifier = Modifier.size(28.dp))
        }
        IconButton(
          onClick = onTogglePlayPause,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("lock_media_play_pause"),
        ) {
          Icon(
            imageVector = if (cc.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
            contentDescription = if (cc.isPlaying) "Jeda" else "Putar",
            tint = Color.White,
            modifier = Modifier.size(34.dp),
          )
        }
        IconButton(onClick = { onSkipTrack(15) }, modifier = Modifier.minimumInteractiveComponentSize()) {
          Icon(Icons.Rounded.SkipNext, contentDescription = "Berikutnya", tint = Color.White, modifier = Modifier.size(28.dp))
        }
      }
    }
  }
}

@Composable
private fun NotificationGlassCard(
  notification: LockNotification,
  extraStackCount: Int,
  bgDark: Boolean,
  textLight: Boolean,
  bgOpacity: Int,
  clarity: Float,
  prismaticRim: Boolean,
  onTap: () -> Unit,
  onDismiss: () -> Unit,
) {
  val fillColor = if (bgDark) Color(0xFF10141F) else Color(0xFFF3F4F6)
  val titleColor = if (textLight) Color.White else Color(0xFF0F172A)
  val bodyColor = if (textLight) Color.White.copy(alpha = 0.78f) else Color(0xFF334155)
  val alpha = (bgOpacity / 100f).coerceIn(0.10f, 0.85f)

  LiquidGlassSurface(
    modifier = Modifier.fillMaxWidth(),
    cornerRadius = 20.dp,
    fillAlpha = alpha + 0.10f,
    fillColor = fillColor,
    prismaticRim = prismaticRim,
    clarity = clarity,
    onClick = onTap,
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier.size(36.dp)
            .clip(CircleShape)
            .background(if (notification.isRecording) Color(0xFFEF4444).copy(alpha = 0.25f) else HyperBlue.copy(alpha = 0.25f)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = if (notification.isRecording) Icons.Rounded.FiberManualRecord else Icons.Rounded.NotificationsActive,
          contentDescription = null,
          tint = if (notification.isRecording) Color(0xFFF87171) else AquoraCyan,
          modifier = Modifier.size(18.dp),
        )
      }
      Spacer(modifier = Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(notification.title, color = titleColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
          Text(
            text = if (extraStackCount > 0) "${notification.time} • +$extraStackCount" else notification.time,
            color = bodyColor,
            fontSize = 11.sp,
          )
        }
        Text(notification.body, color = bodyColor, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
      }
      IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
        Icon(Icons.Rounded.Close, contentDescription = "Tutup notifikasi", tint = bodyColor, modifier = Modifier.size(16.dp))
      }
    }
  }
}

@Composable
fun LockWidgetsGrid(config: AquoraThemeConfig) {
  val specs =
    config.selectedWidgetIds.mapNotNull { id ->
      LockWidgetCatalog.firstOrNull { it.id == id }
    }
  if (specs.isEmpty()) return

  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    specs.take(2).forEach { spec ->
      LiquidGlassSurface(
        modifier = Modifier.weight(1f),
        cornerRadius = 18.dp,
        fillAlpha = 0.24f,
        prismaticRim = config.prismaticRefraction,
        clarity = config.glassClarity / 100f,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          if (spec.id == "custom_img_1" && !config.customWidgetImageUri1.isNullOrBlank()) {
            AsyncImage(
              model = Uri.parse(config.customWidgetImageUri1),
              contentDescription = spec.title,
              modifier = Modifier.size(28.dp).clip(RoundedCornerShape(8.dp)),
              contentScale = ContentScale.Crop,
            )
          } else if (spec.id == "custom_img_2" && !config.customWidgetImageUri2.isNullOrBlank()) {
            AsyncImage(
              model = Uri.parse(config.customWidgetImageUri2),
              contentDescription = spec.title,
              modifier = Modifier.size(28.dp).clip(RoundedCornerShape(8.dp)),
              contentScale = ContentScale.Crop,
            )
          } else {
            Icon(
              imageVector =
                when {
                  spec.id.contains("battery") -> Icons.Rounded.BatteryChargingFull
                  spec.id.contains("weather") || spec.id.contains("rain") -> Icons.Rounded.WbCloudy
                  spec.id.contains("alarm") -> Icons.Rounded.Alarm
                  else -> Icons.Rounded.AutoAwesome
                },
              contentDescription = null,
              tint = if (spec.id.contains("battery")) AquoraEmerald else AquoraAmber,
              modifier = Modifier.size(20.dp),
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(spec.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(spec.subtitle, color = Color.White.copy(alpha = 0.78f), fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
          }
        }
      }
    }
  }
}

@Composable
private fun GlassControlCenterOverlay(
  cc: ControlCenterState,
  onClose: () -> Unit,
  onSetPopup: (ControlCenterPopup) -> Unit,
  onToggleWifi: () -> Unit,
  onToggleMobileData: () -> Unit,
  onToggleBluetooth: () -> Unit,
  onToggleFlashlight: () -> Unit,
  onSetBrightness: (Float) -> Unit,
  onSetVolume: (Float) -> Unit,
  onSetRingerVolume: (Float) -> Unit,
  onSetAlarmVolume: (Float) -> Unit,
  onToggleAutoBrightness: () -> Unit,
  onToggleDarkModeTile: () -> Unit,
  onToggleReadingMode: () -> Unit,
  onToggleRingerTimer: () -> Unit,
  onToggleDndTimer: () -> Unit,
  onTogglePlayPause: () -> Unit,
  onSeekTrack: (Float) -> Unit,
  onSkipTrack: (Int) -> Unit,
  onToggleQuickTile: (String) -> Unit,
  onShowToast: (String) -> Unit,
) {
  Box(
    modifier =
      Modifier.fillMaxSize()
        .background(Color(0x3D0A101E))
        .clickable(
          interactionSource = remember { MutableInteractionSource() },
          indication = null,
          onClick = {
            if (cc.activePopup != ControlCenterPopup.NONE) {
              onSetPopup(ControlCenterPopup.NONE)
            } else {
              onClose()
            }
          },
        ),
  ) {
    Column(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 18.dp, vertical = 10.dp)
          .widthIn(max = 520.dp)
          .align(Alignment.TopCenter)
          .verticalScroll(rememberScrollState()),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Header Row
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Jum, 23 Okt", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("XL", color = TextSecondary, fontSize = 12.sp)
          Text("2.34 KB/s", color = TextSecondary, fontSize = 11.sp)
          Icon(Icons.Rounded.Wifi, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
          Text("86%", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
      }

      // 4 Large Pill Quick Toggles
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ControlCenterPillToggle(
          modifier = Modifier.weight(1f).testTag("cc_wifi_toggle"),
          icon = Icons.Rounded.Wifi,
          title = "Wi-Fi",
          subtitle = if (cc.wifiConnected) "Terhubung" else "Mati",
          active = cc.wifiConnected,
          activeColor = HyperBlue,
          onClick = onToggleWifi,
        )
        ControlCenterPillToggle(
          modifier = Modifier.weight(1f).testTag("cc_data_toggle"),
          icon = Icons.Rounded.SwapVert,
          title = "Data seluler",
          subtitle = if (cc.mobileDataOn) "Aktif" else "Mati",
          active = cc.mobileDataOn,
          activeColor = AquoraEmerald,
          onClick = onToggleMobileData,
        )
      }
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ControlCenterPillToggle(
          modifier = Modifier.weight(1f).testTag("cc_bluetooth_toggle"),
          icon = Icons.Rounded.Bluetooth,
          title = "Bluetooth",
          subtitle = if (cc.bluetoothOn) "Aktif" else "Mati",
          active = cc.bluetoothOn,
          activeColor = HyperBlue,
          onClick = onToggleBluetooth,
        )
        ControlCenterPillToggle(
          modifier = Modifier.weight(1f).testTag("cc_flashlight_toggle"),
          icon = Icons.Rounded.FlashlightOn,
          title = "Senter",
          subtitle = if (cc.flashlightOn) "Menyala" else "Mati",
          active = cc.flashlightOn,
          activeColor = AquoraAmber,
          onClick = onToggleFlashlight,
        )
      }

      // Middle Section: Media Card (Left) + Brightness & Volume Vertical Pill Sliders (Right)
      Row(
        modifier = Modifier.fillMaxWidth().height(172.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        // 2x2 Media Card
        LiquidGlassSurface(
          modifier = Modifier.weight(1.1f).fillMaxHeight().testTag("cc_media_card"),
          cornerRadius = 26.dp,
          fillAlpha = 0.34f,
          onClick = { onSetPopup(ControlCenterPopup.MEDIA) },
        ) {
          Column(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              Image(
                painter = painterResource(id = R.drawable.img_album_bleachers),
                contentDescription = "Bleachers",
                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop,
              )
              Column {
                Text(
                  text = "Merry Christmas...",
                  color = Color.White,
                  fontSize = 13.sp,
                  fontWeight = FontWeight.SemiBold,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text("Bleachers", color = TextSecondary, fontSize = 11.sp)
              }
            }
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              IconButton(onClick = { onSkipTrack(-15) }, modifier = Modifier.size(38.dp)) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Prev", tint = Color.White)
              }
              IconButton(onClick = onTogglePlayPause, modifier = Modifier.size(42.dp)) {
                Icon(
                  imageVector = if (cc.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                  contentDescription = "Play/Pause",
                  tint = Color.White,
                  modifier = Modifier.size(28.dp),
                )
              }
              IconButton(onClick = { onSkipTrack(15) }, modifier = Modifier.size(38.dp)) {
                Icon(Icons.Rounded.SkipNext, contentDescription = "Next", tint = Color.White)
              }
            }
          }
        }

        // Brightness Vertical Pill Slider
        VerticalGlassPillSlider(
          modifier = Modifier.weight(0.45f).fillMaxHeight().testTag("cc_brightness_pill"),
          value = cc.brightness,
          icon = Icons.Rounded.Brightness6,
          iconTint = Color(0xFFFACC15),
          contentDescription = "Kecerahan",
          onValueChange = onSetBrightness,
          onTapExpand = { onSetPopup(ControlCenterPopup.BRIGHTNESS) },
        )

        // Volume Vertical Pill Slider
        VerticalGlassPillSlider(
          modifier = Modifier.weight(0.45f).fillMaxHeight().testTag("cc_volume_pill"),
          value = cc.volume,
          icon = Icons.AutoMirrored.Rounded.VolumeUp,
          iconTint = AquoraCyan,
          contentDescription = "Volume",
          onValueChange = onSetVolume,
          onTapExpand = { onSetPopup(ControlCenterPopup.VOLUME) },
        )
      }

      // Grid of Circular Quick Action Icons (4 columns x 4 rows)
      val tiles =
        listOf(
          Triple("home", Icons.Rounded.Home, "Rumah"),
          Triple("airplane", Icons.Rounded.AirplanemodeActive, "Pesawat"),
          Triple("silent", Icons.Rounded.NotificationsOff, "Senyap"),
          Triple("hotspot", Icons.Rounded.WifiTethering, "Hotspot"),
          Triple("battery_saver", Icons.Rounded.BatteryChargingFull, "Hemat"),
          Triple("lock_screen", Icons.Rounded.Lock, "Kunci"),
          Triple("sync", Icons.Rounded.Sync, "Sinkron"),
          Triple("qr_scan", Icons.Rounded.QrCodeScanner, "Pindai"),
          Triple("dark_tile", Icons.Rounded.Contrast, "Gelap"),
          Triple("location", Icons.Rounded.LocationOn, "Lokasi"),
          Triple("screen_record", Icons.Rounded.FiberManualRecord, "Rekam"),
          Triple("nfc", Icons.Rounded.Nfc, "NFC"),
          Triple("bedtime", Icons.Rounded.Bedtime, "Tidur"),
          Triple("camera_quick", Icons.Rounded.CameraAlt, "Kamera"),
        )

      tiles.chunked(4).forEach { row ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          row.forEach { (id, icon, label) ->
            val active = cc.quickActionStates[id] ?: false
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              LiquidGlassSurface(
                modifier = Modifier.size(58.dp).testTag("cc_tile_$id"),
                cornerRadius = 29.dp,
                fillAlpha = if (active) 0.85f else 0.28f,
                fillColor = if (active) HyperBlue else Color(0xFF151924),
                onClick = {
                  onToggleQuickTile(id)
                  onShowToast("$label ${if (!active) "Aktif" else "Nonaktif"}")
                },
              ) {
                Icon(
                  imageVector = icon,
                  contentDescription = label,
                  tint = Color.White,
                  modifier = Modifier.align(Alignment.Center).size(24.dp),
                )
              }
            }
          }
          repeat(4 - row.size) {
            Spacer(modifier = Modifier.size(58.dp))
          }
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Bottom "Ubah" & Close Bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        LiquidGlassSurface(
          cornerRadius = 20.dp,
          fillAlpha = 0.34f,
          onClick = { onShowToast("Mode Ubah Pusat Kontrol siap") },
          modifier = Modifier.testTag("cc_edit_button"),
        ) {
          Text(
            text = "Ubah",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        LiquidGlassSurface(
          cornerRadius = 20.dp,
          fillAlpha = 0.28f,
          onClick = onClose,
          modifier = Modifier.testTag("cc_close_button"),
        ) {
          Text(
            text = "Tutup",
            color = AquoraCyan,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
          )
        }
      }
    }

    // Expanded Popups (Brightness / Volume / Media)
    if (cc.activePopup != ControlCenterPopup.NONE) {
      Box(
        modifier =
          Modifier.fillMaxSize()
            .background(Color.Black.copy(alpha = 0.55f))
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              onClick = { onSetPopup(ControlCenterPopup.NONE) },
            ),
        contentAlignment = Alignment.Center,
      ) {
        LiquidGlassSurface(
          modifier =
            Modifier.fillMaxWidth(0.88f)
              .widthIn(max = 400.dp)
              .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {},
              ),
          cornerRadius = 28.dp,
          fillAlpha = 0.65f,
          fillColor = Color(0xFF141925),
        ) {
          when (cc.activePopup) {
            ControlCenterPopup.BRIGHTNESS -> {
              Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp),
              ) {
                Box(modifier = Modifier.size(width = 76.dp, height = 160.dp)) {
                  VerticalGlassPillSlider(
                    modifier = Modifier.fillMaxSize(),
                    value = cc.brightness,
                    icon = Icons.Rounded.Brightness6,
                    iconTint = Color(0xFFFACC15),
                    contentDescription = "Kecerahan Layar",
                    onValueChange = onSetBrightness,
                    onTapExpand = {},
                  )
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                  PopupIconToggle("Kecerahan\notomatis", Icons.Rounded.Brightness6, cc.autoBrightness, onToggleAutoBrightness)
                  PopupIconToggle("Mode Gelap", Icons.Rounded.DarkMode, cc.darkMode, onToggleDarkModeTile)
                  PopupIconToggle("Mode Baca", Icons.Rounded.MenuBook, cc.readingMode, onToggleReadingMode)
                }
              }
            }
            ControlCenterPopup.VOLUME -> {
              Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth().height(150.dp),
                  horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                  Box(modifier = Modifier.size(width = 68.dp, height = 150.dp)) {
                    VerticalGlassPillSlider(Modifier.fillMaxSize(), cc.volume, Icons.AutoMirrored.Rounded.VolumeUp, AquoraCyan, "Media", onSetVolume) {}
                  }
                  Box(modifier = Modifier.size(width = 68.dp, height = 150.dp)) {
                    VerticalGlassPillSlider(Modifier.fillMaxSize(), cc.ringerVolume, Icons.Rounded.NotificationsActive, Color.White, "Dering", onSetRingerVolume) {}
                  }
                  Box(modifier = Modifier.size(width = 68.dp, height = 150.dp)) {
                    VerticalGlassPillSlider(Modifier.fillMaxSize(), cc.alarmVolume, Icons.Rounded.Alarm, AquoraCyan, "Alarm", onSetAlarmVolume) {}
                  }
                }
                PopupTimerRow(
                  icon = Icons.Rounded.NotificationsActive,
                  label = if (cc.ringerTimerSet) "Timer Dering: 30 mnt" else "Geser untuk setel timer",
                  active = cc.ringerTimerSet,
                  onClick = onToggleRingerTimer,
                )
                PopupTimerRow(
                  icon = Icons.Rounded.Bedtime,
                  label = if (cc.dndTimerSet) "Mode Jangan Ganggu: 1 jam" else "Geser untuk setel timer",
                  active = cc.dndTimerSet,
                  onClick = onToggleDndTimer,
                )
              }
            }
            ControlCenterPopup.MEDIA -> {
              val progress = (cc.trackElapsedSec.toFloat() / cc.trackDurationSec.toFloat()).coerceIn(0f, 1f)
              Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                  Image(
                    painter = painterResource(id = R.drawable.img_album_bleachers),
                    contentDescription = "Bleachers",
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)),
                    contentScale = ContentScale.Crop,
                  )
                  Column(modifier = Modifier.weight(1f)) {
                    Text("Merry Christmas, Please Don't Call", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("Bleachers", color = TextSecondary, fontSize = 13.sp)
                  }
                  IconButton(onClick = onTogglePlayPause) {
                    Icon(if (cc.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = "Play/Pause", tint = Color.White, modifier = Modifier.size(30.dp))
                  }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Text(formatSeconds(cc.trackElapsedSec), color = TextSecondary, fontSize = 11.sp)
                  Slider(
                    value = progress,
                    onValueChange = onSeekTrack,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White, inactiveTrackColor = Color.White.copy(alpha = 0.25f)),
                  )
                  Text(formatSeconds(cc.trackDurationSec), color = TextSecondary, fontSize = 11.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                  Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                  Slider(
                    value = cc.volume,
                    onValueChange = onSetVolume,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = AquoraCyan, inactiveTrackColor = Color.White.copy(alpha = 0.25f)),
                  )
                }
                Surface(
                  modifier = Modifier.fillMaxWidth().clickable { onShowToast("Output: Perangkat ini (Speaker)") },
                  shape = RoundedCornerShape(16.dp),
                  color = HyperBlue,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Icon(Icons.Rounded.Speaker, contentDescription = null, tint = Color.White)
                    Text("Perangkat ini", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                  }
                }
              }
            }
            ControlCenterPopup.NONE -> Unit
          }
        }
      }
    }
  }
}

@Composable
private fun ControlCenterPillToggle(
  modifier: Modifier = Modifier,
  icon: ImageVector,
  title: String,
  subtitle: String,
  active: Boolean,
  activeColor: Color,
  onClick: () -> Unit,
) {
  LiquidGlassSurface(
    modifier = modifier.height(68.dp),
    cornerRadius = 24.dp,
    fillAlpha = if (active) 0.86f else 0.30f,
    fillColor = if (active) activeColor else Color(0xFF151A26),
    onClick = onClick,
  ) {
    Row(
      modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Icon(icon, contentDescription = title, tint = Color.White, modifier = Modifier.size(22.dp))
      Column {
        Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
        Text(subtitle, color = Color.White.copy(alpha = 0.78f), fontSize = 12.sp, maxLines = 1)
      }
    }
  }
}

@Composable
private fun VerticalGlassPillSlider(
  modifier: Modifier = Modifier,
  value: Float,
  icon: ImageVector,
  iconTint: Color,
  contentDescription: String,
  onValueChange: (Float) -> Unit,
  onTapExpand: () -> Unit,
) {
  var boxHeightPx by remember { mutableStateOf(1f) }
  val animatedValue by animateFloatAsState(targetValue = value.coerceIn(0f, 1f), label = "pill_slider")

  LiquidGlassSurface(
    modifier =
      modifier
        .onSizeChanged { boxHeightPx = it.height.toFloat().coerceAtLeast(1f) }
        .pointerInput(Unit) {
          detectVerticalDragGestures { change, dragAmount ->
            change.consume()
            val delta = -dragAmount / boxHeightPx
            onValueChange((value + delta).coerceIn(0.05f, 1f))
          }
        }
        .clickable(onClick = onTapExpand),
    cornerRadius = 26.dp,
    fillAlpha = 0.28f,
    fillColor = Color(0xFF151A26),
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .fillMaxHeight(animatedValue)
            .align(Alignment.BottomCenter)
            .background(Color.White.copy(alpha = 0.88f))
      )
      Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        tint = if (animatedValue > 0.24f) iconTint else Color.White,
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp).size(22.dp),
      )
    }
  }
}

@Composable
private fun PopupIconToggle(
  label: String,
  icon: ImageVector,
  active: Boolean,
  onClick: () -> Unit,
) {
  Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
    Box(
      modifier =
        Modifier.size(56.dp)
          .clip(CircleShape)
          .background(if (active) HyperBlue else Color(0xFF282D3B))
          .clickable(onClick = onClick),
      contentAlignment = Alignment.Center,
    ) {
      Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(24.dp))
    }
    Text(label, color = TextPrimary, fontSize = 11.sp, lineHeight = 14.sp)
  }
}

@Composable
private fun PopupTimerRow(
  icon: ImageVector,
  label: String,
  active: Boolean,
  onClick: () -> Unit,
) {
  Surface(
    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick),
    shape = RoundedCornerShape(16.dp),
    color = if (active) HyperBlue.copy(alpha = 0.35f) else Color(0xFF232836),
    border = BorderStroke(1.dp, if (active) AquoraCyan else Color.White.copy(alpha = 0.08f)),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Icon(icon, contentDescription = null, tint = if (active) AquoraCyan else Color.White)
      Text(label, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
  }
}

private fun formatSeconds(totalSeconds: Int): String {
  val m = totalSeconds / 60
  val s = totalSeconds % 60
  return String.format("%02d:%02d", m, s)
}
