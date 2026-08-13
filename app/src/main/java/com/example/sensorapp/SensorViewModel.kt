package com.example.sensorapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SensorViewModel(private val repository: SensorRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    init {
     checkSensorAvailability()
        startSensorData()
    }

    private fun checkSensorAvailability() {
        _uiState.value =
            _uiState.value.copy(isAccelerometerAvailable = repository.isAcceleratometerAvailable())
    }

    private fun startSensorData() {
     viewModelScope.launch {
        repository.getAcclerometer().collect { data ->
            _uiState.value = _uiState.value.copy(sensorData = data)
        }
    }

}}

data class UiState(
    val sensorData: DataModel = DataModel(),
    val isAccelerometerAvailable: Boolean = false,
    val isloading: Boolean = false
)