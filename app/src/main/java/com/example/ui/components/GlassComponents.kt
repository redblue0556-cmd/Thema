package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Colorize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PresetSwatches
import com.example.ui.theme.AquoraAmber
import com.example.ui.theme.AquoraCyan
import com.example.ui.theme.AquoraEmerald
import com.example.ui.theme.AquoraRose
import com.example.ui.theme.AquoraViolet
import com.example.ui.theme.HyperBlue
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.roundToInt

/**
 * Liquid-glass frosted container with subtle iridescent chromatic edge refraction
 * inspired by HyperOS Aquora glass and prism dispersion aesthetics.
 */
@Composable
fun LiquidGlassSurface(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 24.dp,
  fillAlpha: Float = 0.22f,
  fillColor: Color = Color(0xFF0E1526),
  prismaticRim: Boolean = true,
  clarity: Float = 0.88f,
  onClick: (() -> Unit)? = null,
  content: @Composable BoxScope.() -> Unit,
) {
  val shape: Shape = remember(cornerRadius) { RoundedCornerShape(cornerRadius) }
  val effectiveTintAlpha = (fillAlpha * (1.12f - clarity * 0.65f)).coerceIn(0.05f, 0.86f)

  val backgroundBrush =
    remember(clarity, fillColor, effectiveTintAlpha) {
      Brush.verticalGradient(
        colors =
          listOf(
            Color.White.copy(alpha = (0.18f + clarity * 0.06f).coerceAtMost(0.28f)),
            fillColor.copy(alpha = effectiveTintAlpha),
            Color.White.copy(alpha = 0.09f),
          )
      )
    }

  val borderBrush =
    remember(prismaticRim) {
      if (prismaticRim) {
        Brush.sweepGradient(
          colors =
            listOf(
              Color.White.copy(alpha = 0.72f),
              AquoraCyan.copy(alpha = 0.75f),
              AquoraViolet.copy(alpha = 0.58f),
              AquoraRose.copy(alpha = 0.50f),
              AquoraAmber.copy(alpha = 0.45f),
              AquoraEmerald.copy(alpha = 0.50f),
              Color.White.copy(alpha = 0.72f),
            )
        )
      } else {
        Brush.linearGradient(
          colors = listOf(Color.White.copy(alpha = 0.46f), Color.White.copy(alpha = 0.14f))
        )
      }
    }

  val baseMod =
    modifier
      .clip(shape)
      .background(brush = backgroundBrush)
      .drawWithCache {
        val radiusPx = cornerRadius.toPx()
        val corner = CornerRadius(radiusPx, radiusPx)
        val topSpecBrush =
          Brush.verticalGradient(
            colors = listOf(Color.White.copy(alpha = 0.26f), Color.Transparent),
            startY = 0f,
            endY = size.height * 0.42f,
          )
        val bottomCausticBrush =
          Brush.verticalGradient(
            colors = listOf(Color.Transparent, AquoraCyan.copy(alpha = 0.12f)),
            startY = size.height * 0.65f,
            endY = size.height,
          )
        val strokeStyle = Stroke(width = 1.35.dp.toPx())
        onDrawBehind {
          drawRoundRect(brush = topSpecBrush, cornerRadius = corner)
          drawRoundRect(brush = bottomCausticBrush, cornerRadius = corner)
          drawRoundRect(brush = borderBrush, cornerRadius = corner, style = strokeStyle)
        }
      }
      .let { m -> if (onClick != null) m.clickable(onClick = onClick) else m }

  Box(modifier = baseMod, content = content)
}

@Composable
fun HyperSwitch(
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
) {
  val trackColor by
    animateColorAsState(
      targetValue = if (checked) AquoraEmerald else Color(0xFF333846),
      animationSpec = spring(),
      label = "switch_track",
    )
  val thumbOffset by
    animateDpAsState(
      targetValue = if (checked) 22.dp else 2.dp,
      animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f),
      label = "switch_thumb",
    )

  Box(
    modifier =
      modifier
        .size(width = 48.dp, height = 28.dp)
        .clip(CircleShape)
        .background(trackColor)
        .clickable { onCheckedChange(!checked) }
        .padding(vertical = 2.dp),
    contentAlignment = Alignment.CenterStart,
  ) {
    Box(
      modifier =
        Modifier.offset(x = thumbOffset)
          .size(24.dp)
          .clip(CircleShape)
          .background(Color.White)
    )
  }
}

@Composable
fun HyperSettingsCard(
  modifier: Modifier = Modifier,
  content: @Composable () -> Unit,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(22.dp),
    color = ObsidianCard,
    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.07f)),
  ) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
      content()
    }
  }
}

@Composable
fun HyperToggleRow(
  title: String,
  subtitle: String? = null,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .clickable { onCheckedChange(!checked) }
        .padding(vertical = 6.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = TextPrimary,
        fontWeight = FontWeight.Medium,
      )
      if (!subtitle.isNullOrBlank()) {
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = TextSecondary,
          fontSize = 12.sp,
        )
      }
    }
    HyperSwitch(checked = checked, onCheckedChange = onCheckedChange)
  }
}

@Composable
fun HyperValueSliderRow(
  label: String,
  valueText: String,
  value: Float,
  valueRange: ClosedFloatingPointRange<Float>,
  onValueChange: (Float) -> Unit,
  activeColor: Color = AquoraEmerald,
) {
  Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(label, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
      Text(
        text = valueText,
        style = MaterialTheme.typography.labelMedium,
        color = activeColor,
        fontWeight = FontWeight.SemiBold,
      )
    }
    Slider(
      value = value,
      onValueChange = onValueChange,
      valueRange = valueRange,
      colors =
        SliderDefaults.colors(
          thumbColor = Color.White,
          activeTrackColor = activeColor,
          inactiveTrackColor = Color(0xFF2B303D),
        ),
    )
  }
}

@Composable
fun RgbColorSection(
  red: Int,
  green: Int,
  blue: Int,
  onColorChange: (Int, Int, Int) -> Unit,
) {
  val currentColor = Color(red / 255f, green / 255f, blue / 255f)
  val hex = String.format("#%02X%02X%02X", red.coerceIn(0, 255), green.coerceIn(0, 255), blue.coerceIn(0, 255))

  Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      PresetSwatches.forEach { swatch ->
        val sr = (swatch.red * 255).roundToInt()
        val sg = (swatch.green * 255).roundToInt()
        val sb = (swatch.blue * 255).roundToInt()
        val selected = kotlin.math.abs(sr - red) < 12 && kotlin.math.abs(sg - green) < 12 && kotlin.math.abs(sb - blue) < 12
        Box(
          modifier =
            Modifier.size(34.dp)
              .clip(CircleShape)
              .background(swatch)
              .border(
                width = if (selected) 2.5.dp else 1.dp,
                color = if (selected) HyperBlue else Color.White.copy(alpha = 0.3f),
                shape = CircleShape,
              )
              .clickable { onColorChange(sr, sg, sb) }
        )
      }
      Box(
        modifier =
          Modifier.size(34.dp)
            .clip(CircleShape)
            .background(currentColor)
            .border(1.5.dp, Color.White.copy(alpha = 0.65f), CircleShape),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Rounded.Colorize,
          contentDescription = "Custom color $hex",
          tint = if ((red * 0.299 + green * 0.587 + blue * 0.114) > 150) Color.Black else Color.White,
          modifier = Modifier.size(16.dp),
        )
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text("Live RGB", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
      Text(
        text = "$hex  •  RGB($red, $green, $blue)",
        style = MaterialTheme.typography.labelMedium,
        color = AquoraCyan,
        fontWeight = FontWeight.SemiBold,
      )
    }

    HyperValueSliderRow(
      label = "Red",
      valueText = red.toString(),
      value = red.toFloat(),
      valueRange = 0f..255f,
      onValueChange = { onColorChange(it.roundToInt(), green, blue) },
      activeColor = Color(0xFFEF4444),
    )
    HyperValueSliderRow(
      label = "Green",
      valueText = green.toString(),
      value = green.toFloat(),
      valueRange = 0f..255f,
      onValueChange = { onColorChange(red, it.roundToInt(), blue) },
      activeColor = AquoraEmerald,
    )
    HyperValueSliderRow(
      label = "Blue",
      valueText = blue.toString(),
      value = blue.toFloat(),
      valueRange = 0f..255f,
      onValueChange = { onColorChange(red, green, it.roundToInt()) },
      activeColor = HyperBlue,
    )
  }
}
