package com.onemorethink.liquidglass.demo.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassAccordionVariant
import com.onemorethink.liquidglass.components.GlassCarouselOrientation
import com.onemorethink.liquidglass.controls.GlassSwitch
import com.onemorethink.liquidglass.demo.demos.ComponentCatalog
import com.onemorethink.liquidglass.demo.demos.ComponentHeroDemo
import com.onemorethink.liquidglass.demo.demos.DemoAccordionHero
import com.onemorethink.liquidglass.demo.demos.DemoActionButtonClearExtra
import com.onemorethink.liquidglass.demo.demos.DemoBadgePaletteExtra
import com.onemorethink.liquidglass.demo.demos.DemoButtonExtra
import com.onemorethink.liquidglass.demo.demos.DemoButtonGroupVerticalExtra
import com.onemorethink.liquidglass.demo.demos.DemoButtonPullRulerExtra
import com.onemorethink.liquidglass.demo.demos.DemoCardWidgetsExtra
import com.onemorethink.liquidglass.demo.demos.DemoCarouselHero
import com.onemorethink.liquidglass.demo.demos.DemoCheckboxColorsExtra
import com.onemorethink.liquidglass.demo.demos.DemoDateReelTimeExtra
import com.onemorethink.liquidglass.demo.demos.DemoDialogAlertExtra
import com.onemorethink.liquidglass.demo.demos.DemoDropdownMenuHero
import com.onemorethink.liquidglass.demo.demos.DemoGlassStylesGalleryExtra
import com.onemorethink.liquidglass.demo.demos.DemoInputStyledExtra
import com.onemorethink.liquidglass.demo.demos.DemoMenuSidesExtra
import com.onemorethink.liquidglass.demo.demos.DemoPopoverStyledExtra
import com.onemorethink.liquidglass.demo.demos.DemoRangeSliderColorsExtra
import com.onemorethink.liquidglass.demo.demos.DemoSearchStyledExtra
import com.onemorethink.liquidglass.demo.demos.DemoSelectMultiExtra
import com.onemorethink.liquidglass.demo.demos.DemoSlideToConfirmCompactExtra
import com.onemorethink.liquidglass.demo.demos.DemoSweepDirectionsExtra
import com.onemorethink.liquidglass.demo.demos.DemoSwitchColorsExtra
import com.onemorethink.liquidglass.demo.demos.DemoTabsVerticalExtra
import com.onemorethink.liquidglass.demo.demos.DemoToastTypesExtra
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.engine.GlassTempo

/**
 * Interactive component playground for exploring all 22 components in detail:
 * - Adaptive tablet/foldable centered container (`960dp` max width) + IME & display-cutout insets
 * - Live hero showcase + Quick Tempo switch (where supported)
 * - Extra interactive variants for 22/22 components + 10-finish Liquid Glass Style Gallery!
 */
@Composable
fun ComponentDetailScreen(
    slug: String,
    tempo: GlassTempo,
    onToggleTempo: (Boolean) -> Unit,
    onBack: () -> Unit,
    onSelectSlug: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSitePalette.current
    val all = ComponentCatalog.all
    val index = all.indexOfFirst { it.slug == slug }.coerceAtLeast(0)
    val spec = all[index]
    val prev = all.getOrNull(index - 1)
    val next = all.getOrNull(index + 1)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
            .displayCutoutPadding()
            .imePadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // Top navigation bar: Back to Components + Prev / Next pager
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(palette.stage)
                        .border(1.dp, palette.border, RoundedCornerShape(999.dp))
                        .clickable(onClick = onBack)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = palette.foreground,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "Components",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.foreground,
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${index + 1} / ${all.size}",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = palette.mutedForeground,
                    )
                    PagerCircleButton(
                        enabled = prev != null,
                        onClick = { prev?.let { onSelectSlug(it.slug) } },
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Previous component",
                            tint = palette.foreground.copy(alpha = if (prev != null) 1f else 0.3f),
                            modifier = Modifier.size(15.dp),
                        )
                    }
                    PagerCircleButton(
                        enabled = next != null,
                        onClick = { next?.let { onSelectSlug(it.slug) } },
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Next component",
                            tint = palette.foreground.copy(alpha = if (next != null) 1f else 0.3f),
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }

            // Title + Verb + Kotlin composable name + Signature
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(palette.brand.copy(alpha = 0.14f))
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text = spec.verb,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.brand,
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(palette.code)
                            .border(1.dp, palette.border, RoundedCornerShape(999.dp))
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text = spec.kotlinName,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            color = palette.mutedForeground,
                        )
                    }
                }

                Text(
                    text = spec.title,
                    fontSize = 32.sp,
                    lineHeight = 36.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.9).sp,
                    color = palette.foreground,
                )
                Text(
                    text = spec.signature,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = palette.mutedForeground,
                )
            }

            // Inline Quick Tempo switch for components with tempo support
            if (spec.hasTempo) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(palette.stage)
                        .border(1.dp, palette.border, RoundedCornerShape(20.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                        Text("Quick Tempo", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = palette.foreground)
                        Text("Emil Kowalski's timings: in by 250ms, out by 200ms", fontSize = 12.sp, color = palette.mutedForeground)
                    }
                    GlassSwitch(
                        checked = tempo == GlassTempo.Quick,
                        onCheckedChange = onToggleTempo,
                        accentColor = Color(0xFFFF9500),
                    )
                }
            }

            // Main Hero Live Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(palette.stage)
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                ComponentHeroDemo(
                    slug = spec.slug,
                    showInspector = spec.slug == "button",
                )
            }

            // Interactive Variants / Live Optics Tuner sections covering ALL 22/22 components!
            val variantTitle = when (spec.slug) {
                "button" -> "Optics Tuner & Tinted Variant"
                "action-button" -> "Clear Glass Async Merge"
                "tabs" -> "Vertical Orientation"
                "badge" -> "Tinted & Clear Palette"
                "slide-to-confirm" -> "Compact XL with Gooey Fill & Auto-Reset"
                "card" -> "iOS Widgets over Static Wallpaper"
                "slider" -> "Sizes & Accent Palette"
                "switch" -> "Sizes & Accent Palette"
                "checkbox" -> "Shapes & Accent Palette"
                "select" -> "Multi-Select Gooey Stretch Playground"
                "button-group" -> "Vertical Shared Body"
                "dropdown-menu" -> "Stretch Opening Mode (over = false)"
                "popover" -> "Top & Bottom Unfolding Cards"
                "menu" -> "Opening Sides (Top & Bottom)"
                "search" -> "4-Layer Command Palette"
                "input" -> "Sizes, Leading Icons & Validation Shake"
                "dialog" -> "Destructive Alert Variant"
                "accordion" -> "Morphing Pills Variant"
                "toast" -> "Semantic Toast Types"
                "date-reel" -> "24-Hour Alarm Time Wheel"
                "carousel" -> "Vertical Orientation"
                "sweep" -> "Directional Distortion Waves"
                else -> null
            }

            if (variantTitle != null) {
                DetailSectionCard(title = variantTitle) {
                    when (spec.slug) {
                        "button" -> DemoButtonExtra()
                        "action-button" -> DemoActionButtonClearExtra()
                        "tabs" -> DemoTabsVerticalExtra()
                        "badge" -> DemoBadgePaletteExtra()
                        "slide-to-confirm" -> DemoSlideToConfirmCompactExtra()
                        "card" -> DemoCardWidgetsExtra()
                        "slider" -> DemoRangeSliderColorsExtra()
                        "switch" -> DemoSwitchColorsExtra()
                        "checkbox" -> DemoCheckboxColorsExtra()
                        "select" -> DemoSelectMultiExtra()
                        "button-group" -> DemoButtonGroupVerticalExtra()
                        "dropdown-menu" -> DemoDropdownMenuHero(over = false)
                        "popover" -> DemoPopoverStyledExtra()
                        "menu" -> DemoMenuSidesExtra()
                        "search" -> DemoSearchStyledExtra()
                        "input" -> DemoInputStyledExtra()
                        "dialog" -> DemoDialogAlertExtra()
                        "accordion" -> DemoAccordionHero(GlassAccordionVariant.Pills)
                        "toast" -> DemoToastTypesExtra()
                        "date-reel" -> DemoDateReelTimeExtra()
                        "carousel" -> DemoCarouselHero(GlassCarouselOrientation.Vertical)
                        "sweep" -> DemoSweepDirectionsExtra()
                    }
                }
            }

            // Curated 10-Finish Liquid Glass Style Gallery on Button & Card playgrounds
            if (spec.slug == "button" || spec.slug == "card") {
                DetailSectionCard(title = "10 Curated Liquid Glass Finishes (GlassStyles)") {
                    DemoGlassStylesGalleryExtra()
                }
            }

            // Signature `/docs` demo for Button: 61-tick Rubber-Band Pull Ruler (`glass-button-pull.tsx`)
            if (spec.slug == "button") {
                DetailSectionCard(title = "Rubber-Band Pull & Gel Recoil") {
                    DemoButtonPullRulerExtra()
                }
            }

            Spacer(Modifier.height(72.dp))
        }
    }
}

@Composable
private fun DetailSectionCard(
    title: String,
    content: @Composable () -> Unit,
) {
    val palette = LocalSitePalette.current
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-0.3).sp,
            color = palette.foreground,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(palette.stage)
                .padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}

@Composable
private fun PagerCircleButton(
    enabled: Boolean,
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    val palette = LocalSitePalette.current
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(palette.stage)
            .border(1.dp, palette.border, CircleShape)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
