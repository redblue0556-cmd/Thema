package com.example.ui.components

import android.net.Uri
import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.model.BuiltInWallpaper
import com.example.model.ProceduralArtType
import com.example.model.WallpaperKind

@Composable
fun WallpaperLayer(
  wallpaper: BuiltInWallpaper,
  customUriString: String?,
  blurEnabled: Boolean,
  darkeningEnabled: Boolean,
  darkOverlayLevel: Float,
  parallaxOffset: Offset = Offset.Zero,
  modifier: Modifier = Modifier,
) {
  val blurMod =
    if (blurEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
      Modifier.blur(18.dp)
    } else {
      Modifier
    }

  Box(modifier = modifier.fillMaxSize()) {
    val artModifier = Modifier.fillMaxSize().then(blurMod)

    when (wallpaper.kind) {
      WallpaperKind.USER_URI -> {
        if (!customUriString.isNullOrBlank()) {
          AsyncImage(
            model = Uri.parse(customUriString),
            contentDescription = wallpaper.name,
            modifier = artModifier,
            contentScale = ContentScale.Crop,
          )
        } else {
          ProceduralWallpaperCanvas(ProceduralArtType.ALPINE_MIRROR, parallaxOffset, artModifier)
        }
      }
      WallpaperKind.DRAWABLE -> {
        Image(
          painter = painterResource(id = wallpaper.drawableRes),
          contentDescription = wallpaper.name,
          modifier = artModifier,
          contentScale = ContentScale.Crop,
        )
      }
      WallpaperKind.PROCEDURAL -> {
        ProceduralWallpaperCanvas(
          artType = wallpaper.proceduralArt ?: ProceduralArtType.OCEAN_CLIFF,
          parallaxOffset = parallaxOffset,
          modifier = artModifier,
        )
      }
    }

    // Fallback soft frosted veil for API < 31 when blur is enabled
    if (blurEnabled && Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
      Box(modifier = Modifier.fillMaxSize().background(Color(0x55121826)))
    }

    val effectiveDarkAlpha =
      (darkOverlayLevel.coerceIn(0f, 0.75f) + if (darkeningEnabled) 0.24f else 0f).coerceIn(0f, 0.82f)
    if (effectiveDarkAlpha > 0.01f) {
      Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = effectiveDarkAlpha)))
    }
  }
}

@Composable
fun ProceduralWallpaperCanvas(
  artType: ProceduralArtType,
  parallaxOffset: Offset = Offset.Zero,
  modifier: Modifier = Modifier,
) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val px = parallaxOffset.x
    val py = parallaxOffset.y

    when (artType) {
      ProceduralArtType.OCEAN_CLIFF -> {
        drawRect(
          brush =
            Brush.verticalGradient(
              listOf(Color(0xFF1B2347), Color(0xFF6B4C7B), Color(0xFFE39E8C), Color(0xFF1F2B47))
            )
        )
        drawCircle(
          brush = Brush.radialGradient(listOf(Color(0x88FDE68A), Color.Transparent)),
          radius = w * 0.45f,
          center = Offset(w * 0.55f + px, h * 0.52f + py),
        )
        drawMountainSilhouette(w, h, 0.56f, 0.30f, Color(0xFF141824), px * 0.6f)
        drawMountainSilhouette(w, h, 0.70f, 0.22f, Color(0xFF0A0D14), px)
      }
      ProceduralArtType.SKYSCRAPER -> {
        drawRect(
          brush = Brush.verticalGradient(listOf(Color(0xFF05070D), Color(0xFF111827), Color(0xFF1E293B)))
        )
        val centerX = w * 0.5f + px * 0.5f
        val path =
          Path().apply {
            moveTo(w * 0.1f, h)
            lineTo(centerX, h * 0.22f + py)
            lineTo(w * 0.9f, h)
            close()
          }
        drawPath(path, Color(0xFF0F172A))
        for (i in 1..14) {
          val y = h * (0.28f + i * 0.048f)
          val spread = (i / 15f) * w * 0.38f
          drawLine(
            color = Color(0xFFCBD5E1).copy(alpha = 0.65f),
            start = Offset(centerX - spread, y + 26f),
            end = Offset(centerX, y),
            strokeWidth = 2.5f,
          )
          drawLine(
            color = Color(0xFF64748B).copy(alpha = 0.55f),
            start = Offset(centerX, y),
            end = Offset(centerX + spread, y + 26f),
            strokeWidth = 2.5f,
          )
        }
      }
      ProceduralArtType.DESERT_TREE -> {
        drawRect(
          brush = Brush.verticalGradient(listOf(Color(0xFF1F2430), Color(0xFF645C68), Color(0xFFCBB195)))
        )
        drawRect(
          brush = Brush.verticalGradient(listOf(Color(0xFF8C7362), Color(0xFF3E342D))),
          topLeft = Offset(0f, h * 0.76f),
          size = Size(w, h * 0.24f),
        )
        // Minimal solitary silhouette tree
        val tx = w * 0.5f + px * 0.5f
        val baseY = h * 0.78f
        drawLine(Color(0xFF181414), Offset(tx, baseY), Offset(tx, baseY - h * 0.22f), strokeWidth = 7f)
        drawLine(Color(0xFF181414), Offset(tx, baseY - h * 0.14f), Offset(tx - w * 0.13f, baseY - h * 0.25f), strokeWidth = 4f)
        drawLine(Color(0xFF181414), Offset(tx, baseY - h * 0.16f), Offset(tx + w * 0.14f, baseY - h * 0.26f), strokeWidth = 4f)
      }
      ProceduralArtType.CANYON_ROCKS -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF182028), Color(0xFF5D6D7E), Color(0xFFD5B895))))
        drawMountainSilhouette(w, h, 0.52f, 0.34f, Color(0xFF4B3D36), px * 0.4f)
        drawMountainSilhouette(w, h, 0.68f, 0.25f, Color(0xFF282220), px * 0.8f)
      }
      ProceduralArtType.GOLDEN_DUNES -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF1E130C), Color(0xFF9A3412), Color(0xFFD97706))))
        drawWaveDune(w, h, 0.52f, Color(0xFFB45309), px * 0.5f)
        drawWaveDune(w, h, 0.68f, Color(0xFF78350F), px * 0.8f)
        drawWaveDune(w, h, 0.82f, Color(0xFF451A03), px)
      }
      ProceduralArtType.RED_MEADOW -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF0F2038), Color(0xFF275D7A), Color(0xFF7FA6C4))))
        drawRect(
          brush = Brush.verticalGradient(listOf(Color(0xFF2E5C3A), Color(0xFF183622))),
          topLeft = Offset(0f, h * 0.56f),
          size = Size(w, h * 0.44f),
        )
        for (i in 0..42) {
          val bx = ((i * 73) % 100) / 100f * w + px * 0.4f
          val by = h * (0.60f + ((i * 37) % 36) / 100f)
          drawCircle(Color(0xFFDC2626), radius = 4.5f, center = Offset(bx, by))
        }
      }
      ProceduralArtType.SOFT_SAND -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF334155), Color(0xFF94A3B8), Color(0xFFE2E8F0))))
        drawWaveDune(w, h, 0.54f, Color(0xFFCBD5E1), px * 0.5f)
        drawWaveDune(w, h, 0.72f, Color(0xFF64748B), px * 0.9f)
      }
      ProceduralArtType.DESERT_CACTUS -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF0E7490), Color(0xFF38BDF8), Color(0xFFBAE6FD))))
        val cx = w * 0.52f + px * 0.6f
        drawRoundRect(Color(0xFF4D7C0F), Offset(cx - w * 0.08f, h * 0.42f), Size(w * 0.16f, h * 0.6f), CornerRadius(40f, 40f))
        drawRoundRect(Color(0xFF65A30D), Offset(cx - w * 0.24f, h * 0.50f), Size(w * 0.14f, h * 0.24f), CornerRadius(32f, 32f))
        drawRoundRect(Color(0xFF3F6212), Offset(cx + w * 0.10f, h * 0.48f), Size(w * 0.14f, h * 0.26f), CornerRadius(32f, 32f))
      }
      ProceduralArtType.TEMPLE_DAWN -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF0A1628), Color(0xFF1D4ED8), Color(0xFF93C5FD))))
        val cx = w * 0.5f + px * 0.5f
        drawRect(Color(0xFF7F1D1D), Offset(cx - w * 0.26f, h * 0.66f), Size(w * 0.52f, h * 0.34f))
        drawMountainSilhouette(w, h, 0.56f, 0.16f, Color(0xFF1E293B), 0f)
        drawCircle(Color(0xFF991B1B), radius = w * 0.18f, center = Offset(cx, h * 0.64f))
      }
      ProceduralArtType.CARAVAN_SUNSET -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF451A03), Color(0xFFEA580C), Color(0xFFFACC15))))
        drawCircle(Color(0xFFFEF08A), radius = w * 0.14f, center = Offset(w * 0.5f + px * 0.4f, h * 0.46f))
        drawWaveDune(w, h, 0.66f, Color(0xFF7C2D12), px * 0.6f)
        drawWaveDune(w, h, 0.80f, Color(0xFF271206), px)
      }
      ProceduralArtType.ALPINE_MIRROR -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF080D1A), Color(0xFF1E293B), Color(0xFF334155))))
        drawCircle(
          brush = Brush.radialGradient(listOf(Color(0x5567E8F9), Color.Transparent)),
          radius = w * 0.55f,
          center = Offset(w * 0.5f + px * 0.4f, h * 0.48f),
        )
        drawMountainSilhouette(w, h, 0.48f, 0.34f, Color(0xFF0F172A), px * 0.5f)
        drawRect(
          brush = Brush.verticalGradient(listOf(Color(0xFF0F172A), Color(0xFF020617))),
          topLeft = Offset(0f, h * 0.72f),
          size = Size(w, h * 0.28f),
        )
      }
      ProceduralArtType.EMERALD_FOREST -> {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF021A0E), Color(0xFF064E3B), Color(0xFF047857))))
        for (i in 0..16) {
          val cx = (i / 16f) * w + px * 0.5f
          val cy = h * (0.35f + ((i * 23) % 50) / 100f)
          drawCircle(
            brush = Brush.radialGradient(listOf(Color(0x444ADE80), Color.Transparent)),
            radius = w * 0.22f,
            center = Offset(cx, cy),
          )
        }
      }
    }
  }
}

private fun DrawScope.drawMountainSilhouette(
  w: Float,
  h: Float,
  baseFraction: Float,
  peakHeight: Float,
  color: Color,
  shiftX: Float,
) {
  val baseY = h * baseFraction
  val path =
    Path().apply {
      moveTo(-40f, h)
      lineTo(-40f, baseY + h * 0.12f)
      lineTo(w * 0.24f + shiftX, baseY + h * 0.04f)
      lineTo(w * 0.50f + shiftX, baseY - h * peakHeight)
      lineTo(w * 0.78f + shiftX, baseY + h * 0.02f)
      lineTo(w + 40f, baseY + h * 0.10f)
      lineTo(w + 40f, h)
      close()
    }
  drawPath(path, color)
}

private fun DrawScope.drawWaveDune(
  w: Float,
  h: Float,
  startFraction: Float,
  color: Color,
  shiftX: Float,
) {
  val y0 = h * startFraction
  val path =
    Path().apply {
      moveTo(-40f, h)
      lineTo(-40f, y0)
      cubicTo(
        w * 0.30f + shiftX,
        y0 - h * 0.09f,
        w * 0.68f + shiftX,
        y0 + h * 0.08f,
        w + 40f,
        y0 - h * 0.03f,
      )
      lineTo(w + 40f, h)
      close()
    }
  drawPath(path, color)
}
