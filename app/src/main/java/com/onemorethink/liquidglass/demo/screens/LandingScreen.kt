package com.onemorethink.liquidglass.demo.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassSlideSize
import com.onemorethink.liquidglass.components.GlassSlideToConfirm
import com.onemorethink.liquidglass.demo.chrome.FrameSection
import com.onemorethink.liquidglass.demo.chrome.GazaBand
import com.onemorethink.liquidglass.demo.chrome.SiteFooter
import com.onemorethink.liquidglass.demo.demos.ComponentCatalog
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.effects.LocalGlassSweep
import com.onemorethink.liquidglass.effects.SweepFrom
import com.onemorethink.liquidglass.effects.SweepTune
import kotlinx.coroutines.delay

/**
 * 1:1 recreation of the landing page (`src/routes/{-$locale}/index.tsx`) from
 * https://liquidglass.onemorethink.dev:
 * - Top `GazaBand` marquee (auto-pauses on Reduced Motion)
 * - Hero promise + XL `GlassSlideToConfirm` wired to `pullPage` lean & `LANDING_TURN` Distortion Wave
 * - "The components." clickable index of all 22 components
 * - "Built to stay out of your way" responsive 1-col / 3-col fact showcase
 * - Quick-start Kotlin / Jetpack Compose inset panel + `SiteFooter`
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LandingScreen(
    onNavigateComponents: () -> Unit,
    onOpenComponent: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSitePalette.current
    val sweep = LocalGlassSweep.current
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isWide = screenWidthDp >= 720
    val isCompact = screenWidthDp < 360
    var slideOrigin by remember { mutableStateOf<Offset?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
            .displayCutoutPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        GazaBand()

        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth(),
        ) {
            // ── Hero: one promise, then the glass (exact clean page surface matching liquidglass.onemorethink.dev) ──
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = if (isWide) 560.dp else 500.dp)
                    .background(palette.background)
                    .padding(horizontal = 24.dp, vertical = 56.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "Glass that bends\nthe page.",
                    fontSize = when {
                        isWide -> 54.sp
                        isCompact -> 36.sp
                        else -> 44.sp
                    },
                    lineHeight = when {
                        isWide -> 56.sp
                        isCompact -> 38.sp
                        else -> 45.sp
                    },
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-1.6).sp,
                    textAlign = TextAlign.Center,
                    color = palette.foreground,
                )

                Spacer(Modifier.height(18.dp))

                Text(
                    text = "Android Jetpack Compose components drawn in AGSL.",
                    fontSize = if (isCompact) 16.sp else 18.sp,
                    lineHeight = 26.sp,
                    textAlign = TextAlign.Center,
                    color = palette.mutedForeground,
                    modifier = Modifier.widthIn(max = 360.dp),
                )

            Spacer(Modifier.height(44.dp))

            // Exact 1:1 full confirm sequence:
            // 1. Dragging bends page inward (`updatePull`) + track swells like elastic membrane
            // 2. Reaching end collapses track & shows spinner (`onConfirm` waits 360ms)
            // 3. Thumb dissolves to dark/white disc, chevron morphs to check, pops & flashes halo (`onConfirmedVisual`)
            // 4. After 380ms beat, Distortion Wave bursts radially from the thumb to open Components!
            GlassSlideToConfirm(
                label = "Slide to explore",
                pendingLabel = "Opening",
                successLabel = "Opening",
                size = GlassSlideSize.Xl,
                fill = false,
                fillColor = if (palette.isDark) Color.White else Color(0xFF171717),
                fillInkColor = if (palette.isDark) Color(0xFF171717) else Color.White,
                onProgress = { progress, origin ->
                    slideOrigin = origin
                    sweep?.updatePull(progress, origin)
                },
                onConfirm = {
                    delay(360L)
                },
                onConfirmedVisual = { endOrigin ->
                    val origin = slideOrigin ?: endOrigin
                    if (sweep != null) {
                        sweep.sweep(
                            from = SweepFrom.Center,
                            originPx = origin,
                            tune = SweepTune.LandingTurn,
                            onChange = onNavigateComponents,
                        )
                    } else {
                        onNavigateComponents()
                    }
                },
                modifier = Modifier.widthIn(max = 360.dp),
            )
        }

        // ── The set as a line of names, each one opening its live demo ──
        FrameSection {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 56.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(28.dp),
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = palette.foreground, fontWeight = FontWeight.SemiBold)) {
                            append("The components. ")
                        }
                        withStyle(SpanStyle(color = palette.mutedForeground, fontWeight = FontWeight.Normal)) {
                            append("Each one does a single thing the others don't. Nothing repeats, so picking one takes a second.")
                        }
                    },
                    fontSize = 24.sp,
                    lineHeight = 30.sp,
                    letterSpacing = (-0.5).sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(max = 380.dp),
                )

                FlowRow(
                    modifier = Modifier.widthIn(max = 520.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    ComponentCatalog.all.forEach { spec ->
                        Text(
                            text = spec.title,
                            fontSize = 15.sp,
                            color = palette.mutedForeground,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onOpenComponent(spec.slug) }
                                .padding(horizontal = 4.dp, vertical = 2.dp),
                        )
                    }
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onNavigateComponents)
                            .padding(horizontal = 4.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "All components",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = palette.foreground,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = palette.foreground,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }
        }

        // ── Facts: three numbers and a lot of air ──
        FrameSection {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 56.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(40.dp),
            ) {
                Text(
                    text = "Built to stay out of your way",
                    fontSize = 30.sp,
                    lineHeight = 34.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.8).sp,
                    textAlign = TextAlign.Center,
                    color = palette.foreground,
                )

                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.TopCenter) {
                            FactBlock(
                                fig = "Fig 0.1",
                                stat = "AGSL",
                                title = "for real optics",
                                body = "Pooled RuntimeShaders run zero-trig spiral frost, SDF refraction, chromatic dispersion, and live rim mirroring on GPU.",
                            )
                        }
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.TopCenter) {
                            FactBlock(
                                fig = "Fig 0.2",
                                stat = "1",
                                title = "RenderNode cache",
                                body = "Zero-copy GraphicsLayer backdrops & idle lens caching keep scroll at 120fps and 0% CPU when nothing moves.",
                            )
                        }
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.TopCenter) {
                            FactBlock(
                                fig = "Fig 0.3",
                                stat = "Canvas",
                                title = "when it can't",
                                body = "On Android 8–12 without RuntimeShader, every component keeps a glossy Fresnel Compose Canvas look. Never a blank box.",
                            )
                        }
                    }
                } else {
                    FactBlock(
                        fig = "Fig 0.1",
                        stat = "AGSL",
                        title = "for real optics",
                        body = "Pooled RuntimeShaders run zero-trig spiral frost, SDF refraction, chromatic dispersion, and live rim mirroring on GPU.",
                    )
                    FactBlock(
                        fig = "Fig 0.2",
                        stat = "1",
                        title = "RenderNode cache",
                        body = "Zero-copy GraphicsLayer backdrops & idle lens caching keep scroll at 120fps and 0% CPU when nothing moves.",
                    )
                    FactBlock(
                        fig = "Fig 0.3",
                        stat = "Canvas",
                        title = "when it can't",
                        body = "On Android 8–12 without RuntimeShader, every component keeps a glossy Fresnel Compose Canvas look. Never a blank box.",
                    )
                }
            }
        }

        // ── Quick-start inset panel ──
        FrameSection {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.verticalGradient(listOf(palette.background, palette.muted)))
                    .padding(horizontal = 20.dp, vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                Text(
                    text = "Drop into Compose",
                    fontSize = 28.sp,
                    lineHeight = 32.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.6).sp,
                    textAlign = TextAlign.Center,
                    color = palette.foreground,
                )
                Text(
                    text = "Include the :liquid-glass Gradle module, wrap your root with GlassSweepHost + GlassPopupOverlayHost, and apply any of the 10 GlassStyles presets.",
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    textAlign = TextAlign.Center,
                    color = palette.mutedForeground,
                    modifier = Modifier.widthIn(max = 420.dp),
                )

                CodeCard(
                    title = "build.gradle.kts",
                    code = "implementation(project(\":liquid-glass\"))",
                )

                CodeCard(
                    title = "Toolbar.kt",
                    code = """
                        import com.onemorethink.liquidglass.components.*
                        import com.onemorethink.liquidglass.engine.*
                        import com.onemorethink.liquidglass.popup.*

                        GlassPopupOverlayHost {
                            GlassBackdropHost(staticBackdrop = true, backdrop = { Background() }) {
                                GlassButton(
                                    onClick = ::save,
                                    text = "Save",
                                    preset = GlassStyles.GlisseBezel,
                                )
                            }
                        }
                    """.trimIndent(),
                )
            }
        }

        SiteFooter(onNavigateComponents = onNavigateComponents)
        Spacer(Modifier.navigationBarsPadding().height(24.dp))
        }
    }
}

@Composable
private fun FactBlock(
    fig: String,
    stat: String,
    title: String,
    body: String,
) {
    val palette = LocalSitePalette.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.widthIn(max = 300.dp),
    ) {
        Text(
            text = fig,
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
            color = palette.mutedForeground,
        )
        Spacer(Modifier.height(14.dp))
        Text(
            text = stat,
            fontSize = 56.sp,
            lineHeight = 58.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-2.4).sp,
            color = palette.foreground,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            color = palette.foreground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = body,
            fontSize = 14.sp,
            lineHeight = 21.sp,
            textAlign = TextAlign.Center,
            color = palette.mutedForeground,
        )
    }
}

@Composable
private fun CodeCard(title: String, code: String) {
    val palette = LocalSitePalette.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(palette.code)
            .border(1.dp, palette.border, RoundedCornerShape(16.dp)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 9.dp),
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = palette.mutedForeground,
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(palette.border),
        )
        Text(
            text = code,
            fontSize = 12.sp,
            lineHeight = 18.sp,
            fontFamily = FontFamily.Monospace,
            color = palette.foreground,
            modifier = Modifier.padding(14.dp),
        )
    }
}
