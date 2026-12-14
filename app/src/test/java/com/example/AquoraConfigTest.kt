package com.example

import com.example.model.AquoraThemeConfig
import com.example.model.BuiltInWallpaperCatalog
import com.example.model.ClockFontStyle
import com.example.model.ControlCenterState
import com.example.model.DateFormatOption
import com.example.model.LockWidgetCatalog
import com.example.model.WidgetPosition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AquoraConfigTest {
  @Test
  fun defaultConfig_hasValidCatalogDefaults() {
    val config = AquoraThemeConfig()
    assertEquals("hero_figure", config.selectedWallpaperId)
    assertEquals(693, config.overallTimeHeight)
    assertEquals(100, config.timeOpacity)
    assertEquals(DateFormatOption.OPT_1, config.activeDateFormat)
    assertEquals(ClockFontStyle.CONDENSED_LIGHT, config.activeClockStyle)
    assertEquals(WidgetPosition.BOTTOM, config.widgetPosition)
    assertTrue(BuiltInWallpaperCatalog.size >= 12)
    assertTrue(LockWidgetCatalog.size >= 20)
  }

  @Test
  fun dateFollowsTimeStyle_syncsColorChannels() {
    val config =
      AquoraThemeConfig(
        dateFollowsTimeStyle = true,
        timeColorRed = 59,
        timeColorGreen = 105,
        timeColorBlue = 255,
        dateOpacity = 255,
      )
    assertEquals(59f / 255f, config.dateColor.red, 0.01f)
    assertEquals(105f / 255f, config.dateColor.green, 0.01f)
    assertEquals(255f / 255f, config.dateColor.blue, 0.01f)
  }

  @Test
  fun controlCenterDefaults_matchAquoraSpec() {
    val cc = ControlCenterState()
    assertTrue(cc.wifiConnected)
    assertFalse(cc.mobileDataOn)
    assertFalse(cc.bluetoothOn)
    assertFalse(cc.flashlightOn)
    assertTrue(cc.isPlaying)
    assertEquals(104, cc.trackElapsedSec)
    assertEquals(202, cc.trackDurationSec)
  }
}
