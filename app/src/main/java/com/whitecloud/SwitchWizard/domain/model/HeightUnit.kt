package com.whitecloud.SwitchWizard.domain.model

/**
 * Supported height/length units.
 */
enum class HeightUnit(val symbol: String, val label: String) {
    METER("m", "Meter"),
    CENTIMETER("cm", "Centimeter"),
    FEET("ft", "Feet"),
    INCH("in", "Inch"),
    MILE("mi", "Mile"),
    KILOMETER("km", "Kilometer");

    /** Conversion factor to meters (base unit). */
    val toMeters: Double
        get() = when (this) {
            METER      -> 1.0
            CENTIMETER -> 0.01
            FEET       -> 0.3048
            INCH       -> 0.0254
            MILE       -> 1609.344
            KILOMETER  -> 1000.0
        }
}

/**
 * Pure conversion logic — no Android/UI dependencies.
 */
object HeightConverter {

    /** Convert [value] from [source] unit to [target] unit. */
    fun convert(value: Double, source: HeightUnit, target: HeightUnit): Double {
        if (source == target) return value
        val meters = value * source.toMeters
        return meters / target.toMeters
    }

    /** Returns all conversions for [value], excluding [source] unit. */
    fun convertAll(value: Double, source: HeightUnit): List<Pair<HeightUnit, Double>> =
        HeightUnit.entries
            .filter { it != source }
            .map { unit -> unit to convert(value, source, unit) }
}
