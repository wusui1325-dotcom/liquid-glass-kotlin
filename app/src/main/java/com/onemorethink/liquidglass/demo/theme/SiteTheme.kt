package com.onemorethink.liquidglass.demo.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.onemorethink.liquidglass.engine.LocalGlassIsDark
import com.onemorethink.liquidglass.engine.LocalGlassSurfaceColor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min

/**
 * Selectable showcase stage backdrop themes so users can inspect Liquid Glass refraction,
 * chromatic dispersion, frost blur, and edge caustics across diverse scenes.
 */
enum class StageBackdropStyle(val label: String) {
    Grid("Grid"),
    Aurora("Aurora"),
    Prism("Prism"),
    Botanical("Botanical"),
    Minimal("Minimal"),
}

val LocalStageBackdrop = compositionLocalOf { StageBackdropStyle.Grid }

/**
 * Exact 1:1 light and dark design tokens ported from `src/styles.css` in liquidglass.onemorethink.dev.
 */
data class SitePalette(
    val isDark: Boolean,
    val background: Color,
    val foreground: Color,
    val muted: Color,
    val mutedForeground: Color,
    val faint: Color,
    val border: Color,
    val borderStrong: Color,
    val stage: Color,
    val code: Color,
    val surface: Color,
    val brand: Color,
    val ring: Color,
    val rail: Color,
    val node: Color,
    val kindNew: Color,
    val kindImproved: Color,
    val kindFixed: Color,
    val kindRemoved: Color,
)

object SitePalettes {
    val Light = SitePalette(
        isDark = false,
        background = Color(0xFFFBFBFC),
        foreground = Color(0xFF0B0B0C),
        muted = Color(0xFFF3F3F5),
        mutedForeground = Color(0xFF66666E),
        faint = Color(0xFF6E6E75),
        border = Color(0x14000000),
        borderStrong = Color(0x24000000),
        stage = Color(0xFFECECEE),
        code = Color(0xFFF6F6F7),
        surface = Color(0xFFFFFFFF),
        brand = Color(0xFF3291FF),
        ring = Color(0xFF2788F5),
        rail = Color(0x130A1428),
        node = Color(0x330A1428),
        kindNew = Color(0xFF007044),
        kindImproved = Color(0xFF1B5BCC),
        kindFixed = Color(0xFF954F00),
        kindRemoved = Color(0xFFB4234A),
    )

    val Dark = SitePalette(
        isDark = true,
        background = Color(0xFF08090A),
        foreground = Color(0xFFF4F4F5),
        muted = Color(0xFF131416),
        mutedForeground = Color(0xFF8E8F98),
        faint = Color(0xFF7C7D85),
        border = Color(0x13FFFFFF),
        borderStrong = Color(0x24FFFFFF),
        stage = Color(0xFF121315),
        code = Color(0xFF0D0E10),
        surface = Color(0xFF0D0E10),
        brand = Color(0xFF3291FF),
        ring = Color(0xFF3291FF),
        rail = Color(0x14DCE6FF),
        node = Color(0x3DDCE6FF),
        kindNew = Color(0xFF4FD6A0),
        kindImproved = Color(0xFF7CB0FF),
        kindFixed = Color(0xFFF2C27B),
        kindRemoved = Color(0xFFF58AA6),
    )
}

val LocalSitePalette = compositionLocalOf { SitePalettes.Light }

@Composable
fun LiquidGlassSiteTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val palette = if (darkTheme) SitePalettes.Dark else SitePalettes.Light
    CompositionLocalProvider(
        LocalSitePalette provides palette,
        LocalGlassIsDark provides darkTheme,
        LocalGlassSurfaceColor provides palette.stage,
        content = content,
    )
}

/** 7x7dp architectural corner rivet matching `.rivet` in `src/styles.css`. */
@Composable
fun SiteRivet(modifier: Modifier = Modifier) {
    val p = LocalSitePalette.current
    Box(
        modifier = modifier
            .size(7.dp)
            .background(p.background, RoundedCornerShape(2.dp))
            .border(1.dp, p.node, RoundedCornerShape(2.dp)),
    )
}

private class GridSegment(
    val x0: Float,
    val y0: Float,
    val x1: Float,
    val y1: Float,
    val color: Color,
)

/**
 * Exact 1:1 architectural fine grid (`COLS = 13, ROWS = 7`, 40dp cells, radial fade `(1 - d) / 0.45`)
 * displayed behind clear glass components in `/docs` so every rim visibly bends the grid lines!
 *
 * Performance: uses `Modifier.drawWithCache` so geometry, radial fade weights, and Brushes are
 * precomputed ONCE per `(size, isDark, style)` with zero per-frame `hypot()` or `Brush` allocations.
 * Automatically honors [LocalStageBackdrop] so users can preview glass optics over 5 rich backdrops.
 */
@Composable
fun FineArchitecturalGrid(
    modifier: Modifier = Modifier,
    cols: Int = 13,
    rows: Int = 7,
    cellSizeDp: Float = 40f,
    styleOverride: StageBackdropStyle? = null,
) {
    val palette = LocalSitePalette.current
    val style = styleOverride ?: LocalStageBackdrop.current
    val isDark = palette.isDark
    val baseLineColor = if (isDark) Color.White else Color.Black

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawWithCache {
                val strokePx = 1f * density
                val w = size.width
                val h = size.height

                // Precompute architectural grid segments once per size/theme/style
                val segments = if (style == StageBackdropStyle.Grid || style == StageBackdropStyle.Aurora) {
                    val cellPx = cellSizeDp * density
                    val gridW = cols * cellPx
                    val gridH = rows * cellPx
                    val startX = (w - gridW) / 2f
                    val startY = (h - gridH) / 2f
                    val lineAlphaScale = if (style == StageBackdropStyle.Aurora) 0.08f else 0.11f
                    ArrayList<GridSegment>(rows * cols * 2).apply {
                        for (r in 0 until rows) {
                            for (c in 0 until cols) {
                                val dist = hypot(
                                    (c - (cols - 1) / 2f) / (cols / 2f),
                                    (r - (rows - 1) / 2f) / (rows / 2f),
                                )
                                val fade = min(1f, max(0f, (1f - dist) / 0.45f))
                                if (fade <= 0.01f) continue
                                val col = baseLineColor.copy(alpha = lineAlphaScale * fade)
                                val x0 = startX + c * cellPx
                                val y0 = startY + r * cellPx
                                add(GridSegment(x0, y0, x0 + cellPx, y0, col))
                                add(GridSegment(x0, y0, x0, y0 + cellPx, col))
                            }
                        }
                    }
                } else {
                    emptyList()
                }

                // Precompute stylized backdrop brushes once per size/theme/style
                val auroraBrushA = if (style == StageBackdropStyle.Aurora) {
                    Brush.radialGradient(
                        colors = listOf(
                            Color(if (isDark) 0xFF3B82F6 else 0xFF60A5FA).copy(alpha = if (isDark) 0.42f else 0.36f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.24f, h * 0.28f),
                        radius = max(w, h) * 0.58f,
                    )
                } else null
                val auroraBrushB = if (style == StageBackdropStyle.Aurora) {
                    Brush.radialGradient(
                        colors = listOf(
                            Color(if (isDark) 0xFFEC4899 else 0xFFF472B6).copy(alpha = if (isDark) 0.36f else 0.30f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.78f, h * 0.68f),
                        radius = max(w, h) * 0.55f,
                    )
                } else null
                val auroraBrushC = if (style == StageBackdropStyle.Aurora) {
                    Brush.radialGradient(
                        colors = listOf(
                            Color(if (isDark) 0xFF06B6D4 else 0xFF34D399).copy(alpha = if (isDark) 0.28f else 0.26f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.65f, h * 0.20f),
                        radius = max(w, h) * 0.48f,
                    )
                } else null

                val botBrushA = if (style == StageBackdropStyle.Botanical) {
                    Brush.radialGradient(
                        colors = listOf(
                            Color(if (isDark) 0xFF059669 else 0xFF34D399).copy(alpha = if (isDark) 0.45f else 0.35f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.26f, h * 0.72f),
                        radius = max(w, h) * 0.62f,
                    )
                } else null
                val botBrushB = if (style == StageBackdropStyle.Botanical) {
                    Brush.radialGradient(
                        colors = listOf(
                            Color(if (isDark) 0xFFD97706 else 0xFFFBBF24).copy(alpha = if (isDark) 0.38f else 0.34f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.76f, h * 0.26f),
                        radius = max(w, h) * 0.56f,
                    )
                } else null

                val minimalBrush = if (style == StageBackdropStyle.Minimal) {
                    Brush.radialGradient(
                        colors = listOf(
                            (if (isDark) Color.White else Color.Black).copy(alpha = 0.045f),
                            Color.Transparent,
                        ),
                        center = Offset(w * 0.5f, h * 0.5f),
                        radius = max(w, h) * 0.62f,
                    )
                } else null

                val prismColors = listOf(
                    Color(0xFFEF4444),
                    Color(0xFFF59E0B),
                    Color(0xFF10B981),
                    Color(0xFF3B82F6),
                    Color(0xFF8B5CF6),
                    Color(0xFFEC4899),
                )

                onDrawBehind {
                    when (style) {
                        StageBackdropStyle.Grid -> {
                            for (i in segments.indices) {
                                val s = segments[i]
                                drawLine(s.color, Offset(s.x0, s.y0), Offset(s.x1, s.y1), strokeWidth = strokePx)
                            }
                        }
                        StageBackdropStyle.Aurora -> {
                            auroraBrushA?.let { drawRect(it) }
                            auroraBrushB?.let { drawRect(it) }
                            auroraBrushC?.let { drawRect(it) }
                            for (i in segments.indices) {
                                val s = segments[i]
                                drawLine(s.color, Offset(s.x0, s.y0), Offset(s.x1, s.y1), strokeWidth = strokePx)
                            }
                        }
                        StageBackdropStyle.Prism -> {
                            val stripeW = max(24f * density, w / 10f)
                            val count = ((w / stripeW).toInt() + 2).coerceAtLeast(6)
                            val alpha = if (isDark) 0.24f else 0.20f
                            for (i in 0 until count) {
                                val col = prismColors[i % prismColors.size].copy(alpha = alpha)
                                drawRect(
                                    color = col,
                                    topLeft = Offset(i * stripeW, 0f),
                                    size = Size(stripeW * 0.62f, h),
                                )
                            }
                            // Fine horizontal optical calibration lines
                            val hStep = 28f * density
                            var y = hStep
                            val hCol = baseLineColor.copy(alpha = 0.09f)
                            while (y < h) {
                                drawLine(hCol, Offset(0f, y), Offset(w, y), strokeWidth = strokePx)
                                y += hStep
                            }
                        }
                        StageBackdropStyle.Botanical -> {
                            botBrushA?.let { drawRect(it) }
                            botBrushB?.let { drawRect(it) }
                            // Soft diagonal light ribs
                            val step = 36f * density
                            val ribCol = baseLineColor.copy(alpha = 0.06f)
                            var x = -h
                            while (x < w + h) {
                                drawLine(ribCol, Offset(x, 0f), Offset(x + h * 0.6f, h), strokeWidth = strokePx)
                                x += step
                            }
                        }
                        StageBackdropStyle.Minimal -> {
                            minimalBrush?.let { drawRect(it) }
                        }
                    }
                }
            },
    )
}
