# Keep Liquid Glass AGSL shader classes & entry points intact if minification is enabled
-keep class com.onemorethink.liquidglass.** { *; }

# Keep Compose GraphicsLayer & Android AGSL RenderEffect/RuntimeShader internals safe under R8
-keep class androidx.compose.ui.graphics.layer.** { *; }
-dontwarn android.graphics.RenderEffect
-dontwarn android.graphics.RuntimeShader
