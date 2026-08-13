package com.example.sensorapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SensorScreen(
    viewModel: SensorViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Accelerometer",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (!uiState.isAccelerometerAvailable) {

            Text(
                text = "Accelerometer is not available",
                style = MaterialTheme.typography.bodyLarge
            )

        } else {

            Text(
                text = "Accelerometer Available",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            SensorValueCard(
                name = "X Axis",
                value = uiState.sensorData.x
            )

            Spacer(modifier = Modifier.height(12.dp))

            SensorValueCard(
                name = "Y Axis",
                value = uiState.sensorData.y
            )

            Spacer(modifier = Modifier.height(12.dp))

            SensorValueCard(
                name = "Z Axis",
                value = uiState.sensorData.z
            )
        }
    }
}

@Composable
fun SensorValueCard(
    name: String,
    value: Float
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "%.2f m/s²".format(value),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}