package com.onemorethink.liquidglass.demo.chrome

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.SiteRivet
import com.onemorethink.liquidglass.effects.LocalGlassSweep
import com.onemorethink.liquidglass.effects.SweepFrom
import com.onemorethink.liquidglass.effects.SweepTune
import com.onemorethink.liquidglass.engine.GlassTempo
import com.onemorethink.liquidglass.engine.LocalGlassReducedMotion

/**
 * Top marquee banner matching `gaza-band.tsx` on the Landing page (`36dp` height, repeating
 * `"Save Children"` separated by 4dp dots, progressive fade at both ends).
 * Automatically rests statically when `LocalGlassReducedMotion` is enabled.
 */
@Composable
fun GazaBand(modifier: Modifier = Modifier) {
    val palette = LocalSitePalette.current
    val reducedMotion = LocalGlassReducedMotion.current
    val shift = if (reducedMotion) {
        0f
    } else {
        val inf = rememberInfiniteTransition(label = "gazaBand")
        inf.animateFloat(
            initialValue = 0f,
            targetValue = -1f,
            animationSpec = infiniteRepeatable(tween(26000, easing = LinearEasing), RepeatMode.Restart),
            label = "gazaShift",
        ).value
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .background(palette.background)
            .border(width = 0.5.dp, color = palette.rail)
            .clipToBounds(),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            modifier = Modifier.graphicsLayer { translationX = shift * 760.dp.toPx() },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(18) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Save Children",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.foreground,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        maxLines = 1,
                    )
                    Box(
                        modifier = Modifier
                            .size(4.dp)
                            .clip(CircleShape)
                            .background(palette.faint),
                    )
                }
            }
        }
        // Left & right progressive edge fades
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .width(52.dp)
                .background(Brush.horizontalGradient(listOf(palette.background, Color.Transparent))),
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(52.dp)
                .background(Brush.horizontalGradient(listOf(Color.Transparent, palette.background))),
        )
    }
}

/**
 * Sticky site header matching `src/site/header.tsx`:
 * - Liquid Glass wordmark + `v3.4 Beta` (collapses gracefully to logo mark on compact/large-font screens)
 * - Centered navigation pill dock (`Home`, `Components`)
 * - Tempo toggle + ThemeToggle button wired directly to `SweepTune.themeTurn`!
 */
@Composable
fun SiteHeader(
    currentTab: String, // "home" or "components"
    onNavigateHome: () -> Unit,
    onNavigateComponents: () -> Unit,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    tempo: GlassTempo,
    onToggleTempo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSitePalette.current
    val sweep = LocalGlassSweep.current
    val config = LocalConfiguration.current
    val fontScale = LocalDensity.current.fontScale
    val compactBrand = config.screenWidthDp < 380 || fontScale >= 1.15f
    var themeBtnCenter by remember { mutableStateOf(Offset.Zero) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(palette.background.copy(alpha = 0.92f))
            .displayCutoutPadding(),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 1240.dp)
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 16.dp),
        ) {
            // Left: Liquid Glass Wordmark + v3.4 Beta
            Row(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clickable(onClick = onNavigateHome),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                LiquidGlassMark(color = palette.foreground)
                if (!compactBrand) {
                    Column {
                        Text(
                            text = "Liquid Glass",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.4).sp,
                            color = palette.foreground,
                            lineHeight = 14.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "v3.4 Beta",
                            fontSize = 10.sp,
                            color = palette.faint,
                            lineHeight = 11.sp,
                            maxLines = 1,
                        )
                    }
                }
            }

            // Center: Pill navigation dock
            Row(
                modifier = Modifier
                    .align(Alignment.Center)
                    .clip(RoundedCornerShape(999.dp))
                    .background(palette.surface.copy(alpha = 0.8f))
                    .border(1.dp, palette.border, RoundedCornerShape(999.dp))
                    .padding(3.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DockTab("Home", active = currentTab == "home", onClick = onNavigateHome)
                DockTab("Components", active = currentTab == "components", onClick = onNavigateComponents)
            }

            // Right: Quick Tempo + Theme Toggle (triggers 1:1 Band sweep transition!)
            Row(
                modifier = Modifier.align(Alignment.CenterEnd),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(if (tempo == GlassTempo.Quick) Color(0xFFFF9500).copy(alpha = 0.16f) else Color.Transparent)
                        .clickable(onClick = onToggleTempo),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Speed,
                        contentDescription = "Toggle Quick Tempo",
                        tint = if (tempo == GlassTempo.Quick) Color(0xFFFF9500) else palette.mutedForeground,
                        modifier = Modifier.size(18.dp),
                    )
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .onGloballyPositioned { c ->
                            val p = c.positionInRoot()
                            themeBtnCenter = Offset(p.x + c.size.width / 2f, p.y + c.size.height / 2f)
                        }
                        .clickable {
                            if (sweep != null) {
                                sweep.sweep(
                                    from = SweepFrom.Top,
                                    originPx = themeBtnCenter,
                                    tune = SweepTune.themeTurn(toDark = !isDark),
                                    onChange = onToggleTheme,
                                )
                            } else {
                                onToggleTheme()
                            }
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = if (isDark) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,
                        contentDescription = "Toggle theme",
                        tint = palette.mutedForeground,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
        // Bottom rail divider
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(1.dp)
                .background(palette.rail),
        )
    }
}

@Composable
private fun DockTab(label: String, active: Boolean, onClick: () -> Unit) {
    val palette = LocalSitePalette.current
    Box(
        modifier = Modifier
            .height(28.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(if (active) palette.muted else Color.Transparent)
            .then(if (active) Modifier.border(1.dp, palette.border, RoundedCornerShape(999.dp)) else Modifier)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
            color = if (active) palette.foreground else palette.mutedForeground,
        )
    }
}

@Composable
private fun LiquidGlassMark(color: Color) {
    Canvas(modifier = Modifier.size(22.dp)) {
        val w = size.width
        val h = size.height
        // Stylized droplet/lens mark inspired by OneMoreThink hand/glass emblem
        drawCircle(color = color.copy(alpha = 0.14f), radius = w * 0.46f, center = Offset(w * 0.5f, h * 0.5f))
        drawCircle(color = color, radius = w * 0.24f, center = Offset(w * 0.44f, h * 0.56f))
        drawCircle(color = color, radius = w * 0.13f, center = Offset(w * 0.72f, h * 0.30f))
    }
}

/** Architectural framed section with 1dp top rail & corner rivets matching `FrameSection` in `chrome.tsx`. */
@Composable
fun FrameSection(
    modifier: Modifier = Modifier,
    showTopBorder: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val palette = LocalSitePalette.current
    Box(modifier = modifier.fillMaxWidth()) {
        if (showTopBorder) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(palette.rail),
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .border(width = 0.5.dp, color = palette.rail),
        ) {
            if (showTopBorder) {
                SiteRivet(modifier = Modifier.align(Alignment.TopStart).offset(x = (-3.5).dp, y = (-3.5).dp))
                SiteRivet(modifier = Modifier.align(Alignment.TopEnd).offset(x = 3.5.dp, y = (-3.5).dp))
            }
            content()
        }
    }
}

/** Site footer matching `SiteFooter` in `chrome.tsx`. */
@Composable
fun SiteFooter(onNavigateComponents: () -> Unit) {
    val palette = LocalSitePalette.current
    FrameSection {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    LiquidGlassMark(color = palette.foreground)
                    Text(
                        text = "Liquid Glass UI",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.foreground,
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(palette.muted)
                        .border(1.dp, palette.border, RoundedCornerShape(999.dp))
                        .clickable(onClick = onNavigateComponents)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = "v3.4 · 22 Components",
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = palette.mutedForeground,
                    )
                }
            }
            Text(
                text = "1:1 Kotlin + Jetpack Compose + AGSL RuntimeShader recreation of liquidglass.onemorethink.dev.",
                fontSize = 13.sp,
                color = palette.mutedForeground,
                lineHeight = 19.sp,
            )
            Text(
                text = "MIT licensed · Kotlin · Jetpack Compose · AGSL RuntimeShader",
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                color = palette.faint,
            )
        }
    }
}
