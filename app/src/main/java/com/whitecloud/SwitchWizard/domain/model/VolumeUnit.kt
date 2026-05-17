package com.whitecloud.SwitchWizard.domain.model

/**
 * Supported volume units.
 */
enum class VolumeUnit(val symbol: String, val label: String) {
    LITER("L", "Liter"),
    MILLILITER("mL", "Milliliter"),
    GALLON("gal", "Gallon (US)"),
    FLUID_OUNCE("fl oz", "Fluid Ounce"),
    CUBIC_METER("m³", "Cubic Meter");

    /** Conversion factor to liters (base unit). */
    val toLiters: Double
        get() = when (this) {
            LITER       -> 1.0
            MILLILITER  -> 0.001
            GALLON      -> 3.785411784
            FLUID_OUNCE -> 0.0295735296
            CUBIC_METER -> 1000.0
        }
}

/**
 * Pure conversion logic — no Android/UI dependencies.
 */
object VolumeConverter {

    /** Convert [value] from [source] unit to [target] unit. */
    fun convert(value: Double, source: VolumeUnit, target: VolumeUnit): Double {
        if (source == target) return value
        val liters = value * source.toLiters
        return liters / target.toLiters
    }

    /** Returns all conversions for [value], excluding [source] unit. */
    fun convertAll(value: Double, source: VolumeUnit): List<Pair<VolumeUnit, Double>> =
        VolumeUnit.entries
            .filter { it != source }
            .map { unit -> unit to convert(value, source, unit) }
}
