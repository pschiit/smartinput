package com.pschiit.smartinput.device

import com.pschiit.smartinput.ui.WarningButton

data class DeviceState (
    val device: Device,
    val warningButton: WarningButton? = null
)