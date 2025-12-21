package com.pschiit.smartinput.deviceselection

import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.ui.WarningButton

data class DeviceSelectionState (
    val devices: List<Device>,
    val warningButton: WarningButton? = null
)