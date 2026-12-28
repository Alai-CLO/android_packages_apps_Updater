/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: 2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.updater.deviceinfo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.settingslib.spa.debug.UiModePreviews
import org.lineageos.updater.R
import org.lineageos.updater.ui.UpdaterTheme
import org.lineageos.updater.ui.updaterCardBorder
import org.lineageos.updater.ui.updaterCardColor
import org.lineageos.updater.ui.updaterChipColor

/**
 * Open Stage hero for System Updater:
 * - Bare emblem, "Alai CLO v1.1" display title, device/channel line, compact spec row
 *   and monochrome status tag resting directly on the canvas with no outer card box.
 */
@Composable
fun UpdaterCard(
    buildVersion: String,
    androidVersion: String,
    buildDate: String,
    securityPatch: String,
    modifier: Modifier = Modifier,
    maintainer: String? = null,
    device: String? = null,
) {
    val colors = MaterialTheme.colorScheme
    val versionLabel =
        if (buildVersion.startsWith("v", ignoreCase = true) ||
            buildVersion.any(Char::isLetter)
        ) {
            buildVersion
        } else {
            "v$buildVersion"
        }
    val statusLabel =
        if (!maintainer.isNullOrBlank()) {
            stringResource(R.string.updater_maintainer_by, maintainer)
        } else {
            stringResource(R.string.updater_build_unofficial)
        }
    val emblemShape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(emblemShape)
                .background(updaterCardColor())
                .border(1.dp, colors.outlineVariant, emblemShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_alai_logo),
                contentDescription = null,
                tint = colors.onSurface,
                modifier = Modifier.size(26.dp),
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = "${stringResource(R.string.brand_name)} $versionLabel",
            modifier = Modifier.semantics { heading() },
            fontSize = 30.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-1.0).sp,
            color = colors.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = buildString {
                if (!device.isNullOrBlank()) {
                    append(device)
                    append(" · ")
                }
                append(statusLabel)
            },
            style = MaterialTheme.typography.bodySmall.copy(
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
            ),
            color = colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Row(
            modifier = Modifier.padding(top = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SpecText(stringResource(R.string.header_android_version, androidVersion))
            SpecDot()
            SpecText(securityPatch)
            SpecDot()
            SpecText(buildDate)
        }
        Spacer(Modifier.height(6.dp))
        Surface(
            shape = RoundedCornerShape(6.dp),
            color = updaterChipColor(),
            contentColor = colors.onSurface,
            border = updaterCardBorder(),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(colors.onSurface.copy(alpha = 0.8f)),
                )
                Text(
                    text = "UP TO DATE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        letterSpacing = 0.9.sp,
                    ),
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurface,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun SpecText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
        ),
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

@Composable
private fun SpecDot() {
    Box(
        modifier = Modifier
            .size(3.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)),
    )
}

@UiModePreviews
@Preview(name = "Large text", widthDp = 320, fontScale = 1.5f)
@Composable
private fun UpdaterCardPreview() {
    UpdaterTheme {
        UpdaterCard(
            "1.1",
            "17",
            "Dec 29",
            "Dec 2026",
            maintainer = "Official",
            device = "OnePlus Nord 4",
        )
    }
}
