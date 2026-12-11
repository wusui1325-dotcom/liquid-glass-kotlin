package com.onemorethink.liquidglass.demo.demos

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassAccordion
import com.onemorethink.liquidglass.components.GlassAccordionItemData
import com.onemorethink.liquidglass.components.GlassAccordionVariant
import com.onemorethink.liquidglass.components.GlassActionButton
import com.onemorethink.liquidglass.components.GlassActionSize
import com.onemorethink.liquidglass.components.GlassActionSweep
import com.onemorethink.liquidglass.components.GlassButton
import com.onemorethink.liquidglass.components.GlassButtonSize
import com.onemorethink.liquidglass.components.GlassCarousel
import com.onemorethink.liquidglass.components.GlassCarouselOrientation
import com.onemorethink.liquidglass.components.GlassDateReel
import com.onemorethink.liquidglass.components.GlassDateReelMode
import com.onemorethink.liquidglass.components.GlassDialog
import com.onemorethink.liquidglass.components.GlassDialogAction
import com.onemorethink.liquidglass.components.GlassDialogActionVariant
import com.onemorethink.liquidglass.components.GlassIconPosition
import com.onemorethink.liquidglass.components.GlassInput
import com.onemorethink.liquidglass.components.GlassInputSize
import com.onemorethink.liquidglass.components.GlassToastType
import com.onemorethink.liquidglass.components.LocalGlassToast
import com.onemorethink.liquidglass.demo.theme.FineArchitecturalGrid
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.effects.LocalGlassSweep
import com.onemorethink.liquidglass.effects.SweepFrom
import com.onemorethink.liquidglass.engine.GlassBackdropHost
import com.onemorethink.liquidglass.engine.GlassMaterial
import kotlinx.coroutines.delay

// ── 17. Dialog (Rise) — glass-dialog-basic.tsx ──

@Composable
fun DemoDialogHero() {
    val palette = LocalSitePalette.current
    var open by remember { mutableStateOf(false) }
    var boardName by remember { mutableStateOf("Spring launch") }
    var draft by remember { mutableStateOf("Spring launch") }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassButton(
                    onClick = {
                        draft = boardName
                        open = true
                    },
                    text = boardName,
                    size = GlassButtonSize.Lg,
                    icon = { Icon(Icons.Rounded.Edit, null, modifier = Modifier.size(16.dp)) },
                    iconPosition = GlassIconPosition.Start,
                )
            }
        },
    )

    GlassDialog(
        open = open,
        onDismissRequest = { open = false },
        title = "Rename Board",
        description = "Everyone on the team will see the new name.",
        actions = listOf(
            GlassDialogAction("Cancel", GlassDialogActionVariant.Quiet) { open = false },
            GlassDialogAction("Save", GlassDialogActionVariant.Solid) {
                if (draft.isNotBlank()) boardName = draft.trim()
                open = false
            },
        ),
        body = {
            GlassInput(
                value = draft,
                onValueChange = { draft = it },
                placeholder = "Board name",
                size = GlassInputSize.Md,
            )
        },
    )
}

@Composable
fun DemoDialogAlertExtra() {
    var open by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        GlassButton(
            onClick = { open = true },
            text = "Delete Workspace",
            material = GlassMaterial.Tinted,
            tintedColor = Color(0xFFFF383C),
            size = GlassButtonSize.Md,
        )
    }
    GlassDialog(
        open = open,
        onDismissRequest = { open = false },
        title = "Delete Workspace?",
        description = "This action cannot be undone. All boards and drafts will be removed permanently.",
        alert = true,
        icon = { Icon(Icons.Rounded.DeleteForever, null, tint = Color(0xFFFF383C), modifier = Modifier.size(24.dp)) },
        actions = listOf(
            GlassDialogAction("Cancel", GlassDialogActionVariant.Quiet) { open = false },
            GlassDialogAction("Delete", GlassDialogActionVariant.Destructive) { open = false },
        ),
    )
}

// ── 18. Accordion (Expand / Part) — glass-accordion-basic.tsx & glass-accordion-tiles.tsx ──

private val PILLARS = listOf(
    GlassAccordionItemData("shahada", "Shahada", "The testimony that there is no god but Allah, and that Muhammad is His messenger."),
    GlassAccordionItemData("salah", "Salah", "Five prayers a day, at dawn, noon, afternoon, sunset and night, facing the Kaaba."),
    GlassAccordionItemData("zakat", "Zakat", "One fortieth of the savings held for a year, given to those in need."),
    GlassAccordionItemData("sawm", "Sawm", "The fast of Ramadan: no food or drink from dawn until sunset, for a month."),
    GlassAccordionItemData("hajj", "Hajj", "The pilgrimage to Mecca, once in a lifetime for those who are able to make it."),
)

@Composable
fun DemoAccordionHero(variant: GlassAccordionVariant = GlassAccordionVariant.Tiles) {
    val palette = LocalSitePalette.current

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 15, rows = 9) },
        overlay = {
            Box(modifier = Modifier.padding(16.dp)) {
                GlassAccordion(
                    items = PILLARS.take(4),
                    variant = variant,
                    initialOpenIds = setOf("salah"),
                )
            }
        },
    )
}

// ── 19. Toast (Arrive) — glass-toast-basic.tsx ──

private val TOAST_NEWS = listOf(
    Triple("Event created", "Friday, June 12 at 10:00", "Undo"),
    Triple("Message sent", "To the whole design team", "Undo"),
    Triple("Hollis joined the board", "They can edit the launch plan", "Open"),
    Triple("Invoice sent", "Inès Moreau · \$240.00", "View"),
)

@Composable
fun DemoToastHero() {
    val palette = LocalSitePalette.current
    val toaster = LocalGlassToast.current
    var idx by remember { mutableIntStateOf(0) }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassButton(
                    onClick = {
                        val (title, desc, act) = TOAST_NEWS[idx++ % TOAST_NEWS.size]
                        toaster?.show(
                            title = title,
                            description = desc,
                            actionLabel = act,
                            onAction = {},
                        )
                    },
                    text = "Notify",
                    size = GlassButtonSize.Lg,
                    icon = { Icon(Icons.Rounded.Notifications, null, modifier = Modifier.size(18.dp)) },
                    iconPosition = GlassIconPosition.Start,
                )
            }
        },
    )
}

@Composable
fun DemoToastTypesExtra() {
    val toaster = LocalGlassToast.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        GlassButton(
            onClick = { toaster?.show("Deployed", "v3.4.3 is live", type = GlassToastType.Success) },
            text = "Success",
            size = GlassButtonSize.Sm,
        )
        GlassButton(
            onClick = { toaster?.show("Connection lost", "Retrying in 5s", type = GlassToastType.Warning) },
            text = "Warning",
            size = GlassButtonSize.Sm,
        )
        GlassButton(
            onClick = { toaster?.show("Payment failed", "Card declined", type = GlassToastType.Error) },
            text = "Error",
            size = GlassButtonSize.Sm,
        )
    }
}

// ── 20. Date Reel (Spin) — glass-date-reel-basic.tsx ──

@Composable
fun DemoDateReelHero() {
    var month by remember { mutableIntStateOf(11) }
    var day by remember { mutableIntStateOf(12) }
    var year by remember { mutableIntStateOf(2026) }
    var mode by remember { mutableStateOf(GlassDateReelMode.Date) }
    var hour by remember { mutableIntStateOf(9) }
    var minute by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp, horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        GlassDateReel(
            mode = mode,
            month = month,
            day = day,
            year = year,
            hour = hour,
            minute = minute,
            onDateChange = { m, d, y -> month = m; day = d; year = y },
            onTimeChange = { h, min -> hour = h; minute = min },
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            GlassButton(
                onClick = {
                    mode = GlassDateReelMode.Time
                    hour = (hour + 1) % 24
                    minute = 0
                },
                text = "In an hour",
                size = GlassButtonSize.Sm,
                material = GlassMaterial.Tinted,
                tintedColor = Color(0xFFF97316),
            )
            GlassButton(
                onClick = {
                    mode = GlassDateReelMode.Date
                    month = 11; day = 12; year = 2026
                },
                text = "Tomorrow, 9:00",
                size = GlassButtonSize.Sm,
            )
            GlassButton(
                onClick = {
                    mode = if (mode == GlassDateReelMode.Date) GlassDateReelMode.Time else GlassDateReelMode.Date
                },
                text = if (mode == GlassDateReelMode.Date) "Time" else "Date",
                size = GlassButtonSize.Sm,
            )
        }
    }
}

// ── 21. Carousel (Browse) — glass-carousel-basic.tsx (6 Exact Watermelon Slices!) ──

private data class WatermelonPalette(val wall: Color, val table: Color, val plate: Color)

private val WATERMELON_BACKDROPS = listOf(
    WatermelonPalette(Color(0xFFF6EDDC), Color(0xFFEADCC2), Color(0xFFFBF7EC)),
    WatermelonPalette(Color(0xFFB5302F), Color(0xFF9E2828), Color(0xFFCC4A45)),
    WatermelonPalette(Color(0xFFCFE5EE), Color(0xFFB9D5E1), Color(0xFFE8F3F7)),
    WatermelonPalette(Color(0xFF26262A), Color(0xFF1B1B1D), Color(0xFF3A3A3F)),
    WatermelonPalette(Color(0xFFF4D58D), Color(0xFFE8C26E), Color(0xFFFAE6B4)),
    WatermelonPalette(Color(0xFF0F3D26), Color(0xFF0B301E), Color(0xFF1B5236)),
)

@Composable
fun DemoCarouselHero(orientation: GlassCarouselOrientation = GlassCarouselOrientation.Horizontal) {
    GlassCarousel(
        slideCount = WATERMELON_BACKDROPS.size,
        orientation = orientation,
        viewportHeight = if (orientation == GlassCarouselOrientation.Horizontal) 230.dp else 300.dp,
        modifier = Modifier.padding(vertical = 12.dp),
    ) { index ->
        WatermelonSlide(WATERMELON_BACKDROPS[index])
    }
}

@Composable
private fun WatermelonSlide(p: WatermelonPalette) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // Wall
        drawRect(p.wall)
        // Table (bottom 30%)
        drawRect(p.table, topLeft = Offset(0f, h * 0.70f), size = Size(w, h * 0.30f))
        // Oval plate
        drawOval(p.plate, topLeft = Offset(w * 0.14f, h * 0.71f), size = Size(w * 0.72f, h * 0.10f))

        // Watermelon semicircle slice (rind -> inner rind -> pith -> flesh -> 8 seeds)
        val sliceW = w * 0.78f
        val sliceH = sliceW * 0.5f
        val left = w * 0.11f
        val top = h * 0.76f - sliceH

        fun drawSemi(insetRatio: Float, bottomShrink: Float, col: Color) {
            val ix = sliceW * insetRatio
            val sh = sliceH * (1f - bottomShrink)
            drawArc(
                color = col,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(left + ix, top - sh),
                size = Size(sliceW - 2f * ix, sh * 2f),
            )
        }
        drawSemi(0f, 0f, Color(0xFF1F6B3F))
        drawSemi(0.03f, 0.06f, Color(0xFF7DB85A))
        drawSemi(0.055f, 0.11f, Color(0xFFF7F3E3))
        drawSemi(0.08f, 0.16f, Color(0xFFE0383E))

        val seeds = listOf(
            0.25f to 0.24f, 0.35f to 0.45f, 0.50f to 0.525f, 0.65f to 0.45f, 0.75f to 0.24f,
            0.39f to 0.17f, 0.50f to 0.255f, 0.61f to 0.17f,
        )
        for ((sx, sy) in seeds) {
            drawOval(
                color = Color(0xFF1B1B1D),
                topLeft = Offset(left + sliceW * sx - sliceW * 0.015f, top + sliceH * sy),
                size = Size(sliceW * 0.03f, sliceH * 0.10f),
            )
        }
    }
}

// ── 22. Sweep (Turn) — glass-sweep-basic.tsx ──

@Composable
fun DemoSweepHero() {
    val palette = LocalSitePalette.current
    var paid by remember { mutableStateOf(false) }
    var order by remember { mutableIntStateOf(0) }
    val greenWave = remember { listOf("#009646", "#35ba00", "#8ceb5a", "#c4ff78") }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically),
            ) {
                Text(
                    text = if (paid) "Paid" else "\$48.00",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-1).sp,
                    color = palette.foreground,
                )

                GlassActionButton(
                    label = "Pay",
                    pendingLabel = "Paying",
                    successLabel = "Paid",
                    resetKey = order,
                    size = GlassActionSize.Lg,
                    material = GlassMaterial.Tinted,
                    tintedColor = if (paid) Color(0xFF30D158) else if (palette.isDark) Color.White else Color(0xFF171717),
                    contentColor = if (paid) Color(0xFF0A0A0A) else if (palette.isDark) Color(0xFF171717) else Color.White,
                    icon = { Icon(Icons.Rounded.ArrowUpward, null, modifier = Modifier.size(18.dp)) },
                    onAction = { delay(900L) },
                    sweep = GlassActionSweep(
                        from = SweepFrom.Center,
                        colors = greenWave,
                        onChange = { paid = true },
                    ),
                )

                if (paid) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .clickable {
                                paid = false
                                order++
                            }
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(Icons.Rounded.Refresh, null, tint = palette.mutedForeground, modifier = Modifier.size(14.dp))
                        Text("Pay again", fontSize = 13.sp, color = palette.mutedForeground)
                    }
                }
            }
        },
    )
}

@Composable
fun DemoSweepDirectionsExtra() {
    val sweep = LocalGlassSweep.current
    val sunset = remember { listOf("#8F1D2C", "#FF4B2B", "#FF9A44", "#FFF0C2") }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        listOf(
            "Top" to SweepFrom.Top,
            "Bottom" to SweepFrom.Bottom,
            "Left" to SweepFrom.Left,
            "Right" to SweepFrom.Right,
        ).forEach { (label, dir) ->
            GlassButton(
                onClick = { sweep?.sweep(from = dir, fourColorsHex = sunset) },
                text = label,
                size = GlassButtonSize.Sm,
            )
        }
    }
}

/** Dispatches the exact `/docs` live hero demo for any component slug. */
@Composable
fun ComponentHeroDemo(slug: String, showInspector: Boolean = false) {
    when (slug) {
        "button" -> DemoButtonHero(showInspector = showInspector)
        "action-button" -> DemoActionButtonHero()
        "tabs" -> DemoTabsHero()
        "badge" -> DemoBadgeHero()
        "slide-to-confirm" -> DemoSlideToConfirmHero()
        "card" -> DemoCardHero()
        "slider" -> DemoRangeSliderHero()
        "switch" -> DemoSwitchHero()
        "checkbox" -> DemoCheckboxHero()
        "select" -> DemoSelectHero()
        "button-group" -> DemoButtonGroupHero()
        "dropdown-menu" -> DemoDropdownMenuHero(over = true)
        "popover" -> DemoPopoverHero()
        "menu" -> DemoMenuHero()
        "search" -> DemoSearchHero()
        "input" -> DemoInputHero()
        "dialog" -> DemoDialogHero()
        "accordion" -> DemoAccordionHero(GlassAccordionVariant.Tiles)
        "toast" -> DemoToastHero()
        "date-reel" -> DemoDateReelHero()
        "carousel" -> DemoCarouselHero(GlassCarouselOrientation.Horizontal)
        "sweep" -> DemoSweepHero()
    }
}
