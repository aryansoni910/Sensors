package com.example.sensorapp

import kotlinx.coroutines.flow.Flow

class RepositoryImplemntation(private val sensorRepository: Implementation): SensorRepository {
    override fun getAcclerometer(): Flow<DataModel> {return sensorRepository.getAccelatemeterData()}
    override fun isAcceleratometerAvailable() = sensorRepository.isAccelerometerAvailable()
}