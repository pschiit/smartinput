package com.pschiit.smartinput.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.device.DeviceViewModel
import com.pschiit.smartinput.device.ui.DeviceScreen
import com.pschiit.smartinput.deviceselection.DeviceSelectionViewModel
import com.pschiit.smartinput.deviceselection.ui.DeviceSelection
import com.pschiit.smartinput.deviceselection.ui.DeviceSelectionScreen

@Composable
fun SmartInputNavHost(
    deviceViewModel: DeviceViewModel,
    deviceSelectionViewModel: DeviceSelectionViewModel,
    modifier: Modifier = Modifier
) {
    val navHostController = rememberNavController()
    val deviceState by deviceViewModel.state.collectAsState()

    NavHost(
        navController = navHostController,
        startDestination = deviceState.device,
        modifier = modifier
    ){
        composable<Device>{
            val device: Device = it.toRoute()
            if(deviceState.device != device){
                deviceViewModel.updateDevice(device)
            }
            DeviceScreen(
                state = deviceState,
                navigateToDeviceSelection = { navHostController.navigate(DeviceSelection) },
            )
        }
        composable<DeviceSelection> {
            val deviceSelectionState by deviceSelectionViewModel.state.collectAsState()
            DeviceSelectionScreen(
                state = deviceSelectionState,
                navigateToDevice = {
                    deviceViewModel.updateDevice(it)
                    navHostController.navigate(it)
                },
                navigateUp = {
                    if (navHostController.previousBackStackEntry == null) {
                        navHostController.navigate(deviceState.device)
                    } else {
                        navHostController.navigateUp()
                    }
                },
            )
        }
    }
}