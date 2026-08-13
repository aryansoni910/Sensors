package com.example.sensorapp

import kotlinx.coroutines.flow.Flow

interface SensorRepository {
    fun getAcclerometer() : Flow<DataModel>
    fun isAcceleratometerAvailable() : Boolean


}