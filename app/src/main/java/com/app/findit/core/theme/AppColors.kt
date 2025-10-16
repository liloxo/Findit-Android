package com.app.findit.core.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val lostStatus: Color,
    val foundStatus: Color,
    val warning: Color
)

val LightAppColors = AppColors(
    lostStatus = LostStatusColor,
    foundStatus = FoundStatusColor,
    warning = WarningColor
)

val DarkAppColors = AppColors(
    lostStatus = LostStatusColor,
    foundStatus = FoundStatusColor,
    warning = WarningColor
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }

