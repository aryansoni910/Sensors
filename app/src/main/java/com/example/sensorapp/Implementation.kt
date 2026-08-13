package com.example.sensorapp

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class Implementation(context: Context) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

     fun getAccelatemeterData() : Flow<DataModel> = callbackFlow{
        if(accelerometer == null) {
            close()
            return@callbackFlow
        }

        val listener = object : SensorEventListener{
            override fun onSensorChanged(event: SensorEvent?) {
                event?:return
                val data = DataModel(event.values[0], event.values[1], event.values[2])
                trySend(data)
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

            }

        }
        sensorManager.registerListener(
            listener,
            accelerometer,
            SensorManager.SENSOR_DELAY_NORMAL
        )
        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }
    fun isAccelerometerAvailable() : Boolean {
        return accelerometer != null
    }


}