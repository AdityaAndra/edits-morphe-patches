package io.github.supsugam.patches.basel.debug

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import io.github.supsugam.patches.shared.Constants

private const val MC_LOG_TAG = "MORPHE_DEBUG_MC"
private const val AUDIO_LOG_TAG = "MORPHE_DEBUG_AUDIO"

// Uses temporary registers (t0, t1, ...) which the patcher maps to registers that
// are genuinely free at this point in the method, growing the method's register
// count if needed. Using literal v0/v1 here would silently clobber whatever the
// original method already keeps in those registers - causing crashes.
private val MC_LOG_SMALI = """
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;
    move-result-object t0
    const-string t1, "$MC_LOG_TAG"
    invoke-static {t1, t0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
""".trimIndent()

private val AUDIO_LOG_SMALI = """
    new-instance t0, Ljava/lang/Exception;
    const-string t1, "AudioOverlayTrack-ctor"
    invoke-direct {t0, t1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V
    const-string t1, "$AUDIO_LOG_TAG"
    invoke-static {t1, t1, t0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
""".trimIndent()

// Six known MobileConfig layer implementations in the 459.0.0.54.68 build.
internal object McAz4Fp1 : Fingerprint(definingClass = "LX/03AZ;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp1 : Fingerprint(definingClass = "LX/03AZ;", name = "C2b", parameters = listOf("J"))
internal object McAz4Fp2 : Fingerprint(definingClass = "LX/03gw;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp2 : Fingerprint(definingClass = "LX/03gw;", name = "C2b", parameters = listOf("J"))
internal object McAz4Fp3 : Fingerprint(definingClass = "LX/03hd;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp3 : Fingerprint(definingClass = "LX/03hd;", name = "C2b", parameters = listOf("J"))
internal object McAz4Fp4 : Fingerprint(definingClass = "LX/03ie;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp4 : Fingerprint(definingClass = "LX/03ie;", name = "C2b", parameters = listOf("J"))
internal object McAz4Fp5 : Fingerprint(definingClass = "LX/0JaI;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp5 : Fingerprint(definingClass = "LX/0JaI;", name = "C2b", parameters = listOf("J"))
internal object McAz4Fp6 : Fingerprint(definingClass = "LX/0JaJ;", name = "Az4", parameters = listOf("J"))
internal object McC2bFp6 : Fingerprint(definingClass = "LX/0JaJ;", name = "C2b", parameters = listOf("J"))

internal object AudioOverlayTrackCtorFingerprint : Fingerprint(
    definingClass = "Lcom/instagram/unifieddatamodel/audio/AudioOverlayTrack;",
    name = "<init>",
)

@Suppress("unused")
val debugLoggingPatch = patch(
    name = "Debug: Log MobileConfig + AudioOverlayTrack",
    description = "Temporary diagnostic patch (not for release) - logs every MobileConfig flag lookup " +
            "and every AudioOverlayTrack construction (with a stack trace) to logcat, to find the " +
            "current IDs/call sites for the broken Unlock fonts and Unrestricted audio export patches.",
    default = false,
) {
    compatibleWith(Constants.COMPATIBILITY_BASEL)

    execute {
        listOf(
            McAz4Fp1, McC2bFp1, McAz4Fp2, McC2bFp2, McAz4Fp3, McC2bFp3,
            McAz4Fp4, McC2bFp4, McAz4Fp5, McC2bFp5, McAz4Fp6, McC2bFp6,
        ).forEach { it.method.addInstructions(0, MC_LOG_SMALI) }

        AudioOverlayTrackCtorFingerprint.method.addInstructions(0, AUDIO_LOG_SMALI)
    }
}
