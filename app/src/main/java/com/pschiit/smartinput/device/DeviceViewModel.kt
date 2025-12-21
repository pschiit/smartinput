package com.pschiit.smartinput.device

import androidx.lifecycle.ViewModel
import com.pschiit.smartinput.ui.WarningButton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DeviceViewModel(device: Device) : ViewModel() {
    private val _state = MutableStateFlow(DeviceState(device))
    val state: StateFlow<DeviceState> = _state.asStateFlow()

    fun updateWarningButton(warningButton: WarningButton?){
        _state.update { currentState ->
            currentState.copy(
                warningButton = warningButton)
        }
    }

    fun updateDevice(device: Device){
        _state.update { currentState ->
            currentState.copy(
                device = device)
        }
    }
}