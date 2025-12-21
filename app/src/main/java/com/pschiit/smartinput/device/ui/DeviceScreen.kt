package com.pschiit.smartinput.device.ui

import android.view.inputmethod.InputMethodManager
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.LinkOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.getSystemService
import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.R
import com.pschiit.smartinput.device.DeviceState
import com.pschiit.smartinput.ui.WarningButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceScreen(
    state: DeviceState,
    navigateToDeviceSelection: () -> Unit,
    modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val inputMethodManager = context.getSystemService<InputMethodManager>()

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    TextButton(
                        onClick = navigateToDeviceSelection,
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Text(
                            text = state.device.name
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = navigateToDeviceSelection) {
                        Icon(
                            imageVector = Icons.Filled.LinkOff,
                            contentDescription = stringResource(R.string.link_off_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        inputMethodManager?.toggleSoftInput(0,0)
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Keyboard,
                            contentDescription = stringResource(R.string.keyboard_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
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
            DeviceLayout(
            )
        }
    }
}

@Preview
@Composable
fun DeviceScreenPreview() {
    DeviceScreen(
        state = DeviceState(
            device = Device(stringResource(R.string.no_host_connected)),
            warningButton = WarningButton(
                imageVector = Icons.Filled.Error,
                text = "Error Message",
                onClick = {})
        ),
        navigateToDeviceSelection = {},
    )
}