package com.whitecloud.SwitchWizard.presentation.converter

import androidx.lifecycle.ViewModel
import com.whitecloud.SwitchWizard.domain.model.ConversionCategory
import com.whitecloud.SwitchWizard.domain.model.HeightConverter
import com.whitecloud.SwitchWizard.domain.model.HeightUnit
import com.whitecloud.SwitchWizard.domain.model.TemperatureConverter
import com.whitecloud.SwitchWizard.domain.model.TemperatureUnit
import com.whitecloud.SwitchWizard.domain.model.VolumeConverter
import com.whitecloud.SwitchWizard.domain.model.VolumeUnit
import com.whitecloud.SwitchWizard.domain.model.WeightConverter
import com.whitecloud.SwitchWizard.domain.model.WeightUnit
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/** Generic result item used by all categories. */
data class ConversionResultItem(
    val label: String,
    val symbol: String,
    val value: Double
)

data class ConverterUiState(
    val inputText: String = "",
    val selectedCategory: ConversionCategory = ConversionCategory.TEMPERATURE,
    // Per-category unit selection
    val selectedTemperatureUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val selectedHeightUnit: HeightUnit = HeightUnit.METER,
    val selectedWeightUnit: WeightUnit = WeightUnit.KILOGRAM,
    val selectedVolumeUnit: VolumeUnit = VolumeUnit.LITER,
    // Results
    val results: List<ConversionResultItem> = emptyList(),
    val isInputValid: Boolean = true
)

@HiltViewModel
class ConverterViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ConverterUiState())
    val uiState: StateFlow<ConverterUiState> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update { it.copy(inputText = text) }
        recalculate()
    }

    fun onCategoryChange(category: ConversionCategory) {
        _uiState.update { it.copy(selectedCategory = category, inputText = "", results = emptyList(), isInputValid = true) }
    }

    fun onTemperatureUnitChange(unit: TemperatureUnit) {
        _uiState.update { it.copy(selectedTemperatureUnit = unit) }
        recalculate()
    }

    fun onHeightUnitChange(unit: HeightUnit) {
        _uiState.update { it.copy(selectedHeightUnit = unit) }
        recalculate()
    }

    fun onWeightUnitChange(unit: WeightUnit) {
        _uiState.update { it.copy(selectedWeightUnit = unit) }
        recalculate()
    }

    fun onVolumeUnitChange(unit: VolumeUnit) {
        _uiState.update { it.copy(selectedVolumeUnit = unit) }
        recalculate()
    }

    private fun recalculate() {
        val state = _uiState.value
        val trimmed = state.inputText.trim()

        if (trimmed.isEmpty()) {
            _uiState.update { it.copy(results = emptyList(), isInputValid = true) }
            return
        }

        val value = trimmed.toDoubleOrNull()
        if (value == null) {
            _uiState.update { it.copy(results = emptyList(), isInputValid = false) }
            return
        }

        val results: List<ConversionResultItem> = when (state.selectedCategory) {
            ConversionCategory.TEMPERATURE ->
                TemperatureConverter.convertAll(value, state.selectedTemperatureUnit)
                    .map { (unit, result) -> ConversionResultItem(unit.label, unit.symbol, result) }

            ConversionCategory.HEIGHT ->
                HeightConverter.convertAll(value, state.selectedHeightUnit)
                    .map { (unit, result) -> ConversionResultItem(unit.label, unit.symbol, result) }

            ConversionCategory.WEIGHT ->
                WeightConverter.convertAll(value, state.selectedWeightUnit)
                    .map { (unit, result) -> ConversionResultItem(unit.label, unit.symbol, result) }

            ConversionCategory.VOLUME ->
                VolumeConverter.convertAll(value, state.selectedVolumeUnit)
                    .map { (unit, result) -> ConversionResultItem(unit.label, unit.symbol, result) }
        }

        _uiState.update { it.copy(isInputValid = true, results = results) }
    }
}
