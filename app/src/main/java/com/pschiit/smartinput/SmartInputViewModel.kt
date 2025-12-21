package com.pschiit.smartinput

import androidx.lifecycle.ViewModel
import com.pschiit.smartinput.ui.WarningButton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SmartInputViewModel: ViewModel() {
    private val _smartInputState = MutableStateFlow(SmartInputState())
    val smartInputState: StateFlow<SmartInputState> = _smartInputState.asStateFlow()

    fun updateWarningButton(warningButton: WarningButton?){
        _smartInputState.update { currentState ->
            currentState.copy(
                warningButton = warningButton)
        }
    }

    fun updateCurrentDevice(device: Device){
        _smartInputState.update { currentState ->
            currentState.copy(
                currentDevice = device)
        }
    }

    fun updateDevices(devices : List<Device>){
        _smartInputState.update { currentState ->
            currentState.copy(
                devices = devices)
        }
    }
}