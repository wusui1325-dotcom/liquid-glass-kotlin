package com.onemorethink.liquidglass.demo.demos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Snooze
import androidx.compose.material.icons.rounded.WbTwilight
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onemorethink.liquidglass.components.GlassButton
import com.onemorethink.liquidglass.components.GlassButtonGroup
import com.onemorethink.liquidglass.components.GlassButtonGroupItem
import com.onemorethink.liquidglass.components.GlassButtonGroupOrientation
import com.onemorethink.liquidglass.components.GlassButtonGroupSeparator
import com.onemorethink.liquidglass.components.GlassButtonGroupSize
import com.onemorethink.liquidglass.components.GlassButtonSize
import com.onemorethink.liquidglass.components.GlassInput
import com.onemorethink.liquidglass.components.GlassInputSize
import com.onemorethink.liquidglass.components.GlassSearch
import com.onemorethink.liquidglass.components.GlassSearchItem
import com.onemorethink.liquidglass.components.GlassSearchLayer
import com.onemorethink.liquidglass.demo.theme.FineArchitecturalGrid
import com.onemorethink.liquidglass.demo.theme.LocalSitePalette
import com.onemorethink.liquidglass.demo.theme.LocalStageBackdrop
import com.onemorethink.liquidglass.engine.GlassBackdropHost
import com.onemorethink.liquidglass.engine.GlassMaterial
import com.onemorethink.liquidglass.popup.GlassDropdownEntry
import com.onemorethink.liquidglass.popup.GlassDropdownMenu
import com.onemorethink.liquidglass.popup.GlassMenu
import com.onemorethink.liquidglass.popup.GlassMenuEntry
import com.onemorethink.liquidglass.popup.GlassPopover
import com.onemorethink.liquidglass.popup.GlassPopoverCloseButton
import com.onemorethink.liquidglass.popup.GlassPopoverCloseVariant
import com.onemorethink.liquidglass.popup.GlassPopoverDescription
import com.onemorethink.liquidglass.popup.GlassPopoverTitle
import com.onemorethink.liquidglass.popup.GlassSelect
import com.onemorethink.liquidglass.popup.GlassSelectOption

// ── 10. Select (Stretch) — glass-select-basic.tsx ──

@Composable
fun DemoSelectHero() {
    val palette = LocalSitePalette.current
    var delivery by remember { mutableStateOf<String?>(null) }
    val options = remember {
        listOf(
            GlassSelectOption("standard", "Standard"),
            GlassSelectOption("express", "Express"),
            GlassSelectOption("same-day", "Same day"),
            GlassSelectOption("pickup", "Pickup (closed today)", disabled = true),
        )
    }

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
                GlassSelect(
                    label = "Delivery",
                    placeholder = "Choose a speed",
                    options = options,
                    value = delivery,
                    onValueChange = { delivery = it },
                )
            }
        },
    )
}

// ── 11. Button Group (Share) — glass-button-group-basic.tsx ──

@Composable
fun DemoButtonGroupHero() {
    val palette = LocalSitePalette.current
    var status by remember { mutableStateOf("Tap an action") }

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
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    GlassButtonGroup(
                        material = GlassMaterial.Tinted,
                        tintedColor = Color(0xFF0A6CFF),
                        contentColor = Color.White,
                    ) {
                        GlassButtonGroupItem(
                            onClick = { status = "Back" },
                            reveal = "Back",
                            icon = { Icon(Icons.AutoMirrored.Rounded.ArrowBack, null, modifier = Modifier.size(16.dp)) },
                        )
                    }

                    GlassButtonGroup(material = GlassMaterial.Tinted, tintedColor = Color.White) {
                        GlassButtonGroupItem(
                            onClick = { status = "Archived" },
                            text = "Archive",
                            icon = { Icon(Icons.Rounded.Archive, null, modifier = Modifier.size(16.dp)) },
                        )
                        GlassButtonGroupSeparator()
                        GlassButtonGroupItem(
                            onClick = { status = "Reported" },
                            icon = { Icon(Icons.Rounded.Flag, null, modifier = Modifier.size(16.dp)) },
                        )
                    }

                    GlassButtonGroup(material = GlassMaterial.Clear, tint = 0.45f) {
                        GlassButtonGroupItem(
                            onClick = { status = "Snoozed" },
                            reveal = "Snooze",
                            icon = { Icon(Icons.Rounded.Snooze, null, modifier = Modifier.size(16.dp)) },
                        )
                    }
                }
                Text(status, fontSize = 12.sp, color = palette.mutedForeground)
            }
        },
    )
}

@Composable
fun DemoButtonGroupVerticalExtra() {
    GlassButtonGroup(
        orientation = GlassButtonGroupOrientation.Vertical,
        size = GlassButtonGroupSize.Lg,
        material = GlassMaterial.Clear,
    ) {
        GlassButtonGroupItem(onClick = {}, text = "Edit", icon = { Icon(Icons.Rounded.Edit, null, modifier = Modifier.size(16.dp)) })
        GlassButtonGroupSeparator()
        GlassButtonGroupItem(onClick = {}, text = "Share", icon = { Icon(Icons.Rounded.Share, null, modifier = Modifier.size(16.dp)) })
        GlassButtonGroupSeparator()
        GlassButtonGroupItem(onClick = {}, text = "Delete", icon = { Icon(Icons.Rounded.Delete, null, modifier = Modifier.size(16.dp)) })
    }
}

// ── 12. Dropdown Menu (Open) — glass-dropdown-menu-basic.tsx ──

@Composable
fun DemoDropdownMenuHero(over: Boolean = true) {
    val palette = LocalSitePalette.current
    var lastAction by remember { mutableStateOf("Options") }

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
                GlassDropdownMenu(
                    triggerLabel = lastAction,
                    over = over,
                    triggerIcon = { Icon(Icons.Rounded.KeyboardArrowDown, null, modifier = Modifier.size(16.dp)) },
                    items = listOf(
                        GlassDropdownEntry.Action("Edit", icon = { Icon(Icons.Rounded.Edit, null) }) { lastAction = "Edit" },
                        GlassDropdownEntry.Action("Duplicate", icon = { Icon(Icons.Rounded.ContentCopy, null) }) { lastAction = "Duplicate" },
                        GlassDropdownEntry.Action("Share", icon = { Icon(Icons.Rounded.Share, null) }) { lastAction = "Share" },
                        GlassDropdownEntry.Separator,
                        GlassDropdownEntry.Action("Delete", icon = { Icon(Icons.Rounded.Delete, null) }, destructive = true) { lastAction = "Deleted" },
                    ),
                )
            }
        },
    )
}

// ── 13. Popover (Unfold) — glass-popover-basic.tsx ──

@Composable
fun DemoPopoverHero() {
    val palette = LocalSitePalette.current
    var picked by remember { mutableStateOf<String?>(null) }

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
                GlassPopover(
                    triggerLabel = picked ?: "Remind me",
                    triggerIcon = { Icon(Icons.Rounded.Alarm, null, modifier = Modifier.size(16.dp)) },
                ) { close ->
                    GlassPopoverTitle("Remind me")
                    GlassPopoverDescription("Choose when this message should return to the top of your inbox.")
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            "In an hour" to Icons.Rounded.Alarm,
                            "Tonight at 8" to Icons.Rounded.NightsStay,
                            "Tomorrow morning" to Icons.Rounded.WbTwilight,
                        ).forEach { (label, _) ->
                            GlassPopoverCloseButton(
                                text = label,
                                onClick = {
                                    picked = label
                                    close()
                                },
                                variant = if (picked == label) GlassPopoverCloseVariant.Solid else GlassPopoverCloseVariant.Quiet,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }
        },
    )
}

// ── 14. Menu (Grow) — glass-menu-basic.tsx ──

@Composable
fun DemoMenuHero() {
    val palette = LocalSitePalette.current
    var showGrid by remember { mutableStateOf(true) }
    var sortBy by remember { mutableStateOf("Date") }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 9) },
        overlay = {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                GlassMenu(
                    triggerLabel = "Menu",
                    triggerIcon = { Icon(Icons.Rounded.MoreHoriz, null, modifier = Modifier.size(18.dp)) },
                    items = listOf(
                        GlassMenuEntry.Label("Actions"),
                        GlassMenuEntry.Item("Rename", shortcut = "⌘R", icon = { Icon(Icons.Rounded.Edit, null) }) {},
                        GlassMenuEntry.Item("Duplicate", shortcut = "⌘D", icon = { Icon(Icons.Rounded.ContentCopy, null) }) {},
                        GlassMenuEntry.Separator,
                        GlassMenuEntry.CheckboxItem("Show grid", checked = showGrid, shortcut = "⌘G") { showGrid = it },
                        GlassMenuEntry.SubMenu(
                            label = "Sort by",
                            items = listOf(
                                GlassMenuEntry.RadioItem("Date", selected = sortBy == "Date") { sortBy = "Date" },
                                GlassMenuEntry.RadioItem("Name", selected = sortBy == "Name") { sortBy = "Name" },
                                GlassMenuEntry.RadioItem("Size", selected = sortBy == "Size") { sortBy = "Size" },
                            ),
                        ),
                        GlassMenuEntry.Separator,
                        GlassMenuEntry.Item("Delete", shortcut = "⌫", icon = { Icon(Icons.Rounded.Delete, null) }, destructive = true) {},
                    ),
                )
            }
        },
    )
}

// ── 15. Search (Find) — glass-search-basic.tsx ──

@Composable
fun DemoSearchHero() {
    val palette = LocalSitePalette.current
    var picked by remember { mutableStateOf<String?>(null) }

    val layers = remember {
        listOf(
            GlassSearchLayer("apps", "Apps") { Icon(Icons.Rounded.GridView, null) },
            GlassSearchLayer("files", "Files") { Icon(Icons.Rounded.Folder, null) },
            GlassSearchLayer("people", "People") { Icon(Icons.Rounded.People, null) },
            GlassSearchLayer("actions", "Actions") { Icon(Icons.Rounded.Bolt, null) },
        )
    }
    val items = remember {
        listOf(
            GlassSearchItem("cal", "apps", "Calendar", "Hijri & Gregorian", icon = { Icon(Icons.Rounded.CalendarMonth, null) }),
            GlassSearchItem("maps", "apps", "Maps", "Navigation"),
            GlassSearchItem("notes", "apps", "Notes", "Quick thoughts"),
            GlassSearchItem("prayer", "apps", "Prayer times", "Salah & Adhan"),
            GlassSearchItem("f1", "files", "Friday khutbah notes.md", "Documents", icon = { Icon(Icons.Rounded.Folder, null) }),
            GlassSearchItem("f2", "files", "Ramadan plan.md", "Documents", icon = { Icon(Icons.Rounded.Folder, null) }),
            GlassSearchItem("f3", "files", "Sirah reading list.md", "Documents", icon = { Icon(Icons.Rounded.Folder, null) }),
            GlassSearchItem("p1", "people", "Bilal ibn Rabah", "The first muezzin", icon = { Icon(Icons.Rounded.People, null) }),
            GlassSearchItem("p2", "people", "Muadh ibn Jabal", "Teacher of Yemen", icon = { Icon(Icons.Rounded.People, null) }),
            GlassSearchItem("p3", "people", "Umar ibn al-Khattab", "Al-Faruq", icon = { Icon(Icons.Rounded.People, null) }),
            GlassSearchItem("a1", "actions", "New note", "Create a draft", icon = { Icon(Icons.Rounded.Bolt, null) }),
            GlassSearchItem("a2", "actions", "Night mode", "Toggle appearance", icon = { Icon(Icons.Rounded.Bolt, null) }),
        )
    }

    GlassBackdropHost(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp),
        surfaceColor = palette.stage,
        isDark = palette.isDark,
        staticBackdrop = true,
        backdropKey = LocalStageBackdrop.current,
        backdrop = { FineArchitecturalGrid(cols = 13, rows = 7) },
        overlay = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            ) {
                GlassSearch(
                    layers = layers,
                    items = items,
                    onSelect = { picked = "Selected: ${it.label}" },
                )
                if (picked != null) {
                    Text(picked!!, fontSize = 12.sp, color = palette.mutedForeground)
                }
            }
        },
    )
}

// ── 16. Input (Type) — glass-input-basic.tsx ──

@Composable
fun DemoInputHero() {
    val palette = LocalSitePalette.current
    var email by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var shakeCount by remember { mutableIntStateOf(0) }
    var subscribed by remember { mutableStateOf<String?>(null) }

    fun submit() {
        val trimmed = email.trim()
        when {
            trimmed.isEmpty() -> {
                error = "Enter an email address"
                shakeCount++
            }
            !trimmed.contains("@") || !trimmed.contains(".") -> {
                error = "That doesn't look like an email"
                shakeCount++
            }
            else -> {
                error = null
                subscribed = "Subscribed $trimmed"
            }
        }
    }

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
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            ) {
                GlassInput(
                    value = email,
                    onValueChange = {
                        email = it
                        error = null
                        subscribed = null
                    },
                    placeholder = "you@example.com",
                    error = error,
                    shakeTrigger = shakeCount,
                    size = GlassInputSize.Lg,
                    leadingIcon = { Icon(Icons.Rounded.Mail, null) },
                )
                GlassButton(
                    onClick = { submit() },
                    text = if (subscribed != null) "Subscribed" else "Subscribe",
                    material = GlassMaterial.Tinted,
                    tintedColor = Color(0xFF007AFF),
                    size = GlassButtonSize.Lg,
                )
                if (subscribed != null) {
                    Text(subscribed!!, fontSize = 12.sp, color = palette.kindNew, fontWeight = FontWeight.Medium)
                }
            }
        },
    )
}
