package com.pschiit.smartinput.deviceselection

import androidx.lifecycle.ViewModel
import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.ui.WarningButton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DeviceSelectionViewModel(devices: List<Device>) : ViewModel() {
    private val _state = MutableStateFlow(DeviceSelectionState(devices))
    val state: StateFlow<DeviceSelectionState> = _state.asStateFlow()

    fun updateWarningButton(warningButton: WarningButton?){
        _state.update { currentState ->
            currentState.copy(
                warningButton = warningButton)
        }
    }

    fun updateDevices(devices : List<Device>){
        _state.update { currentState ->
            currentState.copy(
                devices = devices)
        }
    }
}