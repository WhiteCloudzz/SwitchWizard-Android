package com.whitecloud.SwitchWizard.domain.model

/**
 * Supported temperature units.
 */
enum class TemperatureUnit(val symbol: String, val label: String) {
    CELSIUS("°C", "Celsius"),
    FAHRENHEIT("°F", "Fahrenheit"),
    KELVIN("K", "Kelvin")
}

/**
 * Pure conversion logic — no Android/UI dependencies.
 */
object TemperatureConverter {

    /** Convert [value] from [source] unit to [target] unit. */
    fun convert(value: Double, source: TemperatureUnit, target: TemperatureUnit): Double {
        if (source == target) return value

        // Step 1: source → Celsius
        val celsius = when (source) {
            TemperatureUnit.CELSIUS    -> value
            TemperatureUnit.FAHRENHEIT -> (value - 32) * 5.0 / 9.0
            TemperatureUnit.KELVIN     -> value - 273.15
        }

        // Step 2: Celsius → target
        return when (target) {
            TemperatureUnit.CELSIUS    -> celsius
            TemperatureUnit.FAHRENHEIT -> celsius * 9.0 / 5.0 + 32
            TemperatureUnit.KELVIN     -> celsius + 273.15
        }
    }

    /** Returns all conversions for [value], excluding [source] unit. */
    fun convertAll(value: Double, source: TemperatureUnit): List<Pair<TemperatureUnit, Double>> =
        TemperatureUnit.entries
            .filter { it != source }
            .map { unit -> unit to convert(value, source, unit) }
}
