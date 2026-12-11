package com.onemorethink.liquidglass.demo.demos

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassActionButton
import com.onemorethink.liquidglass.components.GlassActionSize
import com.onemorethink.liquidglass.components.GlassActionSweep
import com.onemorethink.liquidglass.components.GlassBadge
import com.onemorethink.liquidglass.components.GlassButton
import com.onemorethink.liquidglass.components.GlassButtonSize
import com.onemorethink.liquidglass.components.GlassCard
import com.onemorethink.liquidglass.components.GlassIconPosition
import com.onemorethink.liquidglass.components.GlassSlideSize
import com.onemorethink.liquidglass.components.GlassSlideToConfirm
import com.onemorethink.liquidglass.components.GlassTabOption
import com.onemorethink.liquidglass.components.GlassTabs
import com.onemorethink.liquidglass.components.GlassTabsOrientation
import com.onemorethink.liquidglass.components.GlassTabsSize
import com.onemorethink.liquidglass.controls.GlassCheckbox
import com.onemorethink.liquidglass.controls.GlassCheckboxShape
import com.onemorethink.liquidglass.controls.GlassRangeSlider
import com.onemorethink.liquidglass.controls.GlassSwitch
import com.onemorethink.liquidglass.demo.theme.FineArchitecturalGrid
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.effects.SweepFrom
import com.onemorethink.liquidglass.engine.GlassBackdropHost
import com.onemorethink.liquidglass.engine.GlassBendMode
import com.onemorethink.liquidglass.engine.GlassMaterial
import com.onemorethink.liquidglass.engine.GlassOptics
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ── 1. Button (Press) — glass-button-clear.tsx ──

@Composable
fun DemoButtonHero(showInspector: Boolean = false) {
    val palette = LocalSitePalette.current
    var playing by remember { mutableStateOf(false) }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = {
            FineArchitecturalGrid(cols = 13, rows = 7)
        },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassButton(
                    onClick = { playing = !playing },
                    text = if (playing) "Pause" else "Play",
                    size = GlassButtonSize.Xl,
                    tint = 0f,
                    icon = { Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(22.dp)) },
                    iconPosition = GlassIconPosition.Start,
                )

                if (showInspector) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        InspectorChip("material: clear")
                        InspectorChip("size: xl · 64dp")
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(14.dp),
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        InspectorChip("hover: spring ζ 0.42")
                        InspectorChip("refraction: 44")
                    }
                }
            }
        },
    )
}

@Composable
private fun InspectorChip(label: String) {
    val palette = LocalSitePalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(5.dp)
                .clip(CircleShape)
                .background(palette.foreground.copy(alpha = 0.35f)),
        )
        Text(
            text = label,
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            color = palette.mutedForeground,
        )
    }
}

/** Interactive Optics Tuner + Tinted / Corners / Cohesion showcase for Button Detail page. */
@Composable
fun DemoButtonExtra() {
    val palette = LocalSitePalette.current
    var refraction by remember { mutableFloatStateOf(1f) }
    var dispersion by remember { mutableFloatStateOf(0.12f) }
    var tint by remember { mutableFloatStateOf(0.15f) }
    var blur by remember { mutableFloatStateOf(0f) }
    var bezelMode by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Live tunable button over vibrant color bars
        GlassBackdropHost(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(palette.stage),
            surfaceColor = palette.stage,
            isDark = palette.isDark,
            staticBackdrop = true,
            backdropKey = LocalStageBackdrop.current,
            backdrop = {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    listOf(Color(0xFF0A84FF), Color(0xFFFF6B3D), Color(0xFF30D158), Color(0xFFFF375F), Color(0xFFBF5AF2)).forEach { c ->
                        Box(
                            modifier = Modifier
                                .width(32.dp)
                                .height(110.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(c),
                        )
                    }
                }
            },
            overlay = {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GlassButton(
                            onClick = {},
                            text = "Clear Lens",
                            size = GlassButtonSize.Lg,
                            tint = tint,
                            blur = blur,
                            optics = GlassOptics(
                                refraction = refraction,
                                dispersion = dispersion,
                                bendMode = if (bezelMode) GlassBendMode.Bezel else GlassBendMode.Edge,
                                rimShine = if (bezelMode) 0.85f else 0f,
                            ),
                        )
                        GlassButton(
                            onClick = {},
                            text = "Tinted",
                            size = GlassButtonSize.Lg,
                            material = GlassMaterial.Tinted,
                            tintedColor = Color(0xFF0A6CFF),
                            cornerRadius = 16.dp,
                        )
                    }
                }
            },
        )

        GlassRangeSlider(
            value = refraction * 50f,
            onValueChange = { refraction = it / 50f },
            label = "Refraction (${String.format(Locale.US, "%.2f", refraction)}×)",
            valueRange = 0f..100f,
        )
        GlassRangeSlider(
            value = dispersion * 100f,
            onValueChange = { dispersion = it / 100f },
            label = "Dispersion (${String.format(Locale.US, "%.2f", dispersion)})",
            valueRange = 0f..100f,
        )
        GlassRangeSlider(
            value = tint * 100f,
            onValueChange = { tint = it / 100f },
            label = "Tint Cover (${(tint * 100).toInt()}%)",
            valueRange = 0f..100f,
        )
        GlassRangeSlider(
            value = blur,
            onValueChange = { blur = it },
            label = "Frost Blur (${blur.toInt()} dp)",
            valueRange = 0f..16f,
        )
        GlassSwitch(
            checked = bezelMode,
            onCheckedChange = { bezelMode = it },
            label = "Glisse Bezel Refraction",
            description = "Switch between edge bevel and iOS bezel rim shine",
        )
    }
}

// ── 2. Action Button (Merge) — glass-action-button-basic.tsx ──

@Composable
fun DemoActionButtonHero() {
    val palette = LocalSitePalette.current
    var run by remember { mutableIntStateOf(0) }
    val blueWave = remember { listOf("#0b3fb8", "#0a6cff", "#5aa9ff", "#d6e9ff") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        GlassActionButton(
            label = "Deploy to production",
            pendingLabel = "Deploying",
            successLabel = "Deployed",
            resetKey = run,
            size = GlassActionSize.Lg,
            material = GlassMaterial.Tinted,
            tintedColor = Color(0xFF0A6CFF),
            onAction = { delay(1300L) },
            sweep = GlassActionSweep(
                from = SweepFrom.Center,
                colors = blueWave,
            ),
        )
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .clickable { run++ }
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null, tint = palette.mutedForeground, modifier = Modifier.size(14.dp))
            Text("Start over", fontSize = 13.sp, color = palette.mutedForeground, fontWeight = FontWeight.Medium)
        }
    }
}

// ── 3. Tabs (Travel) — glass-tabs-basic.tsx ──

@Composable
fun DemoTabsHero() {
    val palette = LocalSitePalette.current
    val ranges = remember {
        listOf(
            "day" to 8.4f,
            "week" to 52.1f,
            "month" to 214f,
            "year" to 2480f,
        )
    }
    var selected by remember { mutableStateOf("week") }
    val targetKm = ranges.first { it.first == selected }.second
    val animatedKm by animateFloatAsState(
        targetValue = targetKm,
        animationSpec = tween(420),
        label = "tabsKm",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = if (targetKm >= 100f) animatedKm.toInt().toString() else String.format(Locale.US, "%.1f", animatedKm),
                    fontSize = 52.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-2).sp,
                    color = palette.foreground,
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "km",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.mutedForeground,
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }
            Text(
                text = "Distance this $selected",
                fontSize = 14.sp,
                color = palette.mutedForeground,
            )
        }

        GlassTabs(
            options = listOf(
                GlassTabOption("day", "Day"),
                GlassTabOption("week", "Week"),
                GlassTabOption("month", "Month"),
                GlassTabOption("year", "Year"),
            ),
            value = selected,
            onValueChange = { selected = it },
            size = GlassTabsSize.Md,
        )
    }
}

@Composable
fun DemoTabsVerticalExtra() {
    var mode by remember { mutableStateOf("focus") }
    GlassTabs(
        options = listOf(
            GlassTabOption("focus", "Focus", icon = { Icon(Icons.Rounded.Star, null, modifier = Modifier.size(16.dp)) }),
            GlassTabOption("sun", "Daylight", icon = { Icon(Icons.Rounded.WbSunny, null, modifier = Modifier.size(16.dp)) }),
            GlassTabOption("night", "Night", icon = { Icon(Icons.Rounded.DarkMode, null, modifier = Modifier.size(16.dp)) }),
        ),
        value = mode,
        onValueChange = { mode = it },
        orientation = GlassTabsOrientation.Vertical,
        size = GlassTabsSize.Lg,
    )
}

// ── 4. Badge (Flow) — glass-badge-basic.tsx ──

@Composable
fun DemoBadgeHero() {
    val palette = LocalSitePalette.current
    val monthName = remember { SimpleDateFormat("MMMM", Locale.ENGLISH).format(Date()) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 28.dp, horizontal = 20.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(modifier = Modifier.widthIn(max = 280.dp)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .border(1.dp, palette.borderStrong, RoundedCornerShape(28.dp))
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = monthName,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = palette.foreground,
                )
                Text(
                    text = "Sliders, switches and checkboxes, now in liquid glass.",
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = palette.mutedForeground,
                )
            }
            GlassBadge(
                text = "New",
                color = Color(0xFFEA580C),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 8.dp, y = (-8).dp),
            )
        }
    }
}

@Composable
fun DemoBadgePaletteExtra() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
    ) {
        GlassBadge("Live", color = Color(0xFF3291FF))
        GlassBadge("Beta", color = Color(0xFF9333EA))
        GlassBadge("Open", color = Color(0xFF16A34A))
        GlassBadge("Hot", color = Color(0xFFEF4444), tint = 0.45f)
    }
}

// ── 5. Slide to Confirm (Drag) — glass-slide-to-confirm-mirror.tsx ──

@Composable
fun DemoSlideToConfirmHero() {
    val palette = LocalSitePalette.current
    var clock by remember { mutableStateOf(SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())) }
    LaunchedEffect(Unit) {
        while (true) {
            clock = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            delay(5000L)
        }
    }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = {
            // Orange Snooze button painted into backdrop so clear thumb rim mirrors its orange glow!
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(Icons.Rounded.Alarm, null, tint = palette.mutedForeground, modifier = Modifier.size(18.dp))
                        Text("Time to wake up", fontSize = 16.sp, color = palette.mutedForeground)
                    }
                    Text(
                        text = clock,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-2).sp,
                        color = palette.foreground,
                    )
                }
                Box(
                    modifier = Modifier
                        .widthIn(max = 288.dp)
                        .fillMaxWidth()
                        .height(72.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(Color(0xFFF97316)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Snooze", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
                Spacer(Modifier.height(92.dp))
            }
        },
        overlay = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(Modifier.height(198.dp))
                GlassSlideToConfirm(
                    label = "Slide to stop",
                    successLabel = "Stopped",
                    pendingLabel = "Stopping",
                    size = GlassSlideSize.Lg,
                    fill = false,
                    mirror = true,
                    fillColor = if (palette.isDark) Color.White else Color(0xFF171717),
                    fillInkColor = if (palette.isDark) Color(0xFF171717) else Color.White,
                    resetAfterMs = 2600L,
                    onConfirm = { delay(500L) },
                    modifier = Modifier.widthIn(max = 288.dp),
                )
            }
        },
    )
}

// ── 6. Card (Hold) — glass-card-basic.tsx ──

@Composable
fun DemoCardHero() {
    val palette = LocalSitePalette.current
    val rainbow = remember {
        listOf(
            Color(0xFF0A84FF),
            Color(0xFFFF6B3D),
            Color(0xFF30D158),
            Color(0xFFFF375F),
            Color(0xFFFFD60A),
            Color(0xFFBF5AF2),
        )
    }
    val inf = rememberInfiniteTransition(label = "cardMarquee")
    val shift1 by inf.animateFloat(
        initialValue = 0f,
        targetValue = -1f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Restart),
        label = "row1",
    )
    val shift2 by inf.animateFloat(
        initialValue = -1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(11000, easing = LinearEasing), RepeatMode.Restart),
        label = "row2",
    )

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clipToBounds(),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        backdrop = {
            // Two oppositely scrolling rainbow pill marquees passing right behind the GlassCard!
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically),
            ) {
                RainbowPillRow(rainbow, shift1, shiftOffset = 0)
                RainbowPillRow(rainbow, shift2, shiftOffset = 3)
            }
            // Soft horizontal edge fades
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(width = 36.dp, height = 250.dp)
                    .background(Brush.horizontalGradient(listOf(palette.stage, Color.Transparent))),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(width = 36.dp, height = 250.dp)
                    .background(Brush.horizontalGradient(listOf(Color.Transparent, palette.stage))),
            )
        },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassCard(
                    live = true,
                    blur = 3f,
                    modifier = Modifier
                        .widthIn(max = 264.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("TODAY", fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = Color(0xFFFF375F))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Icon(Icons.Rounded.Cloud, null, modifier = Modifier.size(14.dp))
                                Text("18°", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                        EventRow("Design review", "10:00 · Studio", Color(0xFF0A84FF))
                        EventRow("Team standup", "14:30 · Room 4", Color(0xFFFF6B3D))
                    }
                }
            }
        },
    )
}

@Composable
private fun RainbowPillRow(colors: List<Color>, phase: Float, shiftOffset: Int) {
    Row(
        modifier = Modifier.graphicsLayer { translationX = phase * 648.dp.toPx() },
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        repeat(18) { i ->
            Box(
                modifier = Modifier
                    .size(width = 96.dp, height = 48.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(colors[(i + shiftOffset) % colors.size]),
            )
        }
    }
}

@Composable
private fun EventRow(title: String, note: String, accent: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .width(3.dp)
                .height(32.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(accent),
        )
        Column {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(note, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

// ── 7. RangeSlider (Slide) — range-slider.tsx ──

@Composable
fun DemoRangeSliderHero() {
    val palette = LocalSitePalette.current
    var brightness by remember { mutableFloatStateOf(40f) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        GlassRangeSlider(
            value = brightness,
            onValueChange = { brightness = it },
            label = "Brightness",
            startIcon = { Icon(Icons.Rounded.DarkMode, null, tint = palette.mutedForeground, modifier = Modifier.size(16.dp)) },
            endIcon = { Icon(Icons.Rounded.LightMode, null, tint = palette.mutedForeground, modifier = Modifier.size(16.dp)) },
            modifier = Modifier.widthIn(max = 320.dp),
        )
    }
}

// ── 8. Switch (Flip) — switch.tsx ──

@Composable
fun DemoSwitchHero() {
    var notifications by remember { mutableStateOf(true) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        contentAlignment = Alignment.Center,
    ) {
        GlassSwitch(
            checked = notifications,
            onCheckedChange = { notifications = it },
            label = "Notifications",
            description = "Banners and sounds",
        )
    }
}

// ── 9. Checkbox (Tick) — checkbox.tsx ──

@Composable
fun DemoCheckboxHero() {
    var rememberMe by remember { mutableStateOf(true) }
    var circleOn by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            GlassCheckbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                label = "Remember this device",
            )
            GlassCheckbox(
                checked = circleOn,
                onCheckedChange = { circleOn = it },
                label = "Circle",
                shape = GlassCheckboxShape.Circle,
                accentColor = Color(0xFF16A34A),
            )
        }
    }
}
