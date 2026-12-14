package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.FlashlightOn
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppScreen
import com.example.model.BuiltInWallpaperCatalog
import com.example.model.CustomizerTab
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.WallpaperLayer
import com.example.ui.theme.AntonioFamily
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.AquoraEmerald
import com.example.ui.theme.AquoraViolet
import com.example.ui.theme.HyperBlue
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AquoraUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeDetailScreen(
  uiState: AquoraUiState,
  onOpenLockPreview: () -> Unit,
  onOpenHomePreview: () -> Unit,
  onOpenCustomizer: (CustomizerTab) -> Unit,
  onToggleDescription: () -> Unit,
  onToggleFollow: () -> Unit,
  onOpenApplySheet: () -> Unit,
  onDismissApplySheet: () -> Unit,
  onToggleApplyTarget: (Boolean?, Boolean?, Boolean?, Boolean?) -> Unit,
  onConfirmApply: () -> Unit,
  onTogglePhoneFrame: () -> Unit,
  onResetDefaults: () -> Unit,
  onShowToast: (String) -> Unit,
) {
  var showOverflowSheet by remember { mutableStateOf(false) }
  var showDesignerDialog by remember { mutableStateOf(false) }
  val config = uiState.config

  Scaffold(
    containerColor = ObsidianBg,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    bottomBar = {
      // Sticky Bottom Apply Bar
      Surface(
        color = ObsidianSurface.copy(alpha = 0.96f),
        tonalElevation = 8.dp,
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.06f)),
      ) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .windowInsetsPadding(WindowInsets.navigationBars)
              .padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          if (uiState.isApplyingTheme) {
            val progressAnim by animateFloatAsState(uiState.applyProgress, label = "apply_progress")
            Column(modifier = Modifier.fillMaxWidth().widthIn(max = 560.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text("Menerapkan...", color = TextPrimary, fontWeight = FontWeight.SemiBold)
                Text("${(progressAnim * 100).toInt()}%", color = AquoraCyan, fontWeight = FontWeight.Bold)
              }
              Spacer(modifier = Modifier.height(8.dp))
              LinearProgressIndicator(
                progress = { progressAnim },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                color = HyperBlue,
                trackColor = Color(0xFF232836),
              )
            }
          } else {
            Button(
              onClick = onOpenApplySheet,
              modifier =
                Modifier.fillMaxWidth()
                  .widthIn(max = 560.dp)
                  .height(52.dp)
                  .testTag("theme_apply_button"),
              shape = CircleShape,
              colors = ButtonDefaults.buttonColors(containerColor = HyperBlue, contentColor = Color.White),
            ) {
              Text("Terapkan", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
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
          .verticalScroll(rememberScrollState()),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Top Bar
      Row(
        modifier = Modifier.fillMaxWidth().widthIn(max = 640.dp).padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        IconButton(
          onClick = { onShowToast("Aquora Theme Store") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("theme_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = "Kembali",
            tint = TextPrimary,
          )
        }
        Text(
          text = "Aquora",
          style = MaterialTheme.typography.titleLarge,
          color = TextPrimary,
          fontWeight = FontWeight.SemiBold,
        )
        IconButton(
          onClick = { showOverflowSheet = true },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("theme_overflow_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.MoreVert,
            contentDescription = "Menu lainnya",
            tint = TextPrimary,
          )
        }
      }

      // 3-Column Preview Strip
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 640.dp)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        PreviewPhoneLockCard(
          onClick = onOpenLockPreview,
          modifier = Modifier.testTag("preview_lock_card"),
        )
        PreviewPhoneHomeCard(
          onClick = onOpenHomePreview,
          modifier = Modifier.testTag("preview_home_card"),
        )
        PreviewPhoneFolderCard(
          onClick = onOpenHomePreview,
          modifier = Modifier.testTag("preview_folder_card"),
        )
      }

      // Info Section
      Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 640.dp).padding(horizontal = 18.dp, vertical = 12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Gratis",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
          )
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(
              imageVector = Icons.Rounded.CloudDownload,
              contentDescription = "Total unduhan",
              tint = TextSecondary,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = "36,9M",
              color = TextSecondary,
              fontSize = 14.sp,
              fontWeight = FontWeight.Medium,
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(12.dp))
              .clickable(onClick = onToggleDescription)
              .padding(vertical = 4.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Hey \uD83D\uDC4B Xiaomi lovers,",
            color = TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
          )
          Icon(
            imageVector = if (uiState.isDescriptionExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
            contentDescription = "Perluas deskripsi",
            tint = TextSecondary,
          )
        }

        AnimatedVisibility(visible = uiState.isDescriptionExpanded) {
          Text(
            text =
              "Nikmati tema kaca frosted Aquora untuk HyperOS & MIUI dengan jam tinggi kustom, efek kedalaman layer, Pusat Kontrol kaca cair prismatik, dan ikon kaca tembus pandang.",
            color = TextSecondary,
            fontSize = 13.sp,
            lineHeight = 19.sp,
            modifier = Modifier.padding(top = 6.dp, bottom = 6.dp),
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Pill Tags
        val tags = listOf("Cool", "Frosted glass", "Glass", "Dream")
        Row(
          modifier = Modifier.horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          tags.forEach { tag ->
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFF1A1E29),
              border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
            ) {
              Text(
                text = tag,
                color = TextSecondary,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Creator Card
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
              modifier =
                Modifier.size(46.dp)
                  .clip(CircleShape)
                  .background(
                    Brush.linearGradient(listOf(Color(0xFFEA580C), Color(0xFF7C3AED)))
                  ),
              contentAlignment = Alignment.Center,
            ) {
              Text("MI", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Column {
              Text(
                text = "Maidul Islam",
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = "16 karya",
                color = TextSecondary,
                fontSize = 13.sp,
              )
            }
          }

          OutlinedButton(
            onClick = onToggleFollow,
            shape = CircleShape,
            border =
              BorderStroke(
                width = 1.dp,
                color = if (config.isFollowingCreator) AquoraCyan else Color.White.copy(alpha = 0.25f),
              ),
            colors =
              ButtonDefaults.outlinedButtonColors(
                containerColor = if (config.isFollowingCreator) HyperBlue.copy(alpha = 0.18f) else Color.Transparent,
                contentColor = if (config.isFollowingCreator) AquoraCyan else TextPrimary,
              ),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("follow_creator_button"),
          ) {
            Text(
              text = if (config.isFollowingCreator) "Mengikuti" else "Ikuti",
              fontSize = 13.sp,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Designer Chat Banner
        Surface(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(18.dp))
              .clickable { showDesignerDialog = true }
              .testTag("designer_chat_card"),
          shape = RoundedCornerShape(18.dp),
          color = ObsidianCard,
          border = BorderStroke(1.dp, Color.White.copy(alpha = 0.06f)),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(34.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .background(Color(0xFFEA580C).copy(alpha = 0.18f)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.Chat,
                contentDescription = "Obrolan desainer",
                tint = Color(0xFFFB923C),
                modifier = Modifier.size(18.dp),
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
              text = "Punya ide untuk tema? Ayo ngobrol bareng desainer!",
              color = TextSecondary,
              fontSize = 13.sp,
              modifier = Modifier.weight(1f),
            )
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
              contentDescription = null,
              tint = TextMuted,
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Quick Simulator Access Row
        LiquidGlassSurface(
          modifier = Modifier.fillMaxWidth(),
          cornerRadius = 18.dp,
          fillAlpha = 0.28f,
          onClick = { onOpenCustomizer(CustomizerTab.TIME) },
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
              Icon(Icons.Rounded.Tune, contentDescription = null, tint = AquoraCyan)
              Column {
                Text("Buka Kustomisasi Layar Kunci", color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text("Atur Jam, Wallpaper, Tanggal, Widget & Island", color = TextSecondary, fontSize = 12.sp)
              }
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = AquoraCyan)
          }
        }
      }
    }
  }

  // "Kustomisasi lanjutan" Bottom Sheet
  if (uiState.showAdvancedApplySheet) {
    ModalBottomSheet(
      onDismissRequest = onDismissApplySheet,
      sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
      containerColor = Color(0xFF15171E),
      contentColor = TextPrimary,
      shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 22.dp).padding(bottom = 26.dp),
      ) {
        Text(
          text = "Kustomisasi lanjutan",
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
          modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        Spacer(modifier = Modifier.height(20.dp))

        AdvancedApplyOptionRow(
          title = "Layar kunci",
          subtitle = "Ganti wallpaper dan jam di Layar kunci",
          checked = config.applyLockScreen,
          onToggle = { onToggleApplyTarget(!config.applyLockScreen, null, null, null) },
          modifier = Modifier.testTag("apply_option_lock_screen"),
        )
        AdvancedApplyOptionRow(
          title = "Layar utama",
          subtitle = "Ganti wallpaper dan jam di Layar utama",
          checked = config.applyHomeScreen,
          onToggle = { onToggleApplyTarget(null, !config.applyHomeScreen, null, null) },
          modifier = Modifier.testTag("apply_option_home_screen"),
        )
        AdvancedApplyOptionRow(
          title = "Ikon",
          subtitle = "Ganti ikon di Layar utama",
          checked = config.applyIcons,
          onToggle = { onToggleApplyTarget(null, null, !config.applyIcons, null) },
          modifier = Modifier.testTag("apply_option_icons"),
        )
        AdvancedApplyOptionRow(
          title = "Sistem",
          subtitle = "Ganti apl Pesan, Telepon, dan Setelan",
          checked = config.applySystem,
          onToggle = { onToggleApplyTarget(null, null, null, !config.applySystem) },
          modifier = Modifier.testTag("apply_option_system"),
        )

        Spacer(modifier = Modifier.height(18.dp))

        Button(
          onClick = onConfirmApply,
          modifier = Modifier.fillMaxWidth().height(52.dp).testTag("confirm_apply_sheet_button"),
          shape = CircleShape,
          colors = ButtonDefaults.buttonColors(containerColor = HyperBlue, contentColor = Color.White),
        ) {
          Text("Terapkan", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
      }
    }
  }

  // Overflow Menu Bottom Sheet ("...")
  if (showOverflowSheet) {
    ModalBottomSheet(
      onDismissRequest = { showOverflowSheet = false },
      containerColor = Color(0xFF15171E),
      contentColor = TextPrimary,
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp).padding(bottom = 20.dp)) {
        Text("Opsi Tema Aquora", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = TextPrimary)
        Spacer(modifier = Modifier.height(12.dp))
        OverflowActionRow(Icons.Rounded.Lock, "Buka Simulasi Layar Kunci") {
          showOverflowSheet = false
          onOpenLockPreview()
        }
        OverflowActionRow(Icons.Rounded.Home, "Pratinjau Layar Utama Kaca") {
          showOverflowSheet = false
          onOpenHomePreview()
        }
        OverflowActionRow(Icons.Rounded.Smartphone, if (uiState.showPhoneFrameMode) "Matikan Bingkai Ponsel" else "Tampilkan Bingkai Ponsel") {
          showOverflowSheet = false
          onTogglePhoneFrame()
        }
        OverflowActionRow(Icons.Rounded.Share, "Bagikan Tema Aquora") {
          showOverflowSheet = false
          onShowToast("Tautan tema Aquora disalin")
        }
        OverflowActionRow(Icons.Rounded.Refresh, "Reset Pengaturan Tema") {
          showOverflowSheet = false
          onResetDefaults()
        }
      }
    }
  }

  // Designer Feedback Dialog
  if (showDesignerDialog) {
    AlertDialog(
      onDismissRequest = { showDesignerDialog = false },
      containerColor = Color(0xFF171A23),
      titleContentColor = TextPrimary,
      textContentColor = TextSecondary,
      title = { Text("Maidul Islam • Desainer Aquora") },
      text = {
        Text(
          "Halo! Terima kasih sudah mencoba tema Aquora Frosted Glass. Kamu bisa langsung menyesuaikan jam, kedalaman wallpaper, widget, dan Control Center dari menu Kustomisasi."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showDesignerDialog = false
            onOpenCustomizer(CustomizerTab.WALLPAPER)
          }
        ) {
          Text("Kustomisasi Sekarang", color = AquoraCyan)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDesignerDialog = false }) {
          Text("Tutup", color = TextSecondary)
        }
      },
    )
  }
}

@Composable
private fun OverflowActionRow(
  icon: ImageVector,
  label: String,
  onClick: () -> Unit,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .padding(horizontal = 8.dp, vertical = 13.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    Icon(icon, contentDescription = null, tint = AquoraCyan, modifier = Modifier.size(22.dp))
    Text(label, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
  }
}

@Composable
private fun AdvancedApplyOptionRow(
  title: String,
  subtitle: String,
  checked: Boolean,
  onToggle: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onToggle)
        .padding(vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
      Text(title, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Medium)
      Spacer(modifier = Modifier.height(2.dp))
      Text(subtitle, color = TextSecondary, fontSize = 12.sp)
    }
    Box(
      modifier =
        Modifier.size(26.dp)
          .clip(CircleShape)
          .background(if (checked) HyperBlue else Color(0xFF282D3A))
          .border(1.dp, if (checked) HyperBlue else Color.White.copy(alpha = 0.2f), CircleShape),
      contentAlignment = Alignment.Center,
    ) {
      if (checked) {
        Icon(Icons.Rounded.Check, contentDescription = "Dipilih", tint = Color.White, modifier = Modifier.size(16.dp))
      }
    }
  }
}

@Composable
private fun PreviewPhoneLockCard(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val mountainWall = BuiltInWallpaperCatalog.first { it.id == "aquora_mountain" }
  Box(
    modifier =
      modifier
        .size(width = 148.dp, height = 304.dp)
        .clip(RoundedCornerShape(22.dp))
        .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
        .clickable(onClick = onClick),
  ) {
    WallpaperLayer(
      wallpaper = mountainWall,
      customUriString = null,
      blurEnabled = false,
      darkeningEnabled = false,
      darkOverlayLevel = 0.08f,
    )
    Column(
      modifier = Modifier.fillMaxSize().padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text("23:16", color = Color.White, fontSize = 8.sp)
        Text("86%", color = Color.White, fontSize = 8.sp)
      }
      Spacer(modifier = Modifier.height(6.dp))
      Text("Sun | 23-Aug Morning", color = Color.White.copy(alpha = 0.85f), fontSize = 8.sp)
      Text(
        text = "02:36",
        fontFamily = AntonioFamily,
        fontSize = 48.sp,
        color = Color.White.copy(alpha = 0.90f),
        lineHeight = 50.sp,
      )
      Spacer(modifier = Modifier.weight(1f))
      Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        GlassMiniBadge(Icons.Rounded.BatteryChargingFull, "100%")
        GlassMiniBadge(Icons.Rounded.CameraAlt, "Cam")
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Icon(Icons.Rounded.FlashlightOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
        Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
      }
    }
  }
}

@Composable
private fun PreviewPhoneHomeCard(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val wall = BuiltInWallpaperCatalog.first { it.id == "ocean_cliff" }
  Box(
    modifier =
      modifier
        .size(width = 148.dp, height = 304.dp)
        .clip(RoundedCornerShape(22.dp))
        .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
        .clickable(onClick = onClick),
  ) {
    WallpaperLayer(
      wallpaper = wall,
      customUriString = null,
      blurEnabled = true,
      darkeningEnabled = false,
      darkOverlayLevel = 0.18f,
    )
    Column(
      modifier = Modifier.fillMaxSize().padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("23:16", color = Color.White, fontSize = 8.sp)
        Text("Wi-Fi", color = Color.White, fontSize = 8.sp)
      }
      Spacer(modifier = Modifier.height(6.dp))
      Text("Sun, Aug 23", color = Color.White.copy(alpha = 0.8f), fontSize = 8.sp)
      Text("2:36", fontSize = 32.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
      Spacer(modifier = Modifier.height(8.dp))
      // Frosted Widget Row
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        LiquidGlassSurface(modifier = Modifier.weight(1f).height(48.dp), cornerRadius = 12.dp, fillAlpha = 0.30f) {
          Column(modifier = Modifier.padding(6.dp)) {
            Text("Music", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
            Text("Aquora Mix", color = Color.White.copy(alpha = 0.7f), fontSize = 7.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
          }
        }
        LiquidGlassSurface(modifier = Modifier.weight(1f).height(48.dp), cornerRadius = 12.dp, fillAlpha = 0.30f) {
          Column(modifier = Modifier.padding(6.dp)) {
            Text("29°", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text("Berawan", color = Color.White.copy(alpha = 0.7f), fontSize = 7.sp)
          }
        }
      }
      Spacer(modifier = Modifier.height(10.dp))
      val miniIcons =
        listOf(
          Icons.Rounded.CameraAlt,
          Icons.Rounded.PhotoLibrary,
          Icons.Rounded.MusicNote,
          Icons.Rounded.Palette,
          Icons.Rounded.Settings,
          Icons.Rounded.Apps,
          Icons.Rounded.Sms,
          Icons.Rounded.Public,
        )
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        miniIcons.chunked(4).forEach { row ->
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            row.forEach { icon ->
              LiquidGlassSurface(modifier = Modifier.size(26.dp), cornerRadius = 8.dp, fillAlpha = 0.34f) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.align(Alignment.Center).size(14.dp))
              }
            }
          }
        }
      }
      Spacer(modifier = Modifier.weight(1f))
      LiquidGlassSurface(modifier = Modifier.fillMaxWidth().height(34.dp), cornerRadius = 14.dp, fillAlpha = 0.34f) {
        Row(
          modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(Icons.Rounded.Phone, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.Sms, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.Public, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
        }
      }
    }
  }
}

@Composable
private fun PreviewPhoneFolderCard(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val wall = BuiltInWallpaperCatalog.first { it.id == "aquora_mountain" }
  Box(
    modifier =
      modifier
        .size(width = 148.dp, height = 304.dp)
        .clip(RoundedCornerShape(22.dp))
        .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
        .clickable(onClick = onClick),
  ) {
    WallpaperLayer(
      wallpaper = wall,
      customUriString = null,
      blurEnabled = true,
      darkeningEnabled = true,
      darkOverlayLevel = 0.25f,
    )
    Column(
      modifier = Modifier.fillMaxSize().padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("23:16", color = Color.White, fontSize = 8.sp)
        Text("86%", color = Color.White, fontSize = 8.sp)
      }
      Spacer(modifier = Modifier.height(14.dp))
      LiquidGlassSurface(modifier = Modifier.fillMaxWidth().height(180.dp), cornerRadius = 18.dp, fillAlpha = 0.32f) {
        Column(modifier = Modifier.fillMaxSize().padding(10.dp), verticalArrangement = Arrangement.SpaceEvenly) {
          Text("Glass Folder", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            repeat(3) {
              LiquidGlassSurface(modifier = Modifier.size(30.dp), cornerRadius = 9.dp, fillAlpha = 0.40f) {
                Icon(Icons.Rounded.Apps, contentDescription = null, tint = Color.White, modifier = Modifier.align(Alignment.Center).size(15.dp))
              }
            }
          }
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            repeat(3) {
              LiquidGlassSurface(modifier = Modifier.size(30.dp), cornerRadius = 9.dp, fillAlpha = 0.40f) {
                Icon(Icons.Rounded.Palette, contentDescription = null, tint = AquoraCyan, modifier = Modifier.align(Alignment.Center).size(15.dp))
              }
            }
          }
        }
      }
      Spacer(modifier = Modifier.weight(1f))
      LiquidGlassSurface(modifier = Modifier.fillMaxWidth().height(34.dp), cornerRadius = 14.dp, fillAlpha = 0.34f) {
        Row(
          modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(Icons.Rounded.Phone, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.Sms, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.Public, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
          Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(13.dp))
        }
      }
    }
  }
}

@Composable
private fun GlassMiniBadge(icon: ImageVector, label: String) {
  LiquidGlassSurface(cornerRadius = 8.dp, fillAlpha = 0.34f, prismaticRim = false) {
    Row(
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
      Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(9.dp))
      Text(label, color = Color.White, fontSize = 7.sp)
    }
  }
}
