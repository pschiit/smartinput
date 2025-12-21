package com.pschiit.smartinput.ui

import android.view.inputmethod.InputMethodManager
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.getSystemService
import com.pschiit.smartinput.Device
import com.pschiit.smartinput.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceScreen(
    device: Device,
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
                            text = device.name.ifEmpty { stringResource(R.string.no_host_connected) }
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
        navigateToDeviceSelection = {})
}