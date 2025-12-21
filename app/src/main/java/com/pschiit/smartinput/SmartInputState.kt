package com.pschiit.smartinput

import com.pschiit.smartinput.ui.WarningButton

data class SmartInputState (
    val currentDevice: Device = Device(""),
    val devices: List<Device> = listOf(
        Device("Device 1"),
        Device("Device 2"),
        ),
    val warningButton: WarningButton? = null
)