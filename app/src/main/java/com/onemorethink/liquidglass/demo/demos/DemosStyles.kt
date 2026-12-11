package com.onemorethink.liquidglass.demo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassButton
import com.onemorethink.liquidglass.components.GlassButtonSize
import com.onemorethink.liquidglass.components.GlassCard
import com.onemorethink.liquidglass.components.GlassDateReel
import com.onemorethink.liquidglass.components.GlassDateReelMode
import com.onemorethink.liquidglass.components.GlassIconPosition
import com.onemorethink.liquidglass.components.GlassInput
import com.onemorethink.liquidglass.components.GlassInputSize
import com.onemorethink.liquidglass.components.GlassSearch
import com.onemorethink.liquidglass.components.GlassSearchItem
import com.onemorethink.liquidglass.components.GlassSearchLayer
import com.onemorethink.liquidglass.demo.theme.FineArchitecturalGrid
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.demo.theme.StageBackdropStyle
import com.onemorethink.liquidglass.engine.GlassBackdropHost
import com.onemorethink.liquidglass.engine.GlassStyles
import com.onemorethink.liquidglass.popup.GlassPopover
import com.onemorethink.liquidglass.popup.GlassPopoverCloseButton
import com.onemorethink.liquidglass.popup.GlassPopoverCloseVariant
import com.onemorethink.liquidglass.popup.GlassPopoverDescription
import com.onemorethink.liquidglass.popup.GlassPopoverTitle
import com.onemorethink.liquidglass.popup.GlassPopupFrom

/**
 * Interactive 10-Finish Liquid Glass Style Gallery (`GlassStyles.all`) showcasing
 * Liquid Clear, Pure Crystal, Glisse Bezel, Frosted Milk, Obsidian, Sapphire, Emerald,
 * Amber Gold, Rose Quartz, and Violet Aurora across both `GlassButton` and `GlassCard`.
 */
@Composable
fun DemoGlassStylesGalleryExtra() {
    val palette = LocalSitePalette.current
    val stageBackdrop = LocalStageBackdrop.current
    var selectedPreset by remember { mutableStateOf(GlassStyles.GlisseBezel) }
    var previewBg by remember { mutableStateOf(StageBackdropStyle.Aurora) }
    var taps by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Preset swatch strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            GlassStyles.all.forEach { preset ->
                val active = preset.id == selectedPreset.id
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(
                            if (active) palette.foreground else palette.surface,
                        )
                        .border(
                            1.dp,
                            if (active) palette.foreground else palette.border,
                            RoundedCornerShape(999.dp),
                        )
                        .clickable { selectedPreset = preset }
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(11.dp)
                            .clip(CircleShape)
                            .background(preset.swatch)
                            .border(0.75.dp, Color.Black.copy(alpha = 0.22f), CircleShape),
                    )
                    Text(
                        text = preset.name,
                        fontSize = 12.sp,
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (active) palette.background else palette.foreground,
                    )
                }
            }
        }

        // Live optical preview stage with selectable test backdrop
        GlassBackdropHost(
            modifier = Modifier
                .fillMaxWidth()
                .height(236.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(palette.stage),
            surfaceColor = palette.stage,
            isDark = palette.isDark,
            staticBackdrop = true,
            backdropKey = previewBg to stageBackdrop,
            backdrop = {
                FineArchitecturalGrid(cols = 13, rows = 7, styleOverride = previewBg)
            },
            overlay = {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        GlassButton(
                            onClick = { taps++ },
                            text = selectedPreset.name,
                            preset = selectedPreset,
                            size = GlassButtonSize.Lg,
                            icon = { Icon(Icons.Rounded.Star, null, modifier = Modifier.size(17.dp)) },
                            iconPosition = GlassIconPosition.Start,
                        )
                        GlassButton(
                            onClick = { taps++ },
                            preset = selectedPreset,
                            size = GlassButtonSize.Lg,
                            icon = { Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(20.dp)) },
                        )
                    }

                    GlassCard(
                        preset = selectedPreset,
                        cornerRadius = 22.dp,
                        modifier = Modifier
                            .widthIn(max = 280.dp)
                            .fillMaxWidth(),
                    ) {
                        val cardInk = selectedPreset.contentColor
                            ?: if (palette.isDark) Color.White else Color(0xFF171717)
                        CompositionLocalProvider(LocalContentColor provides cardInk) {
                            Column(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                            ) {
                                Text(
                                    text = "GlassStyles.${selectedPreset.name.replace(" ", "")}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    fontFamily = FontFamily.Monospace,
                                )
                                Text(
                                    text = "${selectedPreset.subtitle}${if (taps > 0) " · $taps taps" else ""}",
                                    fontSize = 12.sp,
                                    color = cardInk.copy(alpha = 0.78f),
                                )
                            }
                        }
                    }
                }
            },
        )

        // Backdrop switcher chips for testing optical refraction & dispersion
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Scene:",
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = palette.mutedForeground,
                modifier = Modifier.padding(end = 4.dp),
            )
            StageBackdropStyle.entries.forEach { bg ->
                val selected = bg == previewBg
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(if (selected) palette.brand.copy(alpha = 0.16f) else palette.surface)
                        .border(
                            1.dp,
                            if (selected) palette.brand.copy(alpha = 0.5f) else palette.border,
                            RoundedCornerShape(999.dp),
                        )
                        .clickable { previewBg = bg }
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = bg.label,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (selected) palette.brand else palette.mutedForeground,
                    )
                }
            }
        }
    }
}

// ── Popover Extra: Top & Bottom Unfolding Cards ──

@Composable
fun DemoPopoverStyledExtra() {
    val palette = LocalSitePalette.current
    var focusMode by remember { mutableStateOf("Do Not Disturb") }
    var filterTag by remember { mutableStateOf("Unread") }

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
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GlassPopover(
                    triggerLabel = focusMode,
                    from = GlassPopupFrom.Top,
                    triggerIcon = { Icon(Icons.Rounded.Notifications, null, modifier = Modifier.size(16.dp)) },
                ) { close ->
                    GlassPopoverTitle("Focus Status")
                    GlassPopoverDescription("Unfolds downward from the top edge of its trigger.")
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Do Not Disturb", "Deep Work", "Personal").forEach { mode ->
                            GlassPopoverCloseButton(
                                text = mode,
                                onClick = {
                                    focusMode = mode
                                    close()
                                },
                                variant = if (focusMode == mode) GlassPopoverCloseVariant.Solid else GlassPopoverCloseVariant.Quiet,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }

                GlassPopover(
                    triggerLabel = filterTag,
                    from = GlassPopupFrom.Bottom,
                    triggerIcon = { Icon(Icons.Rounded.Bolt, null, modifier = Modifier.size(16.dp)) },
                ) { close ->
                    GlassPopoverTitle("Quick Filter")
                    GlassPopoverDescription("Unfolds upward from the bottom edge with spring drop.")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf("Unread", "Starred").forEach { tag ->
                            GlassPopoverCloseButton(
                                text = tag,
                                onClick = {
                                    filterTag = tag
                                    close()
                                },
                                variant = if (filterTag == tag) GlassPopoverCloseVariant.Solid else GlassPopoverCloseVariant.Quiet,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        },
    )
}

// ── Search Extra: 4-Layer Command Palette ──

@Composable
fun DemoSearchStyledExtra() {
    val palette = LocalSitePalette.current
    var picked by remember { mutableStateOf<String?>(null) }

    val layers = remember {
        listOf(
            GlassSearchLayer("cmd", "Actions") { Icon(Icons.Rounded.Bolt, null) },
            GlassSearchLayer("cloud", "Cloud") { Icon(Icons.Rounded.Cloud, null) },
            GlassSearchLayer("mail", "Mail") { Icon(Icons.Rounded.Mail, null) },
            GlassSearchLayer("docs", "Docs") { Icon(Icons.Rounded.Folder, null) },
        )
    }
    val items = remember {
        listOf(
            GlassSearchItem("c1", "cmd", "Toggle Quick Tempo", "250ms in / 200ms out"),
            GlassSearchItem("c2", "cmd", "Switch Stage Backdrop", "Grid, Aurora, Prism, Botanical"),
            GlassSearchItem("cl1", "cloud", "Deploy Staging Build", "us-west · healthy"),
            GlassSearchItem("cl2", "cloud", "Inspect GPU Shaders", "6 AGSL RuntimeShaders active"),
            GlassSearchItem("m1", "mail", "Design Review Notes", "Sent 12m ago"),
            GlassSearchItem("d1", "docs", "Liquid Glass Spec v3.4", "22 interactive surfaces"),
        )
    }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(palette.stage),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            ) {
                GlassSearch(
                    layers = layers,
                    items = items,
                    onSelect = { picked = "${it.label} (${it.layerId})" },
                    placeholder = "Jump to command…",
                )
                Text(
                    text = picked?.let { "Executed: $it" } ?: "4 budding layer droplets melt in on focus",
                    fontSize = 12.sp,
                    color = palette.mutedForeground,
                )
            }
        },
    )
}

// ── Input Extra: All 3 Sizes + Validation Shake + Disabled ──

@Composable
fun DemoInputStyledExtra() {
    val palette = LocalSitePalette.current
    var smallTag by remember { mutableStateOf("v3.4") }
    var email by remember { mutableStateOf("invalid-email") }
    var emailError by remember { mutableStateOf<String?>("Enter a valid email address") }
    var shakeCount by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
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
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                GlassInput(
                    value = smallTag,
                    onValueChange = { smallTag = it },
                    placeholder = "Compact Sm (32dp)",
                    size = GlassInputSize.Sm,
                    leadingIcon = { Icon(Icons.Rounded.Search, null) },
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    GlassInput(
                        value = email,
                        onValueChange = {
                            email = it
                            emailError = if (it.contains("@") && it.contains(".")) null else "Enter a valid email address"
                        },
                        placeholder = "Email (Md · 40dp)",
                        error = emailError,
                        shakeTrigger = shakeCount,
                        size = GlassInputSize.Md,
                        leadingIcon = {
                            Icon(
                                if (emailError == null) Icons.Rounded.CheckCircle else Icons.Rounded.Mail,
                                null,
                                tint = if (emailError == null) Color(0xFF10B981) else LocalContentColor.current,
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                    GlassButton(
                        onClick = {
                            if (emailError != null) shakeCount++
                        },
                        text = "Check",
                        size = GlassButtonSize.Md,
                        preset = if (emailError == null) GlassStyles.Emerald else GlassStyles.AppleDefault,
                    )
                }

                GlassInput(
                    value = note,
                    onValueChange = { note = it },
                    placeholder = "Large Lg (48dp) · clearable droplet",
                    size = GlassInputSize.Lg,
                    leadingIcon = { Icon(Icons.Rounded.Star, null) },
                )
            }
        },
    )
}

// ── Date Reel Extra: 24-Hour Alarm Time Wheel ──

@Composable
fun DemoDateReelTimeExtra() {
    val palette = LocalSitePalette.current
    var hour by remember { mutableIntStateOf(7) }
    var minute by remember { mutableIntStateOf(30) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(palette.surface)
                .border(1.dp, palette.border, RoundedCornerShape(999.dp))
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Alarm,
                contentDescription = null,
                tint = palette.brand,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = "Alarm · ${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}",
                fontSize = 13.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.SemiBold,
                color = palette.foreground,
            )
        }

        GlassDateReel(
            mode = GlassDateReelMode.Time,
            hour = hour,
            minute = minute,
            onTimeChange = { h, m ->
                hour = h
                minute = m
            },
        )
        Spacer(Modifier.height(2.dp))
    }
}
