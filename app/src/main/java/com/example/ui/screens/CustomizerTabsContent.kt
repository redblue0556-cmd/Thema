package com.example.ui.screens

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.WbCloudy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.AquoraThemeConfig
import com.example.model.BottomButtonGesture
import com.example.model.BuiltInWallpaperCatalog
import com.example.model.ClockFontStyle
import com.example.model.DateFormatOption
import com.example.model.DepthMode
import com.example.model.LockWidgetCatalog
import com.example.model.MusicStyleMode
import com.example.model.SmallBarGesture
import com.example.model.WidgetPosition
import com.example.ui.components.HyperSettingsCard
import com.example.ui.components.HyperToggleRow
import com.example.ui.components.HyperValueSliderRow
import com.example.ui.components.RgbColorSection
import com.example.ui.components.WallpaperLayer
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.AquoraEmerald
import com.example.ui.theme.HyperBlue
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.roundToInt

@Composable
fun WallpaperSettingsTabContent(
  config: AquoraThemeConfig,
  onUpdate: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
  onLaunchPhotoPicker: () -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text("Gravity wallpaper", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
          Text(config.gravityMode, color = TextSecondary, fontSize = 11.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Surface(
            shape = CircleShape,
            color = Color(0xFF252A36),
            modifier =
              Modifier.clickable {
                val next = if (config.gravityMode == "Translation") "Parallax 3D" else "Translation"
                onUpdate { it.copy(gravityMode = next) }
              },
          ) {
            Text(config.gravityMode, color = AquoraCyan, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
          }
          com.example.ui.components.HyperSwitch(
            checked = config.gravityWallpaper,
            onCheckedChange = { checked -> onUpdate { it.copy(gravityWallpaper = checked) } },
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      HyperToggleRow(
        title = "Depth-of-field effect",
        subtitle = "Pemisahan lapisan subjek & jam",
        checked = config.depthOfFieldEffect,
        onCheckedChange = { checked -> onUpdate { it.copy(depthOfFieldEffect = checked) } },
      )
      if (config.depthOfFieldEffect) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 6.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          DepthMode.entries.forEach { mode ->
            val selected = config.depthMode == mode
            Surface(
              modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).clickable { onUpdate { it.copy(depthMode = mode) } },
              shape = RoundedCornerShape(12.dp),
              color = if (selected) HyperBlue.copy(alpha = 0.25f) else Color(0xFF222632),
              border = BorderStroke(1.dp, if (selected) HyperBlue else Color.White.copy(alpha = 0.08f)),
            ) {
              Text(
                text = mode.label,
                color = if (selected) AquoraCyan else TextSecondary,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
              )
            }
          }
        }
      }

      HyperToggleRow(
        title = "Wallpaper blur",
        checked = config.wallpaperBlur,
        onCheckedChange = { checked -> onUpdate { it.copy(wallpaperBlur = checked) } },
      )
      HyperToggleRow(
        title = "Wallpaper darkening",
        checked = config.wallpaperDarkening,
        onCheckedChange = { checked -> onUpdate { it.copy(wallpaperDarkening = checked) } },
      )
      HyperValueSliderRow(
        label = "Dark overlay",
        valueText = "${(config.darkOverlayLevel * 100).roundToInt()}%",
        value = config.darkOverlayLevel,
        valueRange = 0f..0.7f,
        onValueChange = { v -> onUpdate { it.copy(darkOverlayLevel = v) } },
      )
      HyperValueSliderRow(
        label = "Kejernihan kaca (Glass clarity)",
        valueText = "${config.glassClarity}%",
        value = config.glassClarity.toFloat(),
        valueRange = 10f..100f,
        onValueChange = { v -> onUpdate { it.copy(glassClarity = v.roundToInt()) } },
        activeColor = AquoraCyan,
      )
      HyperToggleRow(
        title = "Refraksi kaca prismatik",
        subtitle = "Pantulan cahaya pelangi tipis di tepi kaca",
        checked = config.prismaticRefraction,
        onCheckedChange = { checked -> onUpdate { it.copy(prismaticRefraction = checked) } },
      )
    }

    // Personalized Wallpaper Slots + Photo Picker Upload
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text("Personalized wallpaper", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
          Text("In use: ${config.activeWallpaper.name}", color = TextSecondary, fontSize = 12.sp)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Surface(
            modifier =
              Modifier.size(34.dp)
                .clip(CircleShape)
                .clickable { onUpdate { it.copy(selectedWallpaperId = "aquora_mountain", customWallpaperUri = null) } },
            color = Color(0xFF252A36),
            shape = CircleShape,
          ) {
            Icon(Icons.Rounded.Remove, contentDescription = "Reset wallpaper", tint = TextSecondary, modifier = Modifier.padding(7.dp))
          }
          Surface(
            modifier =
              Modifier.size(34.dp)
                .clip(CircleShape)
                .clickable(onClick = onLaunchPhotoPicker)
                .testTag("upload_custom_wallpaper_button"),
            color = HyperBlue,
            shape = CircleShape,
          ) {
            Icon(Icons.Rounded.Add, contentDescription = "Unggah wallpaper", tint = Color.White, modifier = Modifier.padding(7.dp))
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        val slots =
          listOf(
            Triple("DefaultWallpaper", "aquora_mountain", null),
            Triple(
              "CustomWallpaper",
              if (!config.customWallpaperUri.isNullOrBlank()) "custom_upload" else "hero_figure",
              config.customWallpaperUri,
            ),
            Triple("Home screenWallpaper", "monochrome_peak", null),
          )
        slots.forEach { (slotLabel, wallId, customUri) ->
          val wall = BuiltInWallpaperCatalog.firstOrNull { it.id == wallId } ?: BuiltInWallpaperCatalog.first()
          val isSelected = config.selectedWallpaperId == wallId
          Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
              modifier =
                Modifier.fillMaxWidth()
                  .aspectRatio(0.56f)
                  .clip(RoundedCornerShape(16.dp))
                  .border(
                    width = if (isSelected) 2.5.dp else 1.dp,
                    color = if (isSelected) HyperBlue else Color.White.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(16.dp),
                  )
                  .clickable {
                    if (slotLabel == "CustomWallpaper" && customUri == null && config.selectedWallpaperId == "hero_figure") {
                      onLaunchPhotoPicker()
                    } else {
                      onUpdate { it.copy(selectedWallpaperId = wallId) }
                    }
                  },
            ) {
              if (wallId == "custom_upload" && !customUri.isNullOrBlank()) {
                AsyncImage(
                  model = Uri.parse(customUri),
                  contentDescription = slotLabel,
                  modifier = Modifier.fillMaxSize(),
                  contentScale = ContentScale.Crop,
                )
              } else {
                WallpaperLayer(wall, null, blurEnabled = false, darkeningEnabled = false, darkOverlayLevel = 0.05f)
              }
              if (isSelected) {
                Box(
                  modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(22.dp).clip(CircleShape).background(HyperBlue),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                }
              }
            }
            Spacer(modifier = Modifier.height(5.dp))
            Text(slotLabel, color = TextSecondary, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
          }
        }
      }
    }

    // Built-in Wallpaper Gallery
    HyperSettingsCard {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
          Text("Built-in wallpaper", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
          Text("Built-in theme • ${BuiltInWallpaperCatalog.size} beautiful wallpapers", color = TextSecondary, fontSize = 11.sp)
        }
      }
      Spacer(modifier = Modifier.height(12.dp))
      BuiltInWallpaperCatalog.chunked(3).forEach { row ->
        Row(
          modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          row.forEach { wall ->
            val selected = config.selectedWallpaperId == wall.id
            Box(
              modifier =
                Modifier.weight(1f)
                  .aspectRatio(0.58f)
                  .clip(RoundedCornerShape(16.dp))
                  .border(
                    width = if (selected) 2.5.dp else 1.dp,
                    color = if (selected) HyperBlue else Color.White.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(16.dp),
                  )
                  .clickable { onUpdate { it.copy(selectedWallpaperId = wall.id) } }
                  .testTag("builtin_wall_${wall.id}"),
            ) {
              WallpaperLayer(wall, null, blurEnabled = false, darkeningEnabled = false, darkOverlayLevel = 0.04f)
              Box(
                modifier = Modifier.align(Alignment.TopStart).padding(6.dp).size(20.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.45f)),
                contentAlignment = Alignment.Center,
              ) {
                Icon(Icons.Rounded.Layers, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
              }
              if (selected) {
                Box(
                  modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(20.dp).clip(CircleShape).background(HyperBlue),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                }
              }
            }
          }
          repeat(3 - row.size) { Spacer(modifier = Modifier.weight(1f)) }
        }
      }
    }
  }
}

@Composable
fun TimeSettingsTabContent(
  config: AquoraThemeConfig,
  onUpdate: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    HyperSettingsCard {
      HyperToggleRow(
        title = "Time linkage",
        subtitle = "Synchronize home screen time and date adjustment style",
        checked = config.timeLinkage,
        onCheckedChange = { v -> onUpdate { it.copy(timeLinkage = v) } },
      )
      HyperToggleRow(
        title = "Super time style",
        subtitle = "Lock screen uses an adjustable-height bold font style",
        checked = config.superTimeStyle,
        onCheckedChange = { v -> onUpdate { it.copy(superTimeStyle = v) } },
      )
      HyperToggleRow(
        title = "Show time and date on the same line",
        subtitle = "Compact inline lock screen header",
        checked = config.showTimeDateSameLine,
        onCheckedChange = { v -> onUpdate { it.copy(showTimeDateSameLine = v) } },
      )
    }

    // 8 Clock Style "20" Cards
    HyperSettingsCard {
      Text("Clock Style", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
      Spacer(modifier = Modifier.height(10.dp))
      ClockFontStyle.entries.chunked(4).forEach { row ->
        Row(
          modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          row.forEach { style ->
            val selected = config.clockStyleId == style.id
            Surface(
              modifier =
                Modifier.weight(1f)
                  .height(74.dp)
                  .clip(RoundedCornerShape(16.dp))
                  .clickable { onUpdate { it.copy(clockStyleId = style.id) } }
                  .testTag("clock_style_${style.id}"),
              shape = RoundedCornerShape(16.dp),
              color = if (selected) Color(0xFF1D2433) else Color(0xFF11141C),
              border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) HyperBlue else Color.White.copy(alpha = 0.08f)),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Text(
                  text = "20",
                  style =
                    if (style.isOutlined) {
                      TextStyle(
                        fontFamily = style.fontFamily,
                        fontSize = 36.sp,
                        color = Color.White,
                        drawStyle = Stroke(width = 3f, join = StrokeJoin.Round),
                      )
                    } else {
                      TextStyle(
                        fontFamily = style.fontFamily,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                      )
                    },
                )
              }
            }
          }
        }
      }
    }

    HyperSettingsCard {
      HyperValueSliderRow(
        label = "Overall timeHeight",
        valueText = config.overallTimeHeight.toString(),
        value = config.overallTimeHeight.toFloat(),
        valueRange = 420f..900f,
        onValueChange = { v -> onUpdate { it.copy(overallTimeHeight = v.roundToInt()) } },
      )
      HyperValueSliderRow(
        label = "Time opacity",
        valueText = "${config.timeOpacity}%",
        value = config.timeOpacity.toFloat(),
        valueRange = 15f..100f,
        onValueChange = { v -> onUpdate { it.copy(timeOpacity = v.roundToInt()) } },
      )
    }

    HyperSettingsCard {
      RgbColorSection(
        red = config.timeColorRed,
        green = config.timeColorGreen,
        blue = config.timeColorBlue,
        onColorChange = { r, g, b ->
          onUpdate { it.copy(timeColorRed = r, timeColorGreen = g, timeColorBlue = b) }
        },
      )
    }
  }
}

@Composable
fun DateSettingsTabContent(
  config: AquoraThemeConfig,
  onUpdate: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    HyperSettingsCard {
      DateFormatOption.entries.forEach { option ->
        val selected = config.selectedDateFormatIndex == option.index
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(12.dp))
              .clickable { onUpdate { it.copy(selectedDateFormatIndex = option.index) } }
              .padding(vertical = 10.dp, horizontal = 6.dp)
              .testTag("date_format_${option.index}"),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = option.previewText,
            color = if (selected) Color.White else TextSecondary,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
          )
          if (selected) {
            Box(
              modifier = Modifier.size(22.dp).clip(CircleShape).background(HyperBlue),
              contentAlignment = Alignment.Center,
            ) {
              Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
          }
        }
      }
    }

    HyperSettingsCard {
      HyperToggleRow(
        title = "Date style follows time style",
        subtitle = "Adjust color & style automatically when enabled",
        checked = config.dateFollowsTimeStyle,
        onCheckedChange = { v -> onUpdate { it.copy(dateFollowsTimeStyle = v) } },
      )
      HyperValueSliderRow(
        label = "Date opacity",
        valueText = config.dateOpacity.toString(),
        value = config.dateOpacity.toFloat(),
        valueRange = 40f..255f,
        onValueChange = { v -> onUpdate { it.copy(dateOpacity = v.roundToInt()) } },
      )
    }

    HyperSettingsCard {
      RgbColorSection(
        red = config.dateColorRed,
        green = config.dateColorGreen,
        blue = config.dateColorBlue,
        onColorChange = { r, g, b ->
          onUpdate { it.copy(dateColorRed = r, dateColorGreen = g, dateColorBlue = b, dateFollowsTimeStyle = false) }
        },
      )
    }
  }
}

@Composable
fun WidgetSettingsTabContent(
  config: AquoraThemeConfig,
  onUpdate: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
  onToggleWidget: (String) -> Unit,
  onPickWidgetImage: (Int) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    // Widget Display Position Segmented Card
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text("Widget display position", color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Row(
          modifier = Modifier.clip(CircleShape).background(Color(0xFF232836)).padding(3.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          WidgetPosition.entries.forEach { pos ->
            val selected = config.widgetPosition == pos
            Surface(
              modifier = Modifier.clip(CircleShape).clickable { onUpdate { it.copy(widgetPosition = pos) } },
              shape = CircleShape,
              color = if (selected) HyperBlue else Color.Transparent,
            ) {
              Text(
                text = pos.label,
                color = if (selected) Color.White else TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              )
            }
          }
        }
      }
    }

    // Rich Grid of Selectable Squircle/Pill Widget Tiles
    val wideItems = LockWidgetCatalog.filter { it.isWide }
    val squareItems = LockWidgetCatalog.filter { !it.isWide }

    // Pair wide cards 2 per row
    wideItems.chunked(2).forEach { pair ->
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        pair.forEach { spec ->
          val selectedIndex = config.selectedWidgetIds.indexOf(spec.id)
          val selected = selectedIndex >= 0
          Surface(
            modifier =
              Modifier.weight(1f)
                .height(68.dp)
                .clip(RoundedCornerShape(18.dp))
                .clickable {
                  if (spec.id == "custom_img_1") {
                    onPickWidgetImage(1)
                    if (!selected) onToggleWidget(spec.id)
                  } else if (spec.id == "custom_img_2") {
                    onPickWidgetImage(2)
                    if (!selected) onToggleWidget(spec.id)
                  } else {
                    onToggleWidget(spec.id)
                  }
                }
                .testTag("widget_tile_${spec.id}"),
            shape = RoundedCornerShape(18.dp),
            color = if (selected) Color(0xFF1F2A3E) else ObsidianCard,
            border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) HyperBlue else Color.White.copy(alpha = 0.08f)),
          ) {
            Box(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 10.dp)) {
              Row(
                modifier = Modifier.align(Alignment.CenterStart),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector =
                    when {
                      spec.category == "image" -> Icons.Rounded.Image
                      spec.id.contains("battery") -> Icons.Rounded.BatteryChargingFull
                      else -> Icons.Rounded.WbCloudy
                    },
                  contentDescription = null,
                  tint = if (spec.id.contains("battery")) AquoraEmerald else AquoraCyan,
                  modifier = Modifier.size(18.dp),
                )
                Column {
                  Text(spec.title, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                  Text(spec.subtitle, color = TextSecondary, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
              }
              if (selected) {
                Box(
                  modifier = Modifier.align(Alignment.TopEnd).size(18.dp).clip(CircleShape).background(Color(0xFFEF4444)),
                  contentAlignment = Alignment.Center,
                ) {
                  Text("${selectedIndex + 1}", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
      }
    }

    // Compact 4-column grid for circular/squircle widgets, monograms X/i/a/o, and Empty slots
    squareItems.chunked(4).forEach { row ->
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        row.forEach { spec ->
          val selectedIndex = config.selectedWidgetIds.indexOf(spec.id)
          val selected = selectedIndex >= 0
          Surface(
            modifier =
              Modifier.weight(1f)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(18.dp))
                .clickable { onToggleWidget(spec.id) }
                .testTag("widget_tile_${spec.id}"),
            shape = RoundedCornerShape(18.dp),
            color = if (selected) Color(0xFF1F2A3E) else ObsidianCard,
            border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) HyperBlue else Color.White.copy(alpha = 0.08f)),
          ) {
            Box(modifier = Modifier.fillMaxSize().padding(6.dp), contentAlignment = Alignment.Center) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(spec.title, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(spec.subtitle, color = TextMuted, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
              }
              if (selected) {
                Box(
                  modifier = Modifier.align(Alignment.TopEnd).size(16.dp).clip(CircleShape).background(Color(0xFFEF4444)),
                  contentAlignment = Alignment.Center,
                ) {
                  Text("${selectedIndex + 1}", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
        repeat(4 - row.size) { Spacer(modifier = Modifier.weight(1f)) }
      }
    }
  }
}

@Composable
fun MoreSettingsTabContent(
  config: AquoraThemeConfig,
  onUpdate: ((AquoraThemeConfig) -> AquoraThemeConfig) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    Text("Lock-screen notifications", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    HyperSettingsCard {
      HyperToggleRow(
        title = "Automatically stack notifications",
        checked = config.autoStackNotifications,
        onCheckedChange = { v -> onUpdate { it.copy(autoStackNotifications = v) } },
      )
      HyperToggleRow(
        title = "Collapse into the lock screen island when opening the camera",
        checked = config.collapseIslandOnCamera,
        onCheckedChange = { v -> onUpdate { it.copy(collapseIslandOnCamera = v) } },
      )
      HyperToggleRow(
        title = "Collapse into the lock screen island with music",
        checked = config.collapseIslandWithMusic,
        onCheckedChange = { v -> onUpdate { it.copy(collapseIslandWithMusic = v) } },
      )
      TwoColorToggleRow("Notification background color", config.notificationBgDark) { dark ->
        onUpdate { it.copy(notificationBgDark = dark) }
      }
      TwoColorToggleRow("Notification text color", config.notificationTextLight) { light ->
        onUpdate { it.copy(notificationTextLight = light) }
      }
      HyperValueSliderRow(
        label = "Notification background opacity",
        valueText = "${config.notificationBgOpacity}%",
        value = config.notificationBgOpacity.toFloat(),
        valueRange = 10f..90f,
        onValueChange = { v -> onUpdate { it.copy(notificationBgOpacity = v.roundToInt()) } },
      )
    }

    Text("Lock-screen music", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Full-screen music style", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          MusicStyleMode.entries.forEach { mode ->
            val selected = config.fullScreenMusicStyle == mode
            Surface(
              modifier = Modifier.clip(CircleShape).clickable { onUpdate { it.copy(fullScreenMusicStyle = mode) } },
              shape = CircleShape,
              color = if (selected) HyperBlue else Color(0xFF232836),
            ) {
              Text(mode.label, color = Color.White, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
            }
          }
        }
      }
      HyperToggleRow(
        title = "Optimize track switching for lock-screen",
        checked = config.optimizeTrackSwitching,
        onCheckedChange = { v -> onUpdate { it.copy(optimizeTrackSwitching = v) } },
      )
      HyperToggleRow(
        title = "Disable fingerprint during full-screen music",
        checked = config.disableFingerprintDuringMusic,
        onCheckedChange = { v -> onUpdate { it.copy(disableFingerprintDuringMusic = v) } },
      )
    }

    Text("Lock-screen bottom button", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Bottom button", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          BottomButtonGesture.entries.forEach { gesture ->
            val selected = config.bottomButtonGesture == gesture
            Surface(
              modifier = Modifier.clip(CircleShape).clickable { onUpdate { it.copy(bottomButtonGesture = gesture) } },
              shape = CircleShape,
              color = if (selected) HyperBlue else Color(0xFF232836),
            ) {
              Text(gesture.label, color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp))
            }
          }
        }
      }
      TwoColorToggleRow("Background color", config.bottomButtonBgDark) { dark ->
        onUpdate { it.copy(bottomButtonBgDark = dark) }
      }
      TwoColorToggleRow("Button color", config.bottomButtonIconLight) { light ->
        onUpdate { it.copy(bottomButtonIconLight = light) }
      }
      HyperValueSliderRow(
        label = "Button background opacity",
        valueText = "${config.bottomButtonBgOpacity}%",
        value = config.bottomButtonBgOpacity.toFloat(),
        valueRange = 10f..90f,
        onValueChange = { v -> onUpdate { it.copy(bottomButtonBgOpacity = v.roundToInt()) } },
      )
    }

    Text("Small white bar", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    HyperSettingsCard {
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Lock-screen bottom small widget", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          SmallBarGesture.entries.forEach { gesture ->
            val selected = config.smallBarGesture == gesture
            Surface(
              modifier = Modifier.clip(CircleShape).clickable { onUpdate { it.copy(smallBarGesture = gesture) } },
              shape = CircleShape,
              color = if (selected) HyperBlue else Color(0xFF232836),
            ) {
              Text(gesture.label, color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp))
            }
          }
        }
      }
      HyperToggleRow(
        title = "Quickly open customization",
        checked = config.quickOpenCustomization,
        onCheckedChange = { v -> onUpdate { it.copy(quickOpenCustomization = v) } },
      )
    }
  }
}

@Composable
private fun TwoColorToggleRow(
  label: String,
  isDarkOrPrimary: Boolean,
  onSelect: (Boolean) -> Unit,
) {
  Row(
    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(label, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
      Box(
        modifier =
          Modifier.size(28.dp)
            .clip(CircleShape)
            .background(Color(0xFF0A0E17))
            .border(2.dp, if (isDarkOrPrimary) HyperBlue else Color.White.copy(alpha = 0.25f), CircleShape)
            .clickable { onSelect(true) }
      )
      Box(
        modifier =
          Modifier.size(28.dp)
            .clip(CircleShape)
            .background(Color(0xFFF3F4F6))
            .border(2.dp, if (!isDarkOrPrimary) HyperBlue else Color.White.copy(alpha = 0.25f), CircleShape)
            .clickable { onSelect(false) }
      )
    }
  }
}
