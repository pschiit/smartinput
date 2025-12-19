package com.pschiit.smartinput.ui

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pschiit.smartinput.Device
import com.pschiit.smartinput.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceScreen(
    device: Device,
    onNavigateToDeviceSelection: () -> Unit,
    modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    TextButton(
                        onClick = onNavigateToDeviceSelection,
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Text(
                            text = device.name.ifEmpty { stringResource(R.string.no_host_connected) }
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateToDeviceSelection) {
                        Icon(
                            imageVector = Icons.Filled.LinkOff,
                            contentDescription = stringResource(R.string.link_off_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Filled.Keyboard,
                            contentDescription = stringResource(R.string.keyboard_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
        modifier = modifier.imePadding(),
    ) { innerPadding ->
        LayoutScreen(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview
@Composable
fun DeviceScreenPreview() {
    DeviceScreen(
        device = Device(""),
        onNavigateToDeviceSelection = {})
}