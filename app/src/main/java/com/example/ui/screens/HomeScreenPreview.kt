package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.WbCloudy
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.BuiltInWallpaperCatalog
import com.example.model.CustomizerTab
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.WallpaperLayer
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AquoraUiState

@Composable
fun HomeScreenPreview(
  uiState: AquoraUiState,
  onBackToLockScreen: () -> Unit,
  onBackToThemeStore: () -> Unit,
  onOpenCustomizer: (CustomizerTab) -> Unit,
  onShowToast: (String) -> Unit,
) {
  var showGlassFolder by remember { mutableStateOf(false) }
  val homeWallpaper =
    BuiltInWallpaperCatalog.firstOrNull { it.id == uiState.config.homeWallpaperId }
      ?: uiState.config.activeWallpaper

  BackHandler {
    if (showGlassFolder) {
      showGlassFolder = false
    } else {
      onBackToLockScreen()
    }
  }

  Box(modifier = Modifier.fillMaxSize()) {
    WallpaperLayer(
      wallpaper = homeWallpaper,
      customUriString = uiState.config.customWallpaperUri,
      blurEnabled = false,
      darkeningEnabled = false,
      darkOverlayLevel = 0.14f,
    )

    Column(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 18.dp, vertical = 10.dp)
          .widthIn(max = 520.dp)
          .align(Alignment.TopCenter),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        LiquidGlassSurface(
          cornerRadius = 14.dp,
          fillAlpha = 0.34f,
          onClick = onBackToThemeStore,
          modifier = Modifier.testTag("home_back_store_chip"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Toko Tema", tint = Color.White, modifier = Modifier.size(14.dp))
            Text("Aquora", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
          }
        }
        LiquidGlassSurface(
          cornerRadius = 14.dp,
          fillAlpha = 0.34f,
          onClick = onBackToLockScreen,
          modifier = Modifier.testTag("home_to_lock_chip"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(Icons.Rounded.Lock, contentDescription = "Layar Kunci", tint = AquoraCyan, modifier = Modifier.size(13.dp))
            Text("Layar Kunci", color = Color.White, fontSize = 12.sp)
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
      Text("Jum, 23 Okt", color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp)
      Text("20:20", color = Color.White, fontSize = 54.sp, fontWeight = FontWeight.Bold)
      Spacer(modifier = Modifier.height(16.dp))

      // Frosted Widgets Row
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        LiquidGlassSurface(modifier = Modifier.weight(1f).height(92.dp), cornerRadius = 22.dp, fillAlpha = 0.32f) {
          Column(modifier = Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = AquoraCyan, modifier = Modifier.size(20.dp))
            Column {
              Text("Bleachers", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
              Text("Merry Christmas...", color = TextSecondary, fontSize = 11.sp)
            }
          }
        }
        LiquidGlassSurface(modifier = Modifier.weight(1f).height(92.dp), cornerRadius = 22.dp, fillAlpha = 0.32f) {
          Column(modifier = Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(Icons.Rounded.WbCloudy, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
              Text("29°", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
              Text("Berawan", color = TextSecondary, fontSize = 11.sp)
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(22.dp))

      val appIcons =
        listOf(
          Triple("Kamera", Icons.Rounded.CameraAlt) { onShowToast("Kamera Aquora") },
          Triple("Galeri", Icons.Rounded.PhotoLibrary) { onShowToast("Galeri Kaca") },
          Triple("Musik", Icons.Rounded.MusicNote) { onShowToast("Pemutar Musik") },
          Triple("Tema", Icons.Rounded.Palette) { onBackToThemeStore() },
          Triple("Setelan", Icons.Rounded.Settings) { onOpenCustomizer(CustomizerTab.WALLPAPER) },
          Triple("Kustom", Icons.Rounded.Tune) { onOpenCustomizer(CustomizerTab.TIME) },
          Triple("Folder", Icons.Rounded.Folder) { showGlassFolder = true },
          Triple("Apl", Icons.Rounded.Apps) { showGlassFolder = true },
        )

      Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        appIcons.chunked(4).forEach { row ->
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            row.forEach { (label, icon, action) ->
              GlassHomeIcon(label = label, icon = icon, onClick = action)
            }
          }
        }
      }

      Spacer(modifier = Modifier.weight(1f))

      // Liquid Glass Dock
      LiquidGlassSurface(
        modifier = Modifier.fillMaxWidth().height(72.dp),
        cornerRadius = 26.dp,
        fillAlpha = 0.36f,
      ) {
        Row(
          modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          DockIcon(Icons.Rounded.Phone, "Telepon") { onShowToast("Telepon") }
          DockIcon(Icons.Rounded.Sms, "Pesan") { onShowToast("Pesan") }
          DockIcon(Icons.Rounded.Public, "Browser") { onShowToast("Browser") }
          DockIcon(Icons.Rounded.CameraAlt, "Kamera") { onShowToast("Kamera") }
        }
      }
    }

    // Frosted Glass Folder Overlay
    AnimatedVisibility(
      visible = showGlassFolder,
      enter = fadeIn(),
      exit = fadeOut(),
    ) {
      Box(
        modifier =
          Modifier.fillMaxSize()
            .background(Color.Black.copy(alpha = 0.62f))
            .clickable { showGlassFolder = false },
        contentAlignment = Alignment.Center,
      ) {
        LiquidGlassSurface(
          modifier = Modifier.fillMaxWidth(0.84f).widthIn(max = 360.dp),
          cornerRadius = 30.dp,
          fillAlpha = 0.45f,
        ) {
          Column(
            modifier = Modifier.padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
          ) {
            Text("Folder Kaca Aquora", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              GlassHomeIcon("Kamera", Icons.Rounded.CameraAlt) { showGlassFolder = false }
              GlassHomeIcon("Galeri", Icons.Rounded.PhotoLibrary) { showGlassFolder = false }
              GlassHomeIcon("Musik", Icons.Rounded.MusicNote) { showGlassFolder = false }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              GlassHomeIcon("Tema", Icons.Rounded.Palette) {
                showGlassFolder = false
                onBackToThemeStore()
              }
              GlassHomeIcon("Setelan", Icons.Rounded.Settings) {
                showGlassFolder = false
                onOpenCustomizer(CustomizerTab.MORE)
              }
              GlassHomeIcon("Kunci", Icons.Rounded.Lock) {
                showGlassFolder = false
                onBackToLockScreen()
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun GlassHomeIcon(
  label: String,
  icon: ImageVector,
  onClick: () -> Unit,
) {
  Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
    LiquidGlassSurface(
      modifier = Modifier.size(58.dp),
      cornerRadius = 18.dp,
      fillAlpha = 0.36f,
      onClick = onClick,
    ) {
      Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.align(Alignment.Center).size(26.dp))
    }
    Text(label, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Medium)
  }
}

@Composable
private fun DockIcon(
  icon: ImageVector,
  label: String,
  onClick: () -> Unit,
) {
  LiquidGlassSurface(
    modifier = Modifier.size(50.dp),
    cornerRadius = 16.dp,
    fillAlpha = 0.40f,
    onClick = onClick,
  ) {
    Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.align(Alignment.Center).size(24.dp))
  }
}
