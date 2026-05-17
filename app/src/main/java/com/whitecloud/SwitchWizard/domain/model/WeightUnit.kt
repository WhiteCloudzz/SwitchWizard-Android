package com.whitecloud.SwitchWizard.domain.model

/**
 * Supported weight/mass units.
 */
enum class WeightUnit(val symbol: String, val label: String) {
    KILOGRAM("kg", "Kilogram"),
    GRAM("g", "Gram"),
    POUND("lb", "Pound"),
    OUNCE("oz", "Ounce"),
    TON("t", "Metric Ton");

    /** Conversion factor to kilograms (base unit). */
    val toKilograms: Double
        get() = when (this) {
            KILOGRAM -> 1.0
            GRAM     -> 0.001
            POUND    -> 0.45359237
            OUNCE    -> 0.028349523125
            TON      -> 1000.0
        }
}

/**
 * Pure conversion logic — no Android/UI dependencies.
 */
object WeightConverter {

    /** Convert [value] from [source] unit to [target] unit. */
    fun convert(value: Double, source: WeightUnit, target: WeightUnit): Double {
        if (source == target) return value
        val kg = value * source.toKilograms
        return kg / target.toKilograms
    }

    /** Returns all conversions for [value], excluding [source] unit. */
    fun convertAll(value: Double, source: WeightUnit): List<Pair<WeightUnit, Double>> =
        WeightUnit.entries
            .filter { it != source }
            .map { unit -> unit to convert(value, source, unit) }
}
