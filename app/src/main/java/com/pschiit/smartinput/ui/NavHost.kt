package com.pschiit.smartinput.ui

import androidx.compose.foundation.layout.imePadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pschiit.smartinput.Device
import com.pschiit.smartinput.SmartInputState
import com.pschiit.smartinput.SmartInputViewModel

@Composable
fun SmartInputNavHost(
    viewModel: SmartInputViewModel) {
    val state by viewModel.smartInputState.collectAsState()
    val navHostController = rememberNavController()

    SmartInputNavHost(
        navHostController = navHostController,
        state = state)
}

@Composable
fun SmartInputNavHost(
    navHostController : NavHostController,
    state: SmartInputState
){
    NavHost(
        navController = navHostController,
        startDestination = state.currentDevice,
    ){
        composable<Device>{ backStackEntry ->
            val device: Device = backStackEntry.toRoute()
            DeviceScreen(
                device = device,
                navigateToDeviceSelection = { navHostController.navigate(DeviceSelection)},
                modifier = Modifier.imePadding()
            )
        }
        composable<DeviceSelection> {
            DeviceSelectionScreen(
                devices = state.devices,
                navigateToDevice = { navHostController.navigate(it) },
                navigateUp = {
                    if(navHostController.previousBackStackEntry == null){
                        navHostController.navigate(state.currentDevice)
                    }else{
                        navHostController.navigateUp()
                    }
                },
                warningButton = state.warningButton,
                modifier = Modifier.imePadding()
            )
        }
    }
}