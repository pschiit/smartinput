package com.pschiit.smartinput

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pschiit.smartinput.ui.DeviceScreen
import com.pschiit.smartinput.ui.DeviceSelectionScreen
import com.pschiit.smartinput.ui.theme.SmartInputTheme
import kotlinx.serialization.Serializable

@Serializable
object DeviceSelection
@Serializable
data class Device(val name: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            SmartInputTheme {
                NavHost(
                    navController = navController,
                    startDestination = Device(""),
                ){
                    composable<Device>{ backStackEntry ->
                        val device: Device = backStackEntry.toRoute()
                        DeviceScreen(
                            device = device,
                            onNavigateToDeviceSelection = { navController.navigate(DeviceSelection)})
                    }
                    composable<DeviceSelection> {
                        DeviceSelectionScreen(
                            devices = listOf(
                                Device("Device 1"),
                                Device("Device 2")),
                            onNavigateToDevice = { navController.navigate(it) },
                            onNavigateUp = {
                                if(navController.previousBackStackEntry == null){
                                    navController.navigate(Device(""))
                                }else{
                                    navController.navigateUp()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}