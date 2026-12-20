package io.github.supsugam.patches.basel.fonts

import app.morphe.patcher.patch.patch
import io.github.supsugam.patches.basel.shared.overrideMobileConfigFlags
import io.github.supsugam.patches.shared.Constants

private val FONT_FEATURE_FLAGS: Map<Long, Boolean> = mapOf(
    FLAG_FONT_1 to true,
    FLAG_FONT_2 to true,
    FLAG_FONT_3 to true,
    FLAG_FONT_4 to true,
    FLAG_FONT_5 to true,
    FLAG_FONT_6 to true,
    FLAG_FONT_7 to true,
)

@Suppress("unused")
val unlockFontsPatch = patch(
    name = "Unlock custom font import and gated fonts",
    description = "Enables importing custom .ttf/.otf fonts and unlocks MobileConfig-gated/seasonal " +
            "fonts. The separate 'Saved' and 'Featured' font tab unlocks are not available on this " +
            "app version - their target methods could not be reliably identified (see " +
            "UnlockFontsFingerprints.kt for details).",
    default = true,
) {
    compatibleWith(Constants.COMPATIBILITY_BASEL)

    execute {
        val patchedProviderFlags = FontProviderCreateFingerprint.method.overrideMobileConfigFlags(FONT_FEATURE_FLAGS)
        check(patchedProviderFlags >= 5) {
            "Expected at least 5 font flags in font provider factory, patched $patchedProviderFlags"
        }
    }
}
