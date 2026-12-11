# Liquid Glass UI for Kotlin (Android Jetpack Compose + AGSL)

1:1 Kotlin + Jetpack Compose + AGSL `RuntimeShader` recreation of [liquidglass.onemorethink.dev](https://liquidglass.onemorethink.dev) (v3.4 Beta).

## Architecture

- **`:liquid-glass`** — Standalone reusable Android library module containing:
  - **Core Optical Engine (`engine/`)**: Full AGSL port of `engine.ts` (`GlassEngineShader`) with SDF rounded geometry, per-corner radii, single/chained budding droplets (`BUD`), gooey morphing blob + neck, 2-slot Cohesion fusion, 3 refraction bend modes (`Edge`, `Radial`, `Bezel`), 32-tap golden-angle spiral frost, chromatic dispersion, live environmental rim mirroring, 3 inner shading bands, Fresnel + studio/aimed rim lights, press `GLOW` + halo, and pointer `LIGHT`.
  - **Zero-Copy Backdrop (`GlassBackdropHost`)**: Captures live backdrop layers via Compose `rememberGraphicsLayer()` (`RenderNode`) on Android 13+ (API 33+) with automatic Canvas fallback on Android 8–12 (API 26–32).
  - **Dedicated Optical Controls (`controls/`)**: Dedicated `ControlGlassShader` powering `GlassRangeSlider`, `GlassSwitch`, and `GlassCheckbox`.
  - **Whole-Screen Optical Effects (`effects/`)**: `GlassGatherShader` (inward page lean + shockwave ripple), `GlassWaveModel` + `GlassWaveShader` (Distortion Wave + twinkling particle pass + Cosine-Palette Fresnel Band for Light/Dark theme sweep), hosted by `GlassSweepHost`.
  - **Popups (`popup/`)**: `GlassPopupOverlayHost` (same-window live backdrop refraction) + `GlassPopupHost` (`Stretch`, `Morph`, `Grow` openings), `GlassSelect`, `GlassDropdownMenu`, `GlassPopover`, and `GlassMenu`.
  - **All 22 Components (`components/`, `controls/`, `popup/`, `effects/`)**:

| # | Component | Verb | Kotlin API |
|---|-----------|------|------------|
| 1 | Button | Press | `GlassButton` |
| 2 | Action Button | Merge | `GlassActionButton` |
| 3 | Tabs | Travel | `GlassTabs` |
| 4 | Badge | Flow | `GlassBadge` |
| 5 | Slide to Confirm | Drag | `GlassSlideToConfirm` |
| 6 | Card | Hold | `GlassCard` |
| 7 | Slider | Slide | `GlassRangeSlider` |
| 8 | Switch | Flip | `GlassSwitch` |
| 9 | Checkbox | Tick | `GlassCheckbox` |
| 10 | Select | Stretch | `GlassSelect` |
| 11 | Button Group | Share | `GlassButtonGroup` |
| 12 | Dropdown Menu | Open | `GlassDropdownMenu` |
| 13 | Popover | Unfold | `GlassPopover` |
| 14 | Menu | Grow | `GlassMenu` |
| 15 | Search | Find | `GlassSearch` |
| 16 | Input | Type | `GlassInput` |
| 17 | Dialog | Rise | `GlassDialog` |
| 18 | Accordion | Expand | `GlassAccordion` |
| 19 | Toast | Arrive | `GlassToaster` / `LocalGlassToast` |
| 20 | Date Reel | Spin | `GlassDateReel` |
| 21 | Carousel | Browse | `GlassCarousel` |
| 22 | Sweep | Turn | `GlassSweepHost` / `GlassSweepController` |

- **`:app`** — Interactive 1:1 Showcase App containing:
  - Landing Page (`LandingScreen`) with `GazaBand` marquee, Hero `GlassSlideToConfirm` wired to `pullPage` lean + `LANDING_TURN` Distortion Wave sweep, clickable component index, 3-fact showcase, and quick-start snippet.
  - Component Showcase Grid (`ComponentGridScreen`) displaying all 22 live interactive showcase tiles from `/docs` with Light/Dark Band sweep theme toggle and `Quick` tempo toggle.
  - Component Playground (`ComponentDetailScreen`) with interactive variants and live AGSL Optics Tuner (refraction, dispersion, tint, frost blur, and bezel refraction mode).

## Building & Running

1. Open `liquid-glass-kotlin/` in **Android Studio** (Ladybug 2024.2+ / Meerkat) with **JDK 17** and **Android SDK 35**.
2. Sync Gradle (`AGP 8.7.3`, `Kotlin 2.1.0`, `Compose BOM 2025.02.00`, `minSdk 26`, `compileSdk 35`).
3. Run the `:app` configuration on an Android 13+ (API 33+) device or emulator for full hardware-accelerated AGSL `RuntimeShader` optics (API 26–32 automatically uses Compose Canvas fallbacks).

## Quick Usage

```kotlin
GlassSweepHost {
    GlassPopupOverlayHost {
        GlassBackdropHost(backdrop = { MyBackground() }) {
            GlassButton(
                onClick = { /* action */ },
                text = "Play",
                size = GlassButtonSize.Xl,
                tint = 0f,
            )
        }
    }
}
```
