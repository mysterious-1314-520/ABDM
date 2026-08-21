package com.abdownloadmanager.shared.ui.theme

import androidx.compose.ui.graphics.Color
import com.abdownloadmanager.shared.util.ui.MyColors

object DefaultThemes {
    // Warm palette core colors
    private val walnutDark = Color(0xFF5C4033)
    private val walnutLight = Color(0xFF7A5C4A)
    private val walnutDeep = Color(0xFF3D2E22)
    private val amberDark = Color(0xFFB8956A)
    private val amberLight = Color(0xFFD4A574)
    private val amberGold = Color(0xFFE0C49A)
    private val cream = Color(0xFFF5F0E8)
    private val creamSoft = Color(0xFFE8E0D8)
    private val warmGray = Color(0xFF8B8178)
    private val warmGrayDark = Color(0xFF5C534A)
    private val terracotta = Color(0xFFC1724A)
    private val terracottaLight = Color(0xFFD8946A)
    private val sage = Color(0xFF8BA888)
    private val sageLight = Color(0xFFA8C4A0)
    private val slateBlue = Color(0xFF6B8AAA)
    private val slateBlueLight = Color(0xFF8BA8C4)
    private val deepRed = Color(0xFF9B3A3A)
    private val deepRedLight = Color(0xFFB85A5A)
    private val teal = Color(0xFF3A8B8B)
    private val tealLight = Color(0xFF5AA8A8)
    private val plum = Color(0xFF7A5C8A)
    private val plumLight = Color(0xFF9A7CBA)
    private val infoBlue = Color(0xFF5AA8C4)

    val dark = MyColors(
        id = "dark",
        name = "Dark",
        primary = amberGold,
        primaryVariant = amberLight,
        onPrimary = Color(0xFF2A2520),
        secondary = walnutLight,
        secondaryVariant = walnutDark,
        onSecondary = Color(0xFFF5F0E8),
        background = Color(0xFF1E1B18),
        onBackground = cream,
        surface = Color(0xFF2D2822),
        onSurface = creamSoft,
        error = terracottaLight,
        onError = Color(0xFF3D1A08),
        success = sageLight,
        onSuccess = Color(0xFF1A2E18),
        warning = amberLight,
        onWarning = Color(0xFF3D2E08),
        info = infoBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = false
    )

    val light = MyColors(
        id = "light",
        name = "Light",
        primary = walnutDark,
        primaryVariant = walnutDeep,
        onPrimary = Color(0xFFF5F0E8),
        secondary = terracotta,
        secondaryVariant = terracottaLight,
        onSecondary = Color(0xFFFAF5F0),
        background = Color(0xFFFAF5F0),
        onBackground = Color(0xFF3D2E22),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF4A3828),
        error = terracotta,
        onError = Color(0xFFFFFFFF),
        success = sage,
        onSuccess = Color(0xFF1A2E18),
        warning = amberDark,
        onWarning = Color(0xFF3D2E08),
        info = walnutDark,
        onInfo = Color(0xFFFAF5F0),
        isLight = true
    )

    val obsidian = MyColors(
        id = "obsidian",
        name = "Obsidian",
        primary = slateBlueLight,
        primaryVariant = slateBlue,
        onPrimary = Color(0xFF0D1A22),
        secondary = warmGray,
        secondaryVariant = warmGrayDark,
        onSecondary = Color(0xFFF5F0E8),
        background = Color(0xFF0A0A0A),
        onBackground = cream,
        surface = Color(0xFF141414),
        onSurface = creamSoft,
        error = terracottaLight,
        onError = Color(0xFF3D1A08),
        success = sageLight,
        onSuccess = Color(0xFF1A2E18),
        warning = amberLight,
        onWarning = Color(0xFF3D2E08),
        info = infoBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = false,
    )

    val deepOcean = MyColors(
        id = "deep_ocean",
        name = "Deep Ocean",
        primary = tealLight,
        primaryVariant = teal,
        onPrimary = Color(0xFF0D2222),
        secondary = slateBlueLight,
        secondaryVariant = slateBlue,
        onSecondary = Color(0xFF0D1A22),
        background = Color(0xFF0A141C),
        onBackground = cream,
        surface = Color(0xFF111E28),
        onSurface = creamSoft,
        error = terracottaLight,
        onError = Color(0xFF3D1A08),
        success = sageLight,
        onSuccess = Color(0xFF1A2E18),
        warning = amberLight,
        onWarning = Color(0xFF3D2E08),
        info = infoBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = false
    )

    val twilight = MyColors(
        id = "twilight",
        name = "Twilight",
        primary = plumLight,
        primaryVariant = plum,
        onPrimary = Color(0xFF1A0D22),
        secondary = slateBlueLight,
        secondaryVariant = slateBlue,
        onSecondary = Color(0xFF0D1A22),
        background = Color(0xFF0F0D18),
        onBackground = cream,
        surface = Color(0xFF16131E),
        onSurface = creamSoft,
        error = terracottaLight,
        onError = Color(0xFF3D1A08),
        success = sageLight,
        onSuccess = Color(0xFF1A2E18),
        warning = amberLight,
        onWarning = Color(0xFF3D2E08),
        info = infoBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = false
    )

    val black = MyColors(
        id = "black",
        name = "Black",
        primary = deepRedLight,
        primaryVariant = deepRed,
        onPrimary = Color(0xFF220D0D),
        secondary = warmGray,
        secondaryVariant = warmGrayDark,
        onSecondary = Color(0xFFF5F0E8),
        background = Color(0xFF000000),
        onBackground = cream,
        surface = Color(0xFF0D0D0D),
        onSurface = creamSoft,
        error = terracottaLight,
        onError = Color(0xFF3D1A08),
        success = sageLight,
        onSuccess = Color(0xFF1A2E18),
        warning = amberLight,
        onWarning = Color(0xFF3D2E08),
        info = infoBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = false
    )

    val lightGray = MyColors(
        id = "light_gray",
        name = "Light Gray",
        primary = walnutDark,
        primaryVariant = walnutDeep,
        onPrimary = Color(0xFFF5F0E8),
        secondary = terracotta,
        secondaryVariant = terracottaLight,
        onSecondary = Color(0xFFFAF5F0),
        background = Color(0xFFEDE7E0),
        onBackground = Color(0xFF3D2E22),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF4A3828),
        error = terracotta,
        onError = Color(0xFFFFFFFF),
        success = sage,
        onSuccess = Color(0xFF1A2E18),
        warning = amberDark,
        onWarning = Color(0xFF3D2E08),
        info = slateBlue,
        onInfo = Color(0xFF0D1A22),
        isLight = true
    )


    fun getAll(): List<MyColors> {
        return listOf(
            dark,
            light,
            obsidian,
            deepOcean,
            twilight,
            black,
            lightGray,
        )
    }

    fun getDefaultDark() = dark
    fun getDefaultLight() = light
}