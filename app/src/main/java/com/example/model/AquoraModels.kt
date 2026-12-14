package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import com.example.R
import com.example.ui.theme.AntonioFamily
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OutfitFamily
import com.example.ui.theme.PlayfairDisplayFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.SpaceGroteskFamily
import com.example.ui.theme.SyneFamily

enum class AppScreen {
  THEME_DETAIL,
  LOCK_SCREEN,
  HOME_SCREEN,
  CUSTOMIZER,
}

enum class CustomizerTab(val title: String, val navLabel: String) {
  WALLPAPER("WallpaperSettings", "Wallpaper"),
  TIME("TimeSettings", "Time"),
  DATE("DateSettings", "Date"),
  WIDGET("WidgetSettings", "Widget"),
  MORE("MoreSettings", "More"),
}

enum class ClockFontStyle(
  val id: Int,
  val label: String,
  val fontFamily: FontFamily,
  val isOutlined: Boolean = false,
  val isCondensed: Boolean = false,
) {
  CONDENSED_LIGHT(0, "Tall Glass", AntonioFamily, isCondensed = true),
  CONDENSED_BOLD(1, "Neo Tall", BebasNeueFamily, isCondensed = true),
  GLASS_OUTLINE(2, "Prism Edge", BebasNeueFamily, isOutlined = true, isCondensed = true),
  GROTESK_WIDE(3, "Aquora Sans", OutfitFamily),
  EDITORIAL_SERIF(4, "Editorial", PlayfairDisplayFamily),
  TECH_MONO(5, "Digital Mono", JetBrainsMonoFamily),
  SPACE_MOD(6, "Space Bold", SpaceGroteskFamily),
  SYNE_ART(7, "Liquid Art", SyneFamily),
}

enum class DateFormatOption(val index: Int, val previewText: String, val shortHeader: String) {
  OPT_1(1, "1. Jum | 23-Okt-2026 Malam", "Jum | 23-Okt-2026 Malam"),
  OPT_2(2, "2. Jum | 23-Okt-2026.", "Jum | 23-Okt-2026."),
  OPT_3(3, "3. Jumat/ Oktober.023.", "Jumat/ Oktober.023."),
  OPT_4(4, "4. Malam\u260523\u2605Jum\u260523\u260510", "Malam\u260523\u2605Jum\u260523\u260510"),
  OPT_5(5, "5. 10/23 Jum 10/Jum", "10/23 Jum 10/Jum"),
  OPT_6(6, "6. Malam/39/ 2026 -10/Jum", "Malam/39/ 2026 -10/Jum"),
  OPT_7(7, "7. 10.26.Malam.39.", "10.26.Malam.39."),
}

enum class DepthMode(val label: String) {
  BEHIND_SUBJECT("Layer Belakang"),
  FLOATING_GLASS("Kaca Depan"),
  FULL_BLENDED("Adaptif"),
}

enum class WidgetPosition(val label: String) {
  BOTTOM("Bottom"),
  TOP("Top"),
}

enum class BottomButtonGesture(val label: String) {
  SINGLE_TAP("Single-tap"),
  DOUBLE_TAP("Double-tap"),
  LONG_PRESS("Long-press"),
}

enum class MusicStyleMode(val label: String) {
  SIMPLE("Simple"),
  PERSONALIZED("Personalized"),
}

enum class SmallBarGesture(val label: String) {
  SINGLE_TAP("Single-tap"),
  DOUBLE_TAP("Double-tap"),
}

enum class WallpaperKind {
  DRAWABLE,
  PROCEDURAL,
  USER_URI,
}

enum class ProceduralArtType {
  OCEAN_CLIFF,
  SKYSCRAPER,
  DESERT_TREE,
  CANYON_ROCKS,
  GOLDEN_DUNES,
  RED_MEADOW,
  SOFT_SAND,
  DESERT_CACTUS,
  TEMPLE_DAWN,
  CARAVAN_SUNSET,
  ALPINE_MIRROR,
  EMERALD_FOREST,
}

data class BuiltInWallpaper(
  val id: String,
  val name: String,
  val kind: WallpaperKind,
  @DrawableRes val drawableRes: Int = 0,
  val proceduralArt: ProceduralArtType? = null,
  val palette: List<Color> = emptyList(),
)

val BuiltInWallpaperCatalog =
  listOf(
    BuiltInWallpaper(
      id = "hero_figure",
      name = "CustomWallpaper",
      kind = WallpaperKind.DRAWABLE,
      drawableRes = R.drawable.img_wallpaper_hero_figure,
    ),
    BuiltInWallpaper(
      id = "aquora_mountain",
      name = "DefaultWallpaper",
      kind = WallpaperKind.DRAWABLE,
      drawableRes = R.drawable.img_wallpaper_mountain,
    ),
    BuiltInWallpaper(
      id = "monochrome_peak",
      name = "Home screenWallpaper",
      kind = WallpaperKind.DRAWABLE,
      drawableRes = R.drawable.img_wallpaper_monochrome_peak,
    ),
    BuiltInWallpaper(
      id = "ocean_cliff",
      name = "Ocean Dusk",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.OCEAN_CLIFF,
      palette = listOf(Color(0xFF1F2A56), Color(0xFF8B5E83), Color(0xFFE8A49C)),
    ),
    BuiltInWallpaper(
      id = "skyscraper",
      name = "Prism Tower",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.SKYSCRAPER,
      palette = listOf(Color(0xFF0A0E17), Color(0xFF1D2B44), Color(0xFF93C5FD)),
    ),
    BuiltInWallpaper(
      id = "desert_tree",
      name = "Solitude",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.DESERT_TREE,
      palette = listOf(Color(0xFF282436), Color(0xFF7D6B7D), Color(0xFFD6B499)),
    ),
    BuiltInWallpaper(
      id = "canyon_rocks",
      name = "Canyon Mist",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.CANYON_ROCKS,
      palette = listOf(Color(0xFF1C232B), Color(0xFF566573), Color(0xFFC29B82)),
    ),
    BuiltInWallpaper(
      id = "golden_dunes",
      name = "Sahara Wave",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.GOLDEN_DUNES,
      palette = listOf(Color(0xFF3E1F0D), Color(0xFFB45309), Color(0xFFF59E0B)),
    ),
    BuiltInWallpaper(
      id = "red_meadow",
      name = "Crimson Bloom",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.RED_MEADOW,
      palette = listOf(Color(0xFF1E3A5F), Color(0xFF3B6E4C), Color(0xFFDC2626)),
    ),
    BuiltInWallpaper(
      id = "soft_sand",
      name = "Pearl Dune",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.SOFT_SAND,
      palette = listOf(Color(0xFF475569), Color(0xFF94A3B8), Color(0xFFE2E8F0)),
    ),
    BuiltInWallpaper(
      id = "desert_cactus",
      name = "Noon Cactus",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.DESERT_CACTUS,
      palette = listOf(Color(0xFF0E7490), Color(0xFF38BDF8), Color(0xFF4D7C0F)),
    ),
    BuiltInWallpaper(
      id = "temple_dawn",
      name = "Temple Sky",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.TEMPLE_DAWN,
      palette = listOf(Color(0xFF0F172A), Color(0xFF2563EB), Color(0xFF991B1B)),
    ),
    BuiltInWallpaper(
      id = "caravan_sunset",
      name = "Amber Trail",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.CARAVAN_SUNSET,
      palette = listOf(Color(0xFF7C2D12), Color(0xFFEA580C), Color(0xFFFDE047)),
    ),
    BuiltInWallpaper(
      id = "alpine_mirror",
      name = "Alpine Mirror",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.ALPINE_MIRROR,
      palette = listOf(Color(0xFF0F172A), Color(0xFF334155), Color(0xFF67E8F9)),
    ),
    BuiltInWallpaper(
      id = "emerald_forest",
      name = "Deep Canopy",
      kind = WallpaperKind.PROCEDURAL,
      proceduralArt = ProceduralArtType.EMERALD_FOREST,
      palette = listOf(Color(0xFF052E16), Color(0xFF14532D), Color(0xFF4ADE80)),
    ),
  )

data class LockWidgetSpec(
  val id: String,
  val title: String,
  val subtitle: String,
  val badgeNumber: Int? = null,
  val isWide: Boolean = false,
  val category: String = "status",
)

val LockWidgetCatalog =
  listOf(
    LockWidgetSpec("battery_wide", "86%", "Device battery", badgeNumber = 1, isWide = true),
    LockWidgetSpec("weather_wide", "29°", "Berawan • Max 32° Min 23°", badgeNumber = 2, isWide = true),
    LockWidgetSpec("rain_wide", "24/10 Sab", "Hujan lebat • Max 33° Min 24°", isWide = true),
    LockWidgetSpec("ring_40", "40", "Ring Index"),
    LockWidgetSpec("calendar_strip", "S M T W T F S", "18 19 20 21 22 23 24", isWide = true),
    LockWidgetSpec("weather_compact", "29°", "Berawan"),
    LockWidgetSpec("wind_speed", "4km/j", "Wind"),
    LockWidgetSpec("stand_up", "Stand up 40 times", "0/40", isWide = true),
    LockWidgetSpec("aqi_fair", "Fair", "63"),
    LockWidgetSpec("alarm_time", "21:50", "Alarm"),
    LockWidgetSpec("barometer", "1011", "hPa"),
    LockWidgetSpec("steps", "0", "Steps"),
    LockWidgetSpec("earbuds", "None", "Audio"),
    LockWidgetSpec("battery_ring", "78%", "Charge"),
    LockWidgetSpec("storage_mb", "0MB", "Cache"),
    LockWidgetSpec("cell_charges", "0", "Cell charges"),
    LockWidgetSpec("data_used", "42.5G", "Monthly"),
    LockWidgetSpec("data_left", "10/23 Jum", "Remaining this month", isWide = true),
    LockWidgetSpec("custom_img_1", "Custom Image 1", "Double-tap to pick", isWide = true, category = "image"),
    LockWidgetSpec("custom_img_2", "Custom Image 2", "Double-tap to pick", isWide = true, category = "image"),
    LockWidgetSpec("letter_x", "X", "Monogram"),
    LockWidgetSpec("letter_i", "i", "Monogram"),
    LockWidgetSpec("letter_a", "a", "Monogram"),
    LockWidgetSpec("letter_o", "o", "Monogram"),
    LockWidgetSpec("empty_1", "Empty", "Blank slot"),
  )

data class LockNotification(
  val id: String,
  val title: String,
  val body: String,
  val time: String,
  val isRecording: Boolean = false,
)

val DefaultNotifications =
  listOf(
    LockNotification(
      id = "rec_active",
      title = "Rekam Layar",
      body = "Sedang merekam layar...",
      time = "20.20",
      isRecording = true,
    ),
    LockNotification(
      id = "rec_saved",
      title = "Rekaman layar tersimpan",
      body = "Ketuk untuk lihat",
      time = "20.08",
      isRecording = false,
    ),
  )

enum class ControlCenterPopup {
  NONE,
  BRIGHTNESS,
  VOLUME,
  MEDIA,
}

data class ControlCenterState(
  val isOpen: Boolean = false,
  val wifiConnected: Boolean = true,
  val mobileDataOn: Boolean = false,
  val bluetoothOn: Boolean = false,
  val flashlightOn: Boolean = false,
  val brightness: Float = 0.72f,
  val volume: Float = 0.64f,
  val ringerVolume: Float = 0.78f,
  val alarmVolume: Float = 0.85f,
  val autoBrightness: Boolean = true,
  val darkMode: Boolean = true,
  val readingMode: Boolean = false,
  val ringerTimerSet: Boolean = false,
  val dndTimerSet: Boolean = false,
  val activePopup: ControlCenterPopup = ControlCenterPopup.NONE,
  val isPlaying: Boolean = true,
  val trackElapsedSec: Int = 104, // 01:44
  val trackDurationSec: Int = 202, // 03:22
  val quickActionStates: Map<String, Boolean> =
    mapOf(
      "home" to false,
      "airplane" to false,
      "silent" to false,
      "hotspot" to false,
      "battery_saver" to false,
      "lock_screen" to false,
      "sync" to false,
      "qr_scan" to false,
      "dark_tile" to true,
      "location" to true,
      "screen_record" to false,
      "nfc" to false,
      "bedtime" to false,
      "camera_quick" to false,
    ),
)

data class AquoraThemeConfig(
  // Theme Store Apply Targets
  val applyLockScreen: Boolean = true,
  val applyHomeScreen: Boolean = false,
  val applyIcons: Boolean = false,
  val applySystem: Boolean = true,
  val isFollowingCreator: Boolean = false,

  // WallpaperSettings
  val selectedWallpaperId: String = "hero_figure",
  val customWallpaperUri: String? = null,
  val homeWallpaperId: String = "monochrome_peak",
  val gravityWallpaper: Boolean = true,
  val gravityMode: String = "Translation",
  val depthOfFieldEffect: Boolean = true,
  val depthMode: DepthMode = DepthMode.BEHIND_SUBJECT,
  val wallpaperBlur: Boolean = false,
  val wallpaperDarkening: Boolean = false,
  val darkOverlayLevel: Float = 0.04f,
  val glassClarity: Int = 88, // 0 = Frosted Milky, 100 = Crystal Clear Liquid Glass
  val prismaticRefraction: Boolean = true,

  // TimeSettings
  val timeLinkage: Boolean = false,
  val superTimeStyle: Boolean = true,
  val showTimeDateSameLine: Boolean = false,
  val clockStyleId: Int = 0,
  val overallTimeHeight: Int = 693, // 420..900
  val timeOpacity: Int = 100, // 0..100
  val timeColorRed: Int = 228,
  val timeColorGreen: Int = 236,
  val timeColorBlue: Int = 250,

  // DateSettings
  val selectedDateFormatIndex: Int = 1,
  val dateFollowsTimeStyle: Boolean = false,
  val dateOpacity: Int = 255, // 0..255
  val dateColorRed: Int = 240,
  val dateColorGreen: Int = 244,
  val dateColorBlue: Int = 255,

  // WidgetSettings
  val widgetPosition: WidgetPosition = WidgetPosition.BOTTOM,
  val selectedWidgetIds: List<String> = listOf("battery_wide", "weather_wide"),
  val customWidgetImageUri1: String? = null,
  val customWidgetImageUri2: String? = null,

  // MoreSettings
  val autoStackNotifications: Boolean = false,
  val collapseIslandOnCamera: Boolean = true,
  val collapseIslandWithMusic: Boolean = true,
  val notificationBgDark: Boolean = true,
  val notificationTextLight: Boolean = true,
  val notificationBgOpacity: Int = 25,
  val fullScreenMusicStyle: MusicStyleMode = MusicStyleMode.PERSONALIZED,
  val optimizeTrackSwitching: Boolean = true,
  val disableFingerprintDuringMusic: Boolean = true,
  val bottomButtonGesture: BottomButtonGesture = BottomButtonGesture.LONG_PRESS,
  val bottomButtonBgDark: Boolean = true,
  val bottomButtonIconLight: Boolean = true,
  val bottomButtonBgOpacity: Int = 25,
  val smallBarGesture: SmallBarGesture = SmallBarGesture.SINGLE_TAP,
  val quickOpenCustomization: Boolean = true,
) {
  val timeColor: Color
    get() = Color(timeColorRed / 255f, timeColorGreen / 255f, timeColorBlue / 255f, timeOpacity / 100f)

  val dateColor: Color
    get() =
      if (dateFollowsTimeStyle) {
        Color(timeColorRed / 255f, timeColorGreen / 255f, timeColorBlue / 255f, dateOpacity / 255f)
      } else {
        Color(dateColorRed / 255f, dateColorGreen / 255f, dateColorBlue / 255f, dateOpacity / 255f)
      }

  val activeClockStyle: ClockFontStyle
    get() = ClockFontStyle.entries.getOrElse(clockStyleId) { ClockFontStyle.CONDENSED_LIGHT }

  val activeDateFormat: DateFormatOption
    get() = DateFormatOption.entries.firstOrNull { it.index == selectedDateFormatIndex } ?: DateFormatOption.OPT_1

  val activeWallpaper: BuiltInWallpaper
    get() {
      if (selectedWallpaperId == "custom_upload" && !customWallpaperUri.isNullOrBlank()) {
        return BuiltInWallpaper("custom_upload", "Custom Photo", WallpaperKind.USER_URI)
      }
      return BuiltInWallpaperCatalog.firstOrNull { it.id == selectedWallpaperId } ?: BuiltInWallpaperCatalog.first()
    }
}

val PresetSwatches =
  listOf(
    Color(0xFFF5F7FA),
    Color(0xFF0F172A),
    Color(0xFF3B82F6),
    Color(0xFFEF4444),
    Color(0xFFF59E0B),
    Color(0xFF10B981),
    Color(0xFF8B5CF6),
  )
