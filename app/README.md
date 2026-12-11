# `:app` Liquid Glass Showcase Application

Interactive Android Jetpack Compose showcase app (`com.onemorethink.liquidglass.demo`) replicating [liquidglass.onemorethink.dev](https://liquidglass.onemorethink.dev) and all 22 live component demos.

## Packages

- `theme` — `SiteTheme` (`SitePalettes.Light` / `SitePalettes.Dark`, `StageBackdropStyle` 5 cached optical backdrops, `SiteRivet`, `FineArchitecturalGrid`)
- `chrome` — `SiteChrome` (`GazaBand`, responsive `SiteHeader`, `FrameSection`, `SiteFooter`)
- `demos` — `ComponentCatalog`, `DemosPart1`, `DemosPart2`, `DemosPart3`, `DemosExtra`, `DemosStyles` (all 22 live hero demos + 22/22 extra variants + 10-Finish `GlassStyles` Gallery, Pull Ruler, iOS Widgets, Select Multi-Picker, & AGSL Optics Tuner)
- `screens` — Responsive phone/foldable/tablet `LandingScreen`, `ComponentGridScreen` (1/2/3-column grid + category filters + backdrop/haptics/FPS studio bar), `ComponentDetailScreen`
- `MainActivity.kt` — Edge-to-edge host wiring startup AGSL prewarming, `LiquidGlassSiteTheme`, `GlassSweepHost`, `GlassPopupOverlayHost`, `LocalGlassTempo`, `LocalGlassHapticsEnabled`, `LocalGlassReducedMotion`, `LocalStageBackdrop`, and `GlassToaster`
