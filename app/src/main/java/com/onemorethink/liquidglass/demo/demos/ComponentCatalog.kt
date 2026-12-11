package com.onemorethink.liquidglass.demo.demos

/**
 * Complete 22-component catalog mirroring `CATALOG` + `CAROUSEL` from `src/docs/content.ts`
 * on https://liquidglass.onemorethink.dev/docs.
 */
data class ComponentSpec(
    val slug: String,
    val title: String,
    val kotlinName: String,
    val verb: String,
    val signature: String,
    val hasTempo: Boolean = false,
    val wideTile: Boolean = false,
)

object ComponentCatalog {
    val all: List<ComponentSpec> = listOf(
        ComponentSpec(
            slug = "button",
            title = "Button",
            kotlinName = "GlassButton",
            verb = "Press",
            signature = "Clear or tinted glass button that swells under the pointer, pulls with rubber-band stretch, and melts into neighbors.",
            wideTile = true,
        ),
        ComponentSpec(
            slug = "action-button",
            title = "Action Button",
            kotlinName = "GlassActionButton",
            verb = "Merge",
            signature = "Async action button whose arrow sits in a separate droplet that melts into the body when pressed.",
        ),
        ComponentSpec(
            slug = "tabs",
            title = "Tabs",
            kotlinName = "GlassTabs",
            verb = "Travel",
            signature = "Segmented control whose selection travels across options as a magnifying lens.",
        ),
        ComponentSpec(
            slug = "badge",
            title = "Badge",
            kotlinName = "GlassBadge",
            verb = "Flow",
            signature = "Compact pill badge with text and square dots flowing continuously through the glass.",
        ),
        ComponentSpec(
            slug = "slide-to-confirm",
            title = "Slide to Confirm",
            kotlinName = "GlassSlideToConfirm",
            verb = "Drag",
            signature = "Drag the glass thumb to the end to confirm; let go early and it springs back.",
        ),
        ComponentSpec(
            slug = "card",
            title = "Card",
            kotlinName = "GlassCard",
            verb = "Hold",
            signature = "Frosted glass card whose rim bends whatever slides behind it in real time.",
        ),
        ComponentSpec(
            slug = "slider",
            title = "Slider",
            kotlinName = "GlassRangeSlider",
            verb = "Slide",
            signature = "Range slider whose frosted pill opens into a wide refracting lens while held.",
        ),
        ComponentSpec(
            slug = "switch",
            title = "Switch",
            kotlinName = "GlassSwitch",
            verb = "Flip",
            signature = "On/off switch whose knob swells into clear refracting glass as it crosses the track.",
        ),
        ComponentSpec(
            slug = "checkbox",
            title = "Checkbox",
            kotlinName = "GlassCheckbox",
            verb = "Tick",
            signature = "Checkbox sitting under a permanently clear cap of refracting glass.",
        ),
        ComponentSpec(
            slug = "select",
            title = "Select",
            kotlinName = "GlassSelect",
            verb = "Stretch",
            signature = "Select whose option list swells out of its trigger on a gooey neck that stretches and snaps.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "button-group",
            title = "Button Group",
            kotlinName = "GlassButtonGroup",
            verb = "Share",
            signature = "Related actions sharing one body of glass that swells together under the pointer.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "dropdown-menu",
            title = "Dropdown Menu",
            kotlinName = "GlassDropdownMenu",
            verb = "Open",
            signature = "Action menu that morphs out over its button or stretches from it as one body of glass.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "popover",
            title = "Popover",
            kotlinName = "GlassPopover",
            verb = "Unfold",
            signature = "Small frosted glass surface that its button unfolds directly into.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "menu",
            title = "Menu",
            kotlinName = "GlassMenu",
            verb = "Grow",
            signature = "Growing menu with submenus, checkbox and radio items, groups, and shortcuts.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "search",
            title = "Search",
            kotlinName = "GlassSearch",
            verb = "Find",
            signature = "Multi-layer search field whose layer buttons bud off its end as gooey droplets.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "input",
            title = "Input",
            kotlinName = "GlassInput",
            verb = "Type",
            signature = "Frosted text field with a pinching clear droplet, error shake, and rising error pill.",
        ),
        ComponentSpec(
            slug = "dialog",
            title = "Dialog",
            kotlinName = "GlassDialog",
            verb = "Rise",
            signature = "Apple HIG-proportioned frosted glass pane that rises over a dimmed backdrop.",
        ),
        ComponentSpec(
            slug = "accordion",
            title = "Accordion",
            kotlinName = "GlassAccordion",
            verb = "Expand",
            signature = "Pills that morph into cards or stacked glass tiles that part on springs.",
            hasTempo = true,
        ),
        ComponentSpec(
            slug = "toast",
            title = "Toast",
            kotlinName = "GlassToaster",
            verb = "Arrive",
            signature = "Frosted glass toasts that pull the page inward as they arrive, pile up, and swipe away.",
        ),
        ComponentSpec(
            slug = "date-reel",
            title = "Date Reel",
            kotlinName = "GlassDateReel",
            verb = "Spin",
            signature = "Cylindrical 3D drum wheels with flick inertia and rubber-band end stretch.",
        ),
        ComponentSpec(
            slug = "carousel",
            title = "Carousel",
            kotlinName = "GlassCarousel",
            verb = "Browse",
            signature = "Slide carousel with thick-glass AGSL edge bending, chromatic split, and dot-to-bar pill.",
            wideTile = true,
        ),
        ComponentSpec(
            slug = "sweep",
            title = "Sweep",
            kotlinName = "GlassSweepController",
            verb = "Turn",
            signature = "Whole-screen page turn behind an organic Distortion Wave of color and particles.",
        ),
    )

    fun bySlug(slug: String): ComponentSpec = all.firstOrNull { it.slug == slug } ?: all.first()
}
