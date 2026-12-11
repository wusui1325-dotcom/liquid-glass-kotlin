package com.onemorethink.liquidglass.demo.demos

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Watch
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassActionButton
import com.onemorethink.liquidglass.components.GlassActionSize
import com.onemorethink.liquidglass.components.GlassButton
import com.onemorethink.liquidglass.components.GlassButtonSize
import com.onemorethink.liquidglass.components.GlassCard
import com.onemorethink.liquidglass.components.GlassSlideSize
import com.onemorethink.liquidglass.components.GlassSlideToConfirm
import com.onemorethink.liquidglass.controls.GlassCheckbox
import com.onemorethink.liquidglass.controls.GlassCheckboxShape
import com.onemorethink.liquidglass.controls.GlassRangeSlider
import com.onemorethink.liquidglass.controls.GlassSliderSize
import com.onemorethink.liquidglass.controls.GlassSwitch
import com.onemorethink.liquidglass.controls.GlassSwitchSize
import com.onemorethink.liquidglass.demo.theme.FineArchitecturalGrid
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.engine.GlassBackdropHost
import com.onemorethink.liquidglass.engine.GlassMaterial
import com.onemorethink.liquidglass.popup.GlassMenu
import com.onemorethink.liquidglass.popup.GlassMenuEntry
import com.onemorethink.liquidglass.popup.GlassPopupSide
import com.onemorethink.liquidglass.popup.GlassSelect
import com.onemorethink.liquidglass.popup.GlassSelectOption
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.min

/**
 * Extra live `/docs/demos/` showcases ported 1:1 from `src/docs/demos/`:
 * - `glass-button-pull.tsx` (61-tick ruler + rubber-band pullable buttons)
 * - `glass-slide-to-confirm-compact.tsx` (XL chunky "Send" with full blue gooey fill & auto-reset)
 * - `glass-card-widgets.tsx` (iOS Activity / Batteries / Now Playing widgets over colorful wallpaper)
 * - `glass-select-basic.tsx` extended multi-picker showcase (Region, Plan, Notification Cadence)
 * - `range-slider-colors.tsx`, `switch-colors.tsx`, `checkbox-colors.tsx`
 * - `glass-menu-sides.tsx`, `glass-action-button-reset.tsx`
 */

// ── Button Pull Ruler (`glass-button-pull.tsx`) ──

@Composable
fun DemoButtonPullRulerExtra() {
    val palette = LocalSitePalette.current
    val tickColor = if (palette.isDark) Color.White else Color.Black

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(palette.stage),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val ticks = 61
                val spacing = 7f * density
                val totalW = (ticks - 1) * spacing
                val startX = (size.width - totalW) / 2f
                val cy = size.height / 2f
                val stroke = 1f * density
                for (i in 0 until ticks) {
                    val norm = abs(i - (ticks - 1) / 2f) / ((ticks - 1) / 2f)
                    val fade = min(1f, (1f - norm) / 0.4f).coerceAtLeast(0f)
                    val hPx = when {
                        i % 10 == 0 -> 112f * density
                        i % 5 == 0 -> 80f * density
                        else -> 40f * density
                    }
                    val x = startX + i * spacing
                    drawLine(
                        color = tickColor.copy(alpha = 0.16f * fade),
                        start = Offset(x, cy - hPx / 2f),
                        end = Offset(x, cy + hPx / 2f),
                        strokeWidth = stroke,
                    )
                }
            }
        },
        overlay = {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GlassButton(
                    onClick = {},
                    size = GlassButtonSize.Lg,
                    tint = 0.2f,
                    icon = { Icon(Icons.Rounded.Add, contentDescription = "Add", modifier = Modifier.size(20.dp)) },
                )
                GlassButton(
                    onClick = {},
                    text = "Hold and drag",
                    size = GlassButtonSize.Lg,
                    tint = 0.2f,
                )
                GlassButton(
                    onClick = {},
                    size = GlassButtonSize.Lg,
                    material = GlassMaterial.Tinted,
                    tintedColor = if (palette.isDark) Color.White else Color(0xFF171717),
                    contentColor = if (palette.isDark) Color(0xFF171717) else Color.White,
                    icon = { Icon(Icons.Rounded.Mic, contentDescription = "Record", modifier = Modifier.size(20.dp)) },
                )
            }
        },
    )
}

// ── Slide to Confirm Compact (`glass-slide-to-confirm-compact.tsx`) ──

@Composable
fun DemoSlideToConfirmCompactExtra() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        GlassSlideToConfirm(
            label = "Send",
            pendingLabel = "Sending",
            successLabel = "Sent",
            size = GlassSlideSize.Xl,
            fill = true,
            fillColor = Color(0xFF3291FF),
            fillInkColor = Color.White,
            resetAfterMs = 2600L,
            onConfirm = { delay(1200L) },
            modifier = Modifier.widthIn(max = 264.dp),
        )
    }
}

// ── Card iOS Widgets Wallpaper (`glass-card-widgets.tsx`) ──

@Composable
fun DemoCardWidgetsExtra() {
    val palette = LocalSitePalette.current
    val wallpaperBrush = remember {
        Brush.linearGradient(
            0.00f to Color(0xFF0A84FF),
            0.24f to Color(0xFF0A84FF),
            0.25f to Color(0xFF5E5CE6),
            0.46f to Color(0xFF5E5CE6),
            0.47f to Color(0xFFBF5AF2),
            0.66f to Color(0xFFBF5AF2),
            0.67f to Color(0xFFFF375F),
            0.84f to Color(0xFFFF375F),
            0.85f to Color(0xFFFF9F0A),
            1.00f to Color(0xFFFF9F0A),
        )
    }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)),
        surfaceColor = Color(0xFF5E5CE6),
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(wallpaperBrush),
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = 24.dp, y = (-32).dp)
                        .size(136.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFD60A)),
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .offset(x = 16.dp, y = 12.dp)
                        .size(184.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF30D158)),
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = 64.dp, y = 48.dp)
                        .size(160.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                )
            }
        },
        overlay = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Activity Ring Widget
                    GlassCard(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f),
                        blur = 4f,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Box(modifier = Modifier.size(52.dp), contentAlignment = Alignment.Center) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val stroke = 7.dp.toPx()
                                    drawArc(
                                        color = Color(0xFFFF375F).copy(alpha = 0.22f),
                                        startAngle = 0f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        style = Stroke(width = stroke),
                                    )
                                    drawArc(
                                        color = Color(0xFFFF375F),
                                        startAngle = -90f,
                                        sweepAngle = 360f * (420f / 600f),
                                        useCenter = false,
                                        style = Stroke(width = stroke, cap = StrokeCap.Round),
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = Color(0xFFFF375F),
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            Column {
                                Text("420/600", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.5).sp)
                                Text("MOVE · KCAL", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF375F), letterSpacing = 0.6.sp)
                            }
                        }
                    }

                    // Batteries Widget
                    GlassCard(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f),
                        blur = 4f,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            BatteryMeterRow("Phone", 82, Icons.Rounded.PhoneAndroid)
                            BatteryMeterRow("Earbuds", 64, Icons.Rounded.Headphones)
                            BatteryMeterRow("Watch", 18, Icons.Rounded.Watch)
                        }
                    }
                }

                // Now Playing Widget
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    blur = 4f,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Brush.linearGradient(listOf(Color(0xFFFF375F), Color(0xFF5E5CE6)))),
                        ) {
                            Box(
                                modifier = Modifier
                                    .offset(x = 12.dp, y = 12.dp)
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFFD60A)),
                            )
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text("NOW PLAYING", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp, color = Color.Gray)
                            Text("Slow Liquid", fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                            Text("Glasswork", fontSize = 13.sp, color = Color.Gray)
                            Spacer(Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(Color.Gray.copy(alpha = 0.25f)),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.38f)
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(if (palette.isDark) Color.White else Color(0xFF171717)),
                                )
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("1:12", fontSize = 10.sp, color = Color.Gray)
                                Text("-2:04", fontSize = 10.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }
        },
    )
}

@Composable
private fun BatteryMeterRow(name: String, level: Int, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(13.dp))
            Text(name, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Text("$level%", fontSize = 11.sp, color = Color.Gray)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.Gray.copy(alpha = 0.22f)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(level / 100f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (level > 20) Color(0xFF30D158) else Color(0xFFFF375F)),
            )
        }
    }
}

// ── Select Multi-Picker Showcase (`glass-select-basic.tsx` extended) ──

@Composable
fun DemoSelectMultiExtra() {
    val palette = LocalSitePalette.current
    var region by remember { mutableStateOf<String?>("tokyo") }
    var plan by remember { mutableStateOf<String?>("pro") }

    val regions = remember {
        listOf(
            GlassSelectOption("sf", "San Francisco (us-west)"),
            GlassSelectOption("london", "London (eu-west)"),
            GlassSelectOption("tokyo", "Tokyo (ap-northeast)"),
            GlassSelectOption("sydney", "Sydney (ap-southeast)"),
            GlassSelectOption("dubai", "Dubai (coming soon)", disabled = true),
        )
    }
    val plans = remember {
        listOf(
            GlassSelectOption("free", "Starter · Free"),
            GlassSelectOption("pro", "Pro · \$19/mo"),
            GlassSelectOption("team", "Team · \$49/mo"),
            GlassSelectOption("enterprise", "Enterprise · Custom"),
        )
    }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(270.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(palette.stage),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 9) },
        overlay = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
            ) {
                GlassSelect(
                    label = "Deployment Region",
                    placeholder = "Pick a region",
                    options = regions,
                    value = region,
                    onValueChange = { region = it },
                )
                GlassSelect(
                    label = "Workspace Plan",
                    placeholder = "Choose a tier",
                    options = plans,
                    value = plan,
                    onValueChange = { plan = it },
                )
            }
        },
    )
}

// ── RangeSlider Colors & Sizes (`range-slider-colors.tsx`) ──

@Composable
fun DemoRangeSliderColorsExtra() {
    var v1 by remember { mutableFloatStateOf(72f) }
    var v2 by remember { mutableFloatStateOf(54f) }
    var v3 by remember { mutableFloatStateOf(86f) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        GlassRangeSlider(
            value = v1,
            onValueChange = { v1 = it },
            label = "Emerald · Lg",
            size = GlassSliderSize.Lg,
            accentColor = Color(0xFF16A34A),
        )
        GlassRangeSlider(
            value = v2,
            onValueChange = { v2 = it },
            label = "Sunset Orange · Md",
            size = GlassSliderSize.Md,
            accentColor = Color(0xFFFF9500),
        )
        GlassRangeSlider(
            value = v3,
            onValueChange = { v3 = it },
            label = "Rose · Sm",
            size = GlassSliderSize.Sm,
            accentColor = Color(0xFFFF375F),
        )
    }
}

// ── Switch Colors & Sizes (`switch-colors.tsx`) ──

@Composable
fun DemoSwitchColorsExtra() {
    var s1 by remember { mutableStateOf(true) }
    var s2 by remember { mutableStateOf(true) }
    var s3 by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        GlassSwitch(checked = s1, onCheckedChange = { s1 = it }, label = "iOS Blue · Lg", size = GlassSwitchSize.Lg, accentColor = Color(0xFF007AFF))
        GlassSwitch(checked = s2, onCheckedChange = { s2 = it }, label = "Amber · Md", size = GlassSwitchSize.Md, accentColor = Color(0xFFFF9500))
        GlassSwitch(checked = s3, onCheckedChange = { s3 = it }, label = "Violet · Sm", size = GlassSwitchSize.Sm, accentColor = Color(0xFF9333EA))
    }
}

// ── Checkbox Colors (`checkbox-colors.tsx`) ──

@Composable
fun DemoCheckboxColorsExtra() {
    var c1 by remember { mutableStateOf(true) }
    var c2 by remember { mutableStateOf(true) }
    var c3 by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        GlassCheckbox(checked = c1, onCheckedChange = { c1 = it }, label = "Sky Blue", accentColor = Color(0xFF0EA5E9))
        GlassCheckbox(checked = c2, onCheckedChange = { c2 = it }, label = "Sunset Orange (Circle)", shape = GlassCheckboxShape.Circle, accentColor = Color(0xFFF97316))
        GlassCheckbox(checked = c3, onCheckedChange = { c3 = it }, label = "Crimson", accentColor = Color(0xFFEF4444))
    }
}

// ── Menu Opening Sides (`glass-menu-sides.tsx`) ──

@Composable
fun DemoMenuSidesExtra() {
    val palette = LocalSitePalette.current
    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(palette.stage),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 11, rows = 5) },
        overlay = {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GlassMenu(
                    triggerLabel = "Top",
                    side = GlassPopupSide.Top,
                    triggerIcon = { Icon(Icons.Rounded.MoreHoriz, null, modifier = Modifier.size(16.dp)) },
                    items = listOf(
                        GlassMenuEntry.Item("Pin to top") {},
                        GlassMenuEntry.Item("Copy link") {},
                    ),
                )
                GlassMenu(
                    triggerLabel = "Bottom",
                    side = GlassPopupSide.Bottom,
                    triggerIcon = { Icon(Icons.Rounded.MoreHoriz, null, modifier = Modifier.size(16.dp)) },
                    items = listOf(
                        GlassMenuEntry.Item("Download") {},
                        GlassMenuEntry.Item("Archive") {},
                    ),
                )
            }
        },
    )
}

// ── Action Button Clear Variant (`glass-action-button-reset.tsx`) ──

@Composable
fun DemoActionButtonClearExtra() {
    val palette = LocalSitePalette.current
    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(palette.stage),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 11, rows = 5) },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassActionButton(
                    label = "Save changes",
                    pendingLabel = "Saving",
                    successLabel = "Saved",
                    size = GlassActionSize.Lg,
                    material = GlassMaterial.Clear,
                    onAction = { delay(1000L) },
                )
            }
        },
    )
}
