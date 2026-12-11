package com.onemorethink.liquidglass.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.onemorethink.liquidglass.components.GlassToaster
import com.onemorethink.liquidglass.components.LocalGlassToast
import com.onemorethink.liquidglass.components.rememberGlassToastController
import com.onemorethink.liquidglass.controls.ControlGlassShader
import com.onemorethink.liquidglass.demo.chrome.SiteHeader
import com.onemorethink.liquidglass.demo.screens.ComponentDetailScreen
import com.onemorethink.liquidglass.demo.screens.ComponentGridScreen
import com.onemorethink.liquidglass.demo.screens.LandingScreen
import com.onemorethink.liquidglass.demo.theme.LiquidGlassSiteTheme
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.demo.theme.StageBackdropStyle
import com.onemorethink.liquidglass.effects.GlassGatherShader
import com.onemorethink.liquidglass.effects.GlassSweepHost
import com.onemorethink.liquidglass.effects.GlassWaveShader
import com.onemorethink.liquidglass.engine.GlassEngineShader
import com.onemorethink.liquidglass.engine.GlassTempo
import com.onemorethink.liquidglass.engine.LocalGlassHapticsEnabled
import com.onemorethink.liquidglass.engine.LocalGlassReducedMotion
import com.onemorethink.liquidglass.engine.LocalGlassTempo
import com.onemorethink.liquidglass.engine.rememberSystemReducedMotion
import com.onemorethink.liquidglass.popup.GlassPopupOverlayHost
import com.onemorethink.liquidglass.popup.rememberGlassPopupOverlayController

private sealed interface DemoRoute {
    data object Landing : DemoRoute
    data object Components : DemoRoute
    data class Detail(val slug: String) : DemoRoute
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiquidGlassShowcaseApp()
        }
    }
}

@Composable
private fun LiquidGlassShowcaseApp() {
    val systemDark = isSystemInDarkTheme()
    val systemReducedMotion = rememberSystemReducedMotion()
    var isDark by remember { mutableStateOf(systemDark) }
    var tempo by remember { mutableStateOf(GlassTempo.Default) }
    var stageBackdrop by remember { mutableStateOf(StageBackdropStyle.Grid) }
    var hapticsEnabled by remember { mutableStateOf(true) }
    var route by remember { mutableStateOf<DemoRoute>(DemoRoute.Landing) }
    val toastController = rememberGlassToastController()
    val popupOverlay = rememberGlassPopupOverlayController()

    // Pre-compile all pooled AGSL RuntimeShaders once on startup so first scroll & tap have 0ms compile jank!
    LaunchedEffect(Unit) {
        GlassEngineShader.prewarm()
        ControlGlassShader.prewarm()
        GlassGatherShader.prewarm()
        GlassWaveShader.prewarm()
    }

    val view = LocalView.current
    SideEffect {
        val window = (view.context as? ComponentActivity)?.window ?: return@SideEffect
        val insets = WindowCompat.getInsetsController(window, view)
        insets.isAppearanceLightStatusBars = !isDark
        insets.isAppearanceLightNavigationBars = !isDark
    }

    BackHandler(enabled = route !is DemoRoute.Landing) {
        route = when (route) {
            is DemoRoute.Detail -> DemoRoute.Components
            is DemoRoute.Components -> DemoRoute.Landing
            is DemoRoute.Landing -> DemoRoute.Landing
        }
    }

    // Dismiss open popups before navigating back
    BackHandler(enabled = popupOverlay.hasOpenPopups) {
        popupOverlay.dismissTop()
    }

    LiquidGlassSiteTheme(darkTheme = isDark) {
        CompositionLocalProvider(
            LocalGlassTempo provides tempo,
            LocalGlassToast provides toastController,
            LocalGlassHapticsEnabled provides hapticsEnabled,
            LocalGlassReducedMotion provides systemReducedMotion,
            LocalStageBackdrop provides stageBackdrop,
        ) {
            GlassSweepHost {
                val palette = LocalSitePalette.current
                GlassPopupOverlayHost(controller = popupOverlay) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(palette.background),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .statusBarsPadding(),
                        ) {
                            SiteHeader(
                                currentTab = if (route is DemoRoute.Landing) "home" else "components",
                                onNavigateHome = { route = DemoRoute.Landing },
                                onNavigateComponents = { route = DemoRoute.Components },
                                isDark = isDark,
                                onToggleTheme = { isDark = !isDark },
                                tempo = tempo,
                                onToggleTempo = {
                                    tempo = if (tempo == GlassTempo.Default) GlassTempo.Quick else GlassTempo.Default
                                },
                            )

                            Box(modifier = Modifier.weight(1f)) {
                                when (val current = route) {
                                    DemoRoute.Landing -> LandingScreen(
                                        onNavigateComponents = { route = DemoRoute.Components },
                                        onOpenComponent = { slug -> route = DemoRoute.Detail(slug) },
                                    )
                                    DemoRoute.Components -> ComponentGridScreen(
                                        tempo = tempo,
                                        onToggleTempo = { quick ->
                                            tempo = if (quick) GlassTempo.Quick else GlassTempo.Default
                                        },
                                        stageBackdrop = stageBackdrop,
                                        onSelectStageBackdrop = { stageBackdrop = it },
                                        hapticsEnabled = hapticsEnabled,
                                        onToggleHaptics = { hapticsEnabled = it },
                                        onOpenComponent = { slug -> route = DemoRoute.Detail(slug) },
                                    )
                                    is DemoRoute.Detail -> ComponentDetailScreen(
                                        slug = current.slug,
                                        tempo = tempo,
                                        onToggleTempo = { quick ->
                                            tempo = if (quick) GlassTempo.Quick else GlassTempo.Default
                                        },
                                        onBack = { route = DemoRoute.Components },
                                        onSelectSlug = { slug -> route = DemoRoute.Detail(slug) },
                                    )
                                }
                            }
                        }

                        // Global GlassToaster overlay (triggers page-gather ripple on arrival!)
                        GlassToaster(
                            controller = toastController,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .navigationBarsPadding(),
                        )
                    }
                }
            }
        }
    }
}
