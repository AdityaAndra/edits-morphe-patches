package io.github.supsugam.patches.basel.fonts

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal

// Retargeted for Edits 459.0.0.54.68. The original 10 named MobileConfig flag IDs
// (FLAG_IMPORT_FONT, FLAG_FONT_GHOST, FLAG_FONT_TAB_SAVED, etc.) do not exist anywhere
// in this build - Meta reassigns these IDs on every release. These 7 replacement IDs
// were found by statically reading the bytecode of the method that now builds the
// font-feature flag map (see FontProviderCreateFingerprint below). Their exact mapping
// to specific features (import font / ghost / new year / stranger things / seasonal
// tab / collections) was not individually confirmed, so they are named positionally.
internal const val FLAG_FONT_1 = 36330922198461722L
internal const val FLAG_FONT_2 = 36330922198527259L
internal const val FLAG_FONT_3 = 36330922198592796L
internal const val FLAG_FONT_4 = 36325136877702803L
internal const val FLAG_FONT_5 = 36325136877768340L
internal const val FLAG_FONT_6 = 36882331576173530L
internal const val FLAG_FONT_7 = 36332889293485713L

// In 459.x this method also builds the seasonal-category list that used to be built
// by a separate method (the old SeasonalFontCategoryMethodFingerprint's target, taking
// UserSession + 6 booleans). That method no longer exists anywhere in this build - its
// logic was merged into this one, confirmed by both methods' strings now living only
// here.
internal object FontProviderCreateFingerprint : Fingerprint(
    definingClass = "LX/0BOI;",
    name = "A03",
    returnType = "LX/00iA;",
    parameters = listOf(),
    strings = listOf("benguiat_pro_itc_bold_condensed", "ghost", "new_year", "stranger_things"),
    filters = listOf(
        literal(FLAG_FONT_1),
        literal(FLAG_FONT_4),
    ),
)

// NOTE: SavedFontTabFlagFingerprint and FeaturedFontTabFlagFingerprint (gating the
// "Saved" and "Featured" font tabs) are intentionally not present here. Their old
// literals are gone in 459.x, and their generic shape (a static boolean method taking
// a single UserSession param) matches 500+ methods in this build with no other
// distinguishing signal - the same ambiguity problem documented for the "Disable
// telemetry" patch. Unlocking those two specific tabs is not available on this version
// until a more specific signal (a string, a sibling call, etc.) is found.
