# Patches

> Generated from `patches-list.json` — **v1.0.5** (`main`) · **9 patches** across **1 app** · back to [README](README.md)

---

## Edits (com.instagram.basel)

<img src="https://publicmetadata.co.uk/com.instagram.basel" width="48" height="48" alt="">

**Supported versions:** `459.0.0.54.68`

| Patch | Details |
|---|---|
| **Clone app** | Changes the app package name to allow installing Edits alongside the official app, or installing it multiple times. By default ".morphe" is appended to the package name. Each cloned install must use a unique package name. Cloning may cause crashes or other unexpected behavior.<br><sub>Options: Package name, Update permissions, Update providers</sub> |
| **Debug: Log MobileConfig + AudioOverlayTrack** | Temporary diagnostic patch (not for release) - logs every MobileConfig flag lookup and every AudioOverlayTrack construction (with a stack trace) to logcat, to find the current IDs/call sites for the broken Unlock fonts and Unrestricted audio export patches. |
| **Debug: Log telemetry candidate calls** | Temporary diagnostic patch - logs every call to a structurally-plausible telemetry/analytics builder candidate, to find the real one by call frequency. |
| **Disable telemetry** | Disables Meta Analytics2/Falco event logging, batch uploads, periodic device info reporting, and DetectKit telemetry. |
| **Export Instagram fonts** | Long-press any font in the text editor font picker to save or share its native TTF/OTF file. |
| **Hide update banner** | Hides the out-of-date app build update banner on the Projects screen. |
| **Restore Meta signature trust** | Spoofs Meta's signing certificate for re-signed Edits APKs to preserve app integrity and IG sharing. |
| **Unlock custom font import and gated fonts** | Enables importing custom .ttf/.otf fonts and unlocks MobileConfig-gated/seasonal fonts. The separate 'Saved' and 'Featured' font tab unlocks are not available on this app version - their target methods could not be reliably identified (see UnlockFontsFingerprints.kt for details). |
| **Unrestricted audio export** | Prevents Edits from blocking local export or muting copyrighted/licensed audio during export and IG sharing. |

---
