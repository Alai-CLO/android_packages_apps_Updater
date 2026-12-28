/*
 * SPDX-FileCopyrightText: 2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.updater.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val UpdaterShapes =
    Shapes(
        extraSmall = RoundedCornerShape(6.dp),
        small = RoundedCornerShape(9.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(14.dp),
        extraLarge = RoundedCornerShape(18.dp),
    )

private val CommandDarkColorScheme =
    darkColorScheme(
        primary = Color(0xFFF3F4F7),
        onPrimary = Color(0xFF08090C),
        primaryContainer = Color(0xFF191C23),
        onPrimaryContainer = Color(0xFFE6E9F2),
        secondary = Color(0xFF939AAA),
        onSecondary = Color(0xFF08090C),
        secondaryContainer = Color(0xFF191C23),
        onSecondaryContainer = Color(0xFFE6E9F2),
        tertiary = Color(0xFF939AAA),
        onTertiary = Color(0xFF08090C),
        tertiaryContainer = Color(0xFF111318),
        onTertiaryContainer = Color(0xFFF3F4F7),
        background = Color(0xFF08090C),
        onBackground = Color(0xFFF3F4F7),
        surface = Color(0xFF08090C),
        onSurface = Color(0xFFF3F4F7),
        surfaceVariant = Color(0xFF191C23),
        onSurfaceVariant = Color(0xFF939AAA),
        surfaceContainerLowest = Color(0xFF191C23),
        surfaceContainerLow = Color(0xFF111318),
        surfaceContainer = Color(0xFF08090C),
        surfaceContainerHigh = Color(0xFF161920),
        surfaceContainerHighest = Color(0xFF20232C),
        surfaceBright = Color(0xFF111318),
        outline = Color(0xFF3D4352),
        outlineVariant = Color(0x14FFFFFF),
        error = Color(0xFFFF6161),
        onError = Color(0xFF1E0505),
        errorContainer = Color(0xFF2D1214),
        onErrorContainer = Color(0xFFFFB4B4),
    )

private val CommandLightColorScheme =
    lightColorScheme(
        primary = Color(0xFF0F1116),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFF2F3F6),
        onPrimaryContainer = Color(0xFF1B2029),
        secondary = Color(0xFF555C6B),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF2F3F6),
        onSecondaryContainer = Color(0xFF1B2029),
        tertiary = Color(0xFF555C6B),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFFFFF),
        onTertiaryContainer = Color(0xFF0F1116),
        background = Color(0xFFF6F6F8),
        onBackground = Color(0xFF0F1116),
        surface = Color(0xFFF6F6F8),
        onSurface = Color(0xFF0F1116),
        surfaceVariant = Color(0xFFF2F3F6),
        onSurfaceVariant = Color(0xFF555C6B),
        surfaceContainerLowest = Color(0xFFF2F3F6),
        surfaceContainerLow = Color(0xFFFFFFFF),
        surfaceContainer = Color(0xFFF6F6F8),
        surfaceContainerHigh = Color(0xFFF1F2F6),
        surfaceContainerHighest = Color(0xFFE7E9EF),
        surfaceBright = Color(0xFFFFFFFF),
        outline = Color(0xFFAEB5C2),
        outlineVariant = Color(0x170F1219),
        error = Color(0xFFDC2626),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFEE2E2),
        onErrorContainer = Color(0xFF7F1D1D),
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun UpdaterTheme(content: @Composable () -> Unit) {
    val colors =
        if (isSystemInDarkTheme()) CommandDarkColorScheme else CommandLightColorScheme
    MaterialExpressiveTheme(
        colorScheme = colors,
        shapes = UpdaterShapes,
        typography = rememberUpdaterTypography(),
        motionScheme = MotionScheme.expressive(),
    ) {
        CompositionLocalProvider(
            LocalContentColor provides MaterialTheme.colorScheme.onSurface,
            content = content,
        )
    }
}
