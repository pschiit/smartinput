package com.pschiit.smartinput.deviceselection.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.R
import com.pschiit.smartinput.deviceselection.DeviceSelectionState
import com.pschiit.smartinput.ui.WarningButton
import kotlinx.serialization.Serializable

@Serializable
object DeviceSelection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceSelectionScreen(
    state: DeviceSelectionState,
    navigateUp: () -> Unit,
    navigateToDevice: (Device) -> Unit,
    modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Text(
                        text = stringResource(R.string.devices)
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = navigateUp) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.link_off_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {}
            )
        },
        modifier = modifier,
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ){
            if(state.warningButton != null){
                WarningButton(state.warningButton)
            }
            DeviceList(
                devices = state.devices,
                navigateToDevice = navigateToDevice,
                modifier = Modifier
            )
        }
    }
}


@Preview
@Composable
fun DeviceSelectionScreenPreview() {
    DeviceSelectionScreen(
        state = DeviceSelectionState(
            devices = listOf(
                Device("Device 1"),
                Device("Device 2")),
            warningButton = WarningButton(
                imageVector = Icons.Filled.Error,
                text = "Error Message",
                onClick = {}
            )
        ),
        navigateToDevice = {},
        navigateUp = {},
    )
}