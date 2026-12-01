package com.example.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * ROHIT OS Design System — Core Color Tokens
 *
 * Visual identity: Matte Black primary surfaces, layered Dark Charcoal panels,
 * Deep Crimson Red primary signature accent, and restrained tactical neon highlights
 * calibrated for 120Hz AMOLED displays (such as OPPO CPH2613).
 */
object RohitColors {
    // Primary Matte Black & Dark Charcoal Surfaces
    val MatteBlack = Color(0xFF070709)
    val DeepObsidian = Color(0xFF0C0C10)
    val CharcoalBase = Color(0xFF131318)
    val CharcoalElevated = Color(0xFF1A1A22)
    val CharcoalHigh = Color(0xFF23232D)
    val CharcoalBorder = Color(0xFF2E2E3A)

    // Signature Accent — Deep Crimson Red
    val DeepCrimson = Color(0xFFC8102E)
    val CrimsonGlow = Color(0xFFE11D48)
    val CrimsonBright = Color(0xFFFF3B5C)
    val CrimsonMuted = Color(0xFF7A0B1E)
    val CrimsonContainer = Color(0xFF2D0B12)

    // Alternate OS Accent Presets (for Settings & AI Customisation)
    val CyberCyan = Color(0xFF00D4FF)
    val CyberCyanGlow = Color(0xFF38BDF8)
    val CyberCyanContainer = Color(0xFF082734)

    val StealthSilver = Color(0xFFD4D7E0)
    val StealthSilverGlow = Color(0xFFF1F5F9)
    val StealthContainer = Color(0xFF23252E)

    val AmberForge = Color(0xFFF59E0B)
    val AmberForgeGlow = Color(0xFFFBBF24)
    val AmberForgeContainer = Color(0xFF302006)

    // Semantic Tactical Signals
    val SignalEmerald = Color(0xFF10B981)
    val SignalEmeraldContainer = Color(0xFF07291E)
    val SignalAmber = Color(0xFFF59E0B)
    val SignalAmberContainer = Color(0xFF2E2007)
    val SignalCyan = Color(0xFF06B6D4)
    val SignalCyanContainer = Color(0xFF082630)
    val SignalDanger = Color(0xFFEF4444)
    val SignalDangerContainer = Color(0xFF330C0F)

    // Typography & Foreground Ink
    val TextPrimary = Color(0xFFF4F4F7)
    val TextSecondary = Color(0xFFA1A1B2)
    val TextTertiary = Color(0xFF6B6B7C)
    val PureWhite = Color(0xFFFFFFFF)
}

enum class AccentPreset(
    val id: String,
    val displayName: String,
    val primary: Color,
    val glow: Color,
    val container: Color,
    val onContainer: Color
) {
    DEEP_CRIMSON(
        id = "DEEP_CRIMSON",
        displayName = "Deep Crimson",
        primary = RohitColors.DeepCrimson,
        glow = RohitColors.CrimsonGlow,
        container = RohitColors.CrimsonContainer,
        onContainer = Color(0xFFFFD8DF)
    ),
    CYBER_CYAN(
        id = "CYBER_CYAN",
        displayName = "Tactical Cyan",
        primary = RohitColors.CyberCyan,
        glow = RohitColors.CyberCyanGlow,
        container = RohitColors.CyberCyanContainer,
        onContainer = Color(0xFFCFFAFE)
    ),
    STEALTH_SILVER(
        id = "STEALTH_SILVER",
        displayName = "Stealth Titanium",
        primary = RohitColors.StealthSilver,
        glow = RohitColors.StealthSilverGlow,
        container = RohitColors.StealthContainer,
        onContainer = Color(0xFFF8FAFC)
    ),
    AMBER_FORGE(
        id = "AMBER_FORGE",
        displayName = "Amber Forge",
        primary = RohitColors.AmberForge,
        glow = RohitColors.AmberForgeGlow,
        container = RohitColors.AmberForgeContainer,
        onContainer = Color(0xFFFEF3C7)
    );

    companion object {
        fun fromId(id: String?): AccentPreset =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: DEEP_CRIMSON
    }
}

enum class WallpaperPreset(
    val id: String,
    val displayName: String,
    val subtitle: String
) {
    CRIMSON_GRID("CRIMSON_GRID", "Crimson Horizon", "Matte obsidian blades with deep crimson arc"),
    OBSIDIAN_MESH("OBSIDIAN_MESH", "Obsidian Hex", "Dark charcoal geometric cyber contours"),
    PURE_MATTE("PURE_MATTE", "Pure Matte Black", "Zero-distraction AMOLED power saver"),
    CRIMSON_PULSE("CRIMSON_PULSE", "Crimson Core", "Subtle radial crimson ambient gradient");

    companion object {
        fun fromId(id: String?): WallpaperPreset =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: CRIMSON_GRID
    }
}
