package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AquoraThemeConfig
import com.example.model.BottomButtonGesture
import com.example.model.DepthMode
import com.example.model.MusicStyleMode
import com.example.model.SmallBarGesture
import com.example.model.WidgetPosition
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.aquoraDataStore: DataStore<Preferences> by preferencesDataStore(name = "aquora_theme_prefs")

class AquoraPreferencesRepository(private val context: Context) {
  private object Keys {
    val FOLLOWING_CREATOR = booleanPreferencesKey("following_creator")
    val SELECTED_WALLPAPER = stringPreferencesKey("selected_wallpaper_id")
    val CUSTOM_WALLPAPER_URI = stringPreferencesKey("custom_wallpaper_uri")
    val GRAVITY_WALLPAPER = booleanPreferencesKey("gravity_wallpaper")
    val DEPTH_EFFECT = booleanPreferencesKey("depth_of_field")
    val DEPTH_MODE = stringPreferencesKey("depth_mode")
    val WALLPAPER_BLUR = booleanPreferencesKey("wallpaper_blur")
    val WALLPAPER_DARKENING = booleanPreferencesKey("wallpaper_darkening")
    val DARK_OVERLAY = floatPreferencesKey("dark_overlay")
    val GLASS_CLARITY = intPreferencesKey("glass_clarity")
    val PRISMATIC_REFRACTION = booleanPreferencesKey("prismatic_refraction")
    val TIME_LINKAGE = booleanPreferencesKey("time_linkage")
    val SUPER_TIME_STYLE = booleanPreferencesKey("super_time_style")
    val TIME_DATE_SAME_LINE = booleanPreferencesKey("time_date_same_line")
    val CLOCK_STYLE_ID = intPreferencesKey("clock_style_id")
    val OVERALL_TIME_HEIGHT = intPreferencesKey("overall_time_height")
    val TIME_OPACITY = intPreferencesKey("time_opacity")
    val TIME_R = intPreferencesKey("time_r")
    val TIME_G = intPreferencesKey("time_g")
    val TIME_B = intPreferencesKey("time_b")
    val DATE_FORMAT_INDEX = intPreferencesKey("date_format_index")
    val DATE_FOLLOWS_TIME = booleanPreferencesKey("date_follows_time")
    val DATE_OPACITY = intPreferencesKey("date_opacity")
    val DATE_R = intPreferencesKey("date_r")
    val DATE_G = intPreferencesKey("date_g")
    val DATE_B = intPreferencesKey("date_b")
    val WIDGET_POSITION = stringPreferencesKey("widget_position")
    val SELECTED_WIDGETS = stringPreferencesKey("selected_widgets")
    val AUTO_STACK_NOTIFS = booleanPreferencesKey("auto_stack_notifs")
    val NOTIF_OPACITY = intPreferencesKey("notif_opacity")
  }

  val configFlow: Flow<AquoraThemeConfig> =
    context.aquoraDataStore.data.map { prefs ->
      val defaults = AquoraThemeConfig()
      val widgetsCsv = prefs[Keys.SELECTED_WIDGETS]
      val widgets =
        if (!widgetsCsv.isNullOrBlank()) {
          widgetsCsv.split(",").filter { it.isNotBlank() }
        } else {
          defaults.selectedWidgetIds
        }

      AquoraThemeConfig(
        isFollowingCreator = prefs[Keys.FOLLOWING_CREATOR] ?: defaults.isFollowingCreator,
        selectedWallpaperId = prefs[Keys.SELECTED_WALLPAPER] ?: defaults.selectedWallpaperId,
        customWallpaperUri = prefs[Keys.CUSTOM_WALLPAPER_URI],
        gravityWallpaper = prefs[Keys.GRAVITY_WALLPAPER] ?: defaults.gravityWallpaper,
        depthOfFieldEffect = prefs[Keys.DEPTH_EFFECT] ?: defaults.depthOfFieldEffect,
        depthMode =
          prefs[Keys.DEPTH_MODE]?.let { name -> DepthMode.entries.firstOrNull { it.name == name } }
            ?: defaults.depthMode,
        wallpaperBlur = prefs[Keys.WALLPAPER_BLUR] ?: defaults.wallpaperBlur,
        wallpaperDarkening = prefs[Keys.WALLPAPER_DARKENING] ?: defaults.wallpaperDarkening,
        darkOverlayLevel = prefs[Keys.DARK_OVERLAY] ?: defaults.darkOverlayLevel,
        glassClarity = prefs[Keys.GLASS_CLARITY] ?: defaults.glassClarity,
        prismaticRefraction = prefs[Keys.PRISMATIC_REFRACTION] ?: defaults.prismaticRefraction,
        timeLinkage = prefs[Keys.TIME_LINKAGE] ?: defaults.timeLinkage,
        superTimeStyle = prefs[Keys.SUPER_TIME_STYLE] ?: defaults.superTimeStyle,
        showTimeDateSameLine = prefs[Keys.TIME_DATE_SAME_LINE] ?: defaults.showTimeDateSameLine,
        clockStyleId = prefs[Keys.CLOCK_STYLE_ID] ?: defaults.clockStyleId,
        overallTimeHeight = prefs[Keys.OVERALL_TIME_HEIGHT] ?: defaults.overallTimeHeight,
        timeOpacity = prefs[Keys.TIME_OPACITY] ?: defaults.timeOpacity,
        timeColorRed = prefs[Keys.TIME_R] ?: defaults.timeColorRed,
        timeColorGreen = prefs[Keys.TIME_G] ?: defaults.timeColorGreen,
        timeColorBlue = prefs[Keys.TIME_B] ?: defaults.timeColorBlue,
        selectedDateFormatIndex = prefs[Keys.DATE_FORMAT_INDEX] ?: defaults.selectedDateFormatIndex,
        dateFollowsTimeStyle = prefs[Keys.DATE_FOLLOWS_TIME] ?: defaults.dateFollowsTimeStyle,
        dateOpacity = prefs[Keys.DATE_OPACITY] ?: defaults.dateOpacity,
        dateColorRed = prefs[Keys.DATE_R] ?: defaults.dateColorRed,
        dateColorGreen = prefs[Keys.DATE_G] ?: defaults.dateColorGreen,
        dateColorBlue = prefs[Keys.DATE_B] ?: defaults.dateColorBlue,
        widgetPosition =
          prefs[Keys.WIDGET_POSITION]?.let { pos ->
            WidgetPosition.entries.firstOrNull { it.name == pos }
          } ?: defaults.widgetPosition,
        selectedWidgetIds = widgets,
        autoStackNotifications = prefs[Keys.AUTO_STACK_NOTIFS] ?: defaults.autoStackNotifications,
        notificationBgOpacity = prefs[Keys.NOTIF_OPACITY] ?: defaults.notificationBgOpacity,
      )
    }

  suspend fun saveConfig(config: AquoraThemeConfig) {
    context.aquoraDataStore.edit { prefs ->
      prefs[Keys.FOLLOWING_CREATOR] = config.isFollowingCreator
      prefs[Keys.SELECTED_WALLPAPER] = config.selectedWallpaperId
      if (config.customWallpaperUri != null) {
        prefs[Keys.CUSTOM_WALLPAPER_URI] = config.customWallpaperUri
      } else {
        prefs.remove(Keys.CUSTOM_WALLPAPER_URI)
      }
      prefs[Keys.GRAVITY_WALLPAPER] = config.gravityWallpaper
      prefs[Keys.DEPTH_EFFECT] = config.depthOfFieldEffect
      prefs[Keys.DEPTH_MODE] = config.depthMode.name
      prefs[Keys.WALLPAPER_BLUR] = config.wallpaperBlur
      prefs[Keys.WALLPAPER_DARKENING] = config.wallpaperDarkening
      prefs[Keys.DARK_OVERLAY] = config.darkOverlayLevel
      prefs[Keys.GLASS_CLARITY] = config.glassClarity
      prefs[Keys.PRISMATIC_REFRACTION] = config.prismaticRefraction
      prefs[Keys.TIME_LINKAGE] = config.timeLinkage
      prefs[Keys.SUPER_TIME_STYLE] = config.superTimeStyle
      prefs[Keys.TIME_DATE_SAME_LINE] = config.showTimeDateSameLine
      prefs[Keys.CLOCK_STYLE_ID] = config.clockStyleId
      prefs[Keys.OVERALL_TIME_HEIGHT] = config.overallTimeHeight
      prefs[Keys.TIME_OPACITY] = config.timeOpacity
      prefs[Keys.TIME_R] = config.timeColorRed
      prefs[Keys.TIME_G] = config.timeColorGreen
      prefs[Keys.TIME_B] = config.timeColorBlue
      prefs[Keys.DATE_FORMAT_INDEX] = config.selectedDateFormatIndex
      prefs[Keys.DATE_FOLLOWS_TIME] = config.dateFollowsTimeStyle
      prefs[Keys.DATE_OPACITY] = config.dateOpacity
      prefs[Keys.DATE_R] = config.dateColorRed
      prefs[Keys.DATE_G] = config.dateColorGreen
      prefs[Keys.DATE_B] = config.dateColorBlue
      prefs[Keys.WIDGET_POSITION] = config.widgetPosition.name
      prefs[Keys.SELECTED_WIDGETS] = config.selectedWidgetIds.joinToString(",")
      prefs[Keys.AUTO_STACK_NOTIFS] = config.autoStackNotifications
      prefs[Keys.NOTIF_OPACITY] = config.notificationBgOpacity
    }
  }
}
