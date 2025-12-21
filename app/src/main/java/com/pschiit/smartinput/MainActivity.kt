package com.pschiit.smartinput

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BluetoothDisabled
import androidx.core.content.getSystemService
import com.pschiit.smartinput.ui.SmartInputNavHost
import com.pschiit.smartinput.ui.WarningButton
import com.pschiit.smartinput.ui.theme.SmartInputTheme

class MainActivity : ComponentActivity() {
    var bluetoothBroadcastReceiver : BroadcastReceiver? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = SmartInputViewModel()

        val bluetoothAdapter = getSystemService<BluetoothManager>()?.adapter
        if (bluetoothAdapter != null) {
            val bluetoothPermission =
                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
                    Manifest.permission.BLUETOOTH_CONNECT
                else
                    Manifest.permission.BLUETOOTH

            val intentLauncher =
                registerForActivityResult(
                    ActivityResultContracts.StartActivityForResult()
                ) { }

            val enableBluetoothWarning = WarningButton(
                imageVector = Icons.Filled.BluetoothDisabled,
                text = getString(R.string.enable_bluetooth_warning),
                onClick = {
                    intentLauncher.launch(Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE))
                }
            )

            val bluetoothPermissionLauncher =
                registerForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) {
                    if(bluetoothAdapter.isEnabled.not()){
                        viewModel.updateWarningButton(enableBluetoothWarning)
                        intentLauncher.launch(Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE))
                    }else{
                        viewModel.updateWarningButton(null)
                    }
                }

            val permissionWarning =  WarningButton(
                imageVector = Icons.Filled.BluetoothDisabled,
                text = getString(R.string.permission_bluetooth_warning),
                onClick = {
                    bluetoothPermissionLauncher.launch(bluetoothPermission)
                }
            )
            if(checkSelfPermission(bluetoothPermission) == PackageManager.PERMISSION_DENIED){
                viewModel.updateWarningButton(permissionWarning)
            }else if(bluetoothAdapter.isEnabled.not()){
                viewModel.updateWarningButton(enableBluetoothWarning)
            }

            bluetoothBroadcastReceiver = object : BroadcastReceiver(){
                override fun onReceive(context: Context?, intent: Intent?) {
                    if(intent?.action == BluetoothAdapter.ACTION_STATE_CHANGED){
                        val stateOn = BluetoothAdapter.STATE_ON == intent.getIntExtra(
                            BluetoothAdapter.EXTRA_STATE,
                            BluetoothAdapter.ERROR)
                        val activeWarning = viewModel.smartInputState.value.warningButton
                        if(activeWarning == enableBluetoothWarning
                            || activeWarning == null){
                            viewModel.updateWarningButton(
                                if(stateOn) null else enableBluetoothWarning)
                        }
                    }
                }
            }
            registerReceiver(
                bluetoothBroadcastReceiver,
                IntentFilter(BluetoothAdapter.ACTION_STATE_CHANGED))
        }

        enableEdgeToEdge()
        setContent {
            SmartInputTheme {
                SmartInputNavHost(
                    viewModel = viewModel)
            }
        }
    }

    override fun onDestroy(){
        super.onDestroy()
        if(bluetoothBroadcastReceiver != null){
            unregisterReceiver(bluetoothBroadcastReceiver)
        }
    }
}