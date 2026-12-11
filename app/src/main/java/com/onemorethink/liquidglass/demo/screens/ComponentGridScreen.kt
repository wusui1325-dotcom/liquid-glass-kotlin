package com.onemorethink.liquidglass.demo.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.controls.GlassSwitch
import com.onemorethink.liquidglass.demo.chrome.SiteFooter
import com.onemorethink.liquidglass.demo.demos.ComponentCatalog
import com.onemorethink.liquidglass.demo.demos.ComponentHeroDemo
import com.onemorethink.liquidglass.demo.demos.ComponentSpec
import com.onemorethink.liquidglass.demo.demos.DemoGlassStylesGalleryExtra
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.StageBackdropStyle
import com.onemorethink.liquidglass.engine.GlassTempo

private enum class ShowcaseCategory(val label: String) {
    All("All (22)"),
    Interactive("Buttons & Input"),
    Controls("Controls"),
    Overlays("Popups & Overlays"),
    Display("Surfaces & Motion"),
}

private fun ComponentSpec.category(): ShowcaseCategory = when (slug) {
    "button", "action-button", "button-group", "slide-to-confirm", "search", "input" -> ShowcaseCategory.Interactive
    "slider", "switch", "checkbox", "tabs", "date-reel" -> ShowcaseCategory.Controls
    "select", "dropdown-menu", "popover", "menu", "dialog", "toast" -> ShowcaseCategory.Overlays
    else -> ShowcaseCategory.Display
}

/**
 * 1:1 recreation of the live interactive Component Showcase Grid displayed on
 * https://liquidglass.onemorethink.dev/docs (`src/site/component-grid.tsx`), upgraded with:
 * - Adaptive 1 / 2 / 3-column responsive grid for phones, foldables, tablets, & landscape
 * - Category filter bar + 5 selectable Stage Backdrops (`Grid`, `Aurora`, `Prism`, `Botanical`, `Minimal`)
 * - Quick Tempo, Haptics toggle, and optional zero-overhead live FPS HUD
 * - Curated 10-Finish `GlassStyles` Gallery card
 */
@Composable
fun ComponentGridScreen(
    tempo: GlassTempo,
    onToggleTempo: (Boolean) -> Unit,
    stageBackdrop: StageBackdropStyle,
    onSelectStageBackdrop: (StageBackdropStyle) -> Unit,
    hapticsEnabled: Boolean,
    onToggleHaptics: (Boolean) -> Unit,
    onOpenComponent: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSitePalette.current
    val config = LocalConfiguration.current
    val columns = when {
        config.screenWidthDp >= 1080 -> 3
        config.screenWidthDp >= 680 -> 2
        else -> 1
    }

    var selectedCategory by remember { mutableStateOf(ShowcaseCategory.All) }
    var showFpsHud by remember { mutableStateOf(false) }
    var showStylesCard by remember { mutableStateOf(false) }

    val filteredSpecs = remember(selectedCategory) {
        if (selectedCategory == ShowcaseCategory.All) {
            ComponentCatalog.all
        } else {
            ComponentCatalog.all.filter { it.category() == selectedCategory }
        }
    }
    val rows = remember(filteredSpecs, columns) {
        filteredSpecs.chunked(columns)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
            .displayCutoutPadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 1240.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "header", contentType = "header") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Components",
                            fontSize = 36.sp,
                            lineHeight = 40.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-1.1).sp,
                            color = palette.foreground,
                        )
                        if (showFpsHud) {
                            LiveFpsBadge()
                        }
                    }

                    Text(
                        text = "22 live interactive liquid glass surfaces. Press, drag, flick, and spin directly inside every tile, or tap any card to open its variants & optics tuner.",
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        color = palette.mutedForeground,
                    )

                    // Studio Controls Panel: Quick Tempo + Stage Backdrop + Haptics + FPS + GlassStyles Gallery
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(palette.stage)
                            .border(1.dp, palette.border, RoundedCornerShape(22.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                                Text(
                                    text = "Quick Tempo",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.foreground,
                                )
                                Text(
                                    text = "In by 250ms, out by 200ms for popups & menus",
                                    fontSize = 12.sp,
                                    color = palette.mutedForeground,
                                )
                            }
                            GlassSwitch(
                                checked = tempo == GlassTempo.Quick,
                                onCheckedChange = onToggleTempo,
                                accentColor = Color(0xFFFF9500),
                            )
                        }

                        // Stage Backdrop Switcher (updates all 22 static GPU-cached cards live!)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Backdrop",
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                color = palette.mutedForeground,
                                modifier = Modifier.padding(end = 4.dp),
                            )
                            StageBackdropStyle.entries.forEach { style ->
                                val active = style == stageBackdrop
                                PillChip(
                                    label = style.label,
                                    active = active,
                                    accent = palette.brand,
                                    onClick = { onSelectStageBackdrop(style) },
                                )
                            }
                        }

                        // Compact toggles row: Haptics, Glass Finishes Gallery, Live FPS
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            PillChip(
                                label = if (hapticsEnabled) "Haptics: On" else "Haptics: Off",
                                active = hapticsEnabled,
                                accent = Color(0xFF10B981),
                                onClick = { onToggleHaptics(!hapticsEnabled) },
                            )
                            PillChip(
                                label = if (showStylesCard) "Hide 10 Finishes" else "10 Glass Finishes",
                                active = showStylesCard,
                                accent = Color(0xFF7C3AED),
                                onClick = { showStylesCard = !showStylesCard },
                            )
                            PillChip(
                                label = if (showFpsHud) "FPS HUD: On" else "FPS HUD",
                                active = showFpsHud,
                                accent = Color(0xFF0A6CFF),
                                onClick = { showFpsHud = !showFpsHud },
                            )
                        }
                    }

                    // Category Filter Strip
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ShowcaseCategory.entries.forEach { cat ->
                            val active = cat == selectedCategory
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(if (active) palette.foreground else palette.stage)
                                    .border(
                                        1.dp,
                                        if (active) palette.foreground else palette.border,
                                        RoundedCornerShape(999.dp),
                                    )
                                    .clickable { selectedCategory = cat }
                                    .padding(horizontal = 13.dp, vertical = 7.dp),
                            ) {
                                Text(
                                    text = cat.label,
                                    fontSize = 12.sp,
                                    fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
                                    color = if (active) palette.background else palette.foreground,
                                )
                            }
                        }
                    }
                }
            }

            if (showStylesCard) {
                item(key = "styles_gallery", contentType = "styles_gallery") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(28.dp))
                            .background(palette.stage)
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "Curated Glass Finishes (GlassStyles)",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = (-0.3).sp,
                            color = palette.foreground,
                        )
                        DemoGlassStylesGalleryExtra()
                    }
                }
            }

            items(
                items = rows,
                key = { row -> row.joinToString("_") { it.slug } },
                contentType = { "tile_row_$columns" },
            ) { rowSpecs ->
                if (columns == 1) {
                    val spec = rowSpecs.first()
                    ComponentShowcaseTile(
                        spec = spec,
                        showInspector = spec.slug == "button",
                        onOpen = { onOpenComponent(spec.slug) },
                    )
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        rowSpecs.forEach { spec ->
                            Box(modifier = Modifier.weight(1f)) {
                                ComponentShowcaseTile(
                                    spec = spec,
                                    showInspector = spec.slug == "button",
                                    onOpen = { onOpenComponent(spec.slug) },
                                )
                            }
                        }
                        repeat(columns - rowSpecs.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            item(key = "footer", contentType = "footer") {
                Spacer(Modifier.height(8.dp))
                SiteFooter(onNavigateComponents = {})
                Spacer(Modifier.navigationBarsPadding().height(56.dp))
            }
        }
    }
}

@Composable
private fun PillChip(
    label: String,
    active: Boolean,
    accent: Color,
    onClick: () -> Unit,
) {
    val palette = LocalSitePalette.current
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (active) accent.copy(alpha = 0.16f) else palette.surface)
            .border(
                1.dp,
                if (active) accent.copy(alpha = 0.5f) else palette.border,
                RoundedCornerShape(999.dp),
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 5.dp),
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
            color = if (active) accent else palette.mutedForeground,
        )
    }
}

/** Lightweight optional FPS meter (0% CPU when hidden). */
@Composable
private fun LiveFpsBadge() {
    val palette = LocalSitePalette.current
    var fps by remember { mutableIntStateOf(60) }

    LaunchedEffect(Unit) {
        var frames = 0
        var windowStart = 0L
        while (true) {
            withFrameNanos { now ->
                if (windowStart == 0L) windowStart = now
                frames++
                val elapsedNs = now - windowStart
                if (elapsedNs >= 500_000_000L) {
                    fps = ((frames * 1_000_000_000L) / elapsedNs).toInt().coerceIn(1, 240)
                    frames = 0
                    windowStart = now
                }
            }
        }
    }

    val badgeColor = when {
        fps >= 55 -> Color(0xFF10B981)
        fps >= 40 -> Color(0xFFF59E0B)
        else -> Color(0xFFEF4444)
    }
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(badgeColor.copy(alpha = 0.14f))
            .border(1.dp, badgeColor.copy(alpha = 0.45f), RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(badgeColor),
        )
        Text(
            text = "$fps FPS",
            fontSize = 11.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.SemiBold,
            color = palette.foreground,
        )
    }
}

@Composable
private fun ComponentShowcaseTile(
    spec: ComponentSpec,
    showInspector: Boolean,
    onOpen: () -> Unit,
) {
    val palette = LocalSitePalette.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(palette.stage),
    ) {
        // Live interactive component stage
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            ComponentHeroDemo(
                slug = spec.slug,
                showInspector = showInspector,
            )
        }

        // Tile footer with Verb badge, Title, Signature, and Open arrow circle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOpen)
                .padding(start = 22.dp, end = 22.dp, top = 8.dp, bottom = 22.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = spec.title,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.4).sp,
                        color = palette.foreground,
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(palette.foreground.copy(alpha = 0.07f))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                    ) {
                        Text(
                            text = spec.verb,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Medium,
                            color = palette.mutedForeground,
                        )
                    }
                }
                Text(
                    text = spec.signature,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    color = palette.mutedForeground,
                )
            }

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(palette.foreground.copy(alpha = 0.07f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open ${spec.title}",
                    tint = palette.foreground,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}
