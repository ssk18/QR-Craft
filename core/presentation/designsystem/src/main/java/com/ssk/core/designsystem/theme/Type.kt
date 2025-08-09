@file:OptIn(ExperimentalTextApi::class)

package com.ssk.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.unit.sp
import com.ssk.core.presentation.designsystem.R

val SuseRegular = FontFamily(
    Font(
        resId = R.font.suse_variable_font_wght,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(400)
        )
    )
)

val SuseMedium = FontFamily(
    Font(
        resId = R.font.suse_variable_font_wght,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(500)
        )
    )
)

val SuseSemiBold = FontFamily(
    Font(
        resId = R.font.suse_variable_font_wght,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(600)
        )
    )
)

val Typography = Typography(
    titleMedium = TextStyle(
        fontFamily = SuseSemiBold,
        fontSize = 28.sp,
        lineHeight = 32.sp
    ),
    titleSmall = TextStyle(
        fontFamily = SuseSemiBold,
        fontSize = 19.sp,
        lineHeight = 24.sp,
    ),

    labelLarge = TextStyle(
        fontFamily = SuseMedium,
        fontSize = 16.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = SuseRegular,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
)
