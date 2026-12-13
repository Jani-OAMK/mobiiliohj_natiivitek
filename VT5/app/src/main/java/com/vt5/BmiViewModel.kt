package com.vt5

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() = { heightInput.toFloatOrNull() ?: 0 }

    private val weight: Float
        get() = { weightInput.toFloatOrNull() ?: 0 }

    val bmi: Float
        get() {
            return if (weight > 0f && height > 0f) weight / (height * height) else 0f
        }
}