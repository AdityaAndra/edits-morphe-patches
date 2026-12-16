# Project Handoff: `edits-morphe-patches`

**Goal:** Build open-source, client-side **Morphe** patches (`.mpp`) for **Edits: Video Editor** ("Edits, an Instagram app", package `com.instagram.basel`) to improve local creator UX.

**Status:** Bootstrapped from [`MorpheApp/morphe-patches-template`](https://github.com/MorpheApp/morphe-patches-template) on 2026-12-16 with initial ecosystem & target research preserved. No target APK has been decompiled yet, and template placeholders have not yet been renamed.

---

## 1. Repository & Local Environment Snapshot

* **Local Path:** `/home/ctrlcat/Repositories/Personal/edits-morphe-patches`
* **Repo Name Chosen:** `edits-morphe-patches` (follows Morphe's non-affiliation guideline by not naming it `morphe-patches`)
* **Verified Local Tools:**
  * `git` (`/usr/bin/git`)
  * `gh` (`/usr/bin/gh`)
  * `java`: OpenJDK `25.0.5.1` (`/usr/bin/java`) — *Note: `morphe-desktop` requires JRE 21+; check Gradle/Kotlin compatibility with JDK 25 when running `./gradlew buildAndroid`.*
  * `jadx`: `1.5.7` (`/usr/local/bin/jadx`)
* **Template Key Files Inspected:**
  * `settings.gradle.kts` — uses `id("software.morphe.patches") version "2.3.1"`, `rootProject.name = "morphe-patches-template"`
  * `patches/build.gradle.kts` — currently has `group = "app.template"` and `patches { about { name = "UserXYZ Patches", ... } }`, AnimalSniffer Android API 26 checks, D8 desugaring, and `generatePatchesList`
  * `patches/src/main/kotlin/app/template/...` — example patch, `Fingerprints.kt`, `Constants.kt`, and `util/PatchListGenerator.kt`
  * `extensions/extension/` — injected Android extension template (`ExamplePatch.java`) + `extensions/proguard-rules.pro`
  * `.github/workflows/release.yml` — automated semantic-release pipeline generating `.mpp`, `patches-list.json`, `patches-bundle.json`, `PATCHES.md`, and `CHANGELOG.md`

---

## 2. Research Documents in This Repo

1. [`docs/MORPHE_ECOSYSTEM.md`](docs/MORPHE_ECOSYSTEM.md) — Deep dive into the Morphe ecosystem, `MorpheApp` architecture (`.mpp`, `ARSCLib` fork, `MicroG-RE`, `morphe-desktop`), community repos (`brosssh`, `crimera/piko`, `nvbangg/awesome-morphe`), release/signing conventions, and security notes.
2. [`docs/EDITS_TARGET_RESEARCH.md`](docs/EDITS_TARGET_RESEARCH.md) — Target analysis of **Instagram Edits (`com.instagram.basel`)**: tech stack (Kotlin/Java + Bloks + React Native/Hermes + C++ NDK + MobileConfig), Meta cross-app SSO/signature catch (`CROSS_PROCESS_BROADCAST_MANAGER`), known user pain points, prioritized patch roadmap, and background notes on why Wear OS YouTube Music was deprioritized.

---

## 3. Immediate Next Steps (For the Next Conversation)

### Step 1: Customize Template Metadata & Repo Setup
* Update `settings.gradle.kts` (`rootProject.name = "edits-morphe-patches"`).
* Update `patches/build.gradle.kts`:
  * Change `group` from `"app.template"` to your own namespace (e.g., `io.github.<your-github-handle>`).
  * Update `patches.about` (`name`, `description`, `source`, `author`, `contact`, `website`, `license = "GPLv3"`).
* Rename example Kotlin/Java packages from `app.template.*` to your chosen namespace (e.g., `io.github.<handle>.patches.basel` and `io.github.<handle>.extension.basel`), and remove template example patches once real patches begin.
* Update `README.md` (preserving `<!-- PATCHES_START -->` / `<!-- PATCHES_END -->` markers for `release.yml`) and `.github/ISSUE_TEMPLATE/*`.
* Verify `./gradlew buildAndroid` works locally with installed JDK 25 (or configure Java 21 toolchain if Gradle requires it).
* *(When pushing to GitHub)* Create `dev` branch for active work, configure repo workflow permissions, and optionally run `./gradlew generateSigningKey` (`morphe-signing.pub` committed; `morphe-signing.key` stored in `MORPHE_SIGNING_KEY` secret — never commit `.key`).

### Step 2: Acquire & Inspect a Clean `com.instagram.basel` APK / Split Bundle
* Obtain a clean official signed APK / `.apkm` of `com.instagram.basel` (e.g., `arm64-v8a` from APKMirror) and keep binaries gitignored (do not commit proprietary APKs).
* Inspect manifest, permissions, entry activities, and decompile DEX classes with `jadx` (`1.5.7`) to verify:
  * Exact login gate / account-check flow (for **Offline / No-Login Mode**).
  * Watermark / attribution insertion paths during rendering/export (for **Guaranteed Watermark-Free Export**).
  * MobileConfig lookup interfaces & keys (for **MobileConfig Overrides / UI Cleanup**).
  * Telemetry / analytics dispatch classes (for **Disable Telemetry**).

### Step 3: Implement & Test First Patch
* Write bytecode fingerprints (`*Fingerprint.kt`) and patch logic against real `jadx`-verified signatures in `com.instagram.basel` (never guess class/method names).
* Build local `.mpp` via `./gradlew buildAndroid` (`patches/build/libs/patches-*.mpp`).
* Test patching & installing on device via **Morphe Desktop** (`MorpheApp/morphe-desktop`) + ADB, verifying export/offline behavior end-to-end.
