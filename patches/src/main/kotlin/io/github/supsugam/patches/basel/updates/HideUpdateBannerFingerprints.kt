package io.github.supsugam.patches.basel.updates

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object ShouldShowUpdateBuildBannerFingerprint : Fingerprint(
    definingClass = "Lcom/instagram/basel/projects/viewmodel/usecases/banners/ProjectsBannersUseCase;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/Object;",
    parameters = listOf(
        "Lcom/instagram/basel/projects/viewmodel/usecases/banners/ProjectsBannersUseCase;",
        "L",
    ),
    strings = listOf("UPDATE_BUILD_BANNER_DISMISS_COUNT"),
)
