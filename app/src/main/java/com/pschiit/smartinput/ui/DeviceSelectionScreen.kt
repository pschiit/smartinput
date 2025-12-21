package com.pschiit.smartinput.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Error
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pschiit.smartinput.Device
import com.pschiit.smartinput.R
import kotlinx.serialization.Serializable

@Serializable
object DeviceSelection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceSelectionScreen(
    navigateUp: () -> Unit,
    navigateToDevice: (Device) -> Unit,
    devices : List<Device>,
    warningButton: WarningButton? = null,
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
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ){
            if(warningButton != null){
                item{
                    WarningButton(warningButton)
                }
            }
            items(devices){ device ->
                TextButton(
                    onClick = { navigateToDevice(device) },
                    modifier = Modifier
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                    ){
                        Icon(
                            imageVector = Icons.Filled.Computer,
                            contentDescription = stringResource(R.string.add_icon),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier
                                .clip(shape = RoundedCornerShape(percent = 100))
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(0.5f))
                                .padding(16.dp)
                        )
                        Text(
                            text = device.name,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun DeviceSelectionScreenPreview() {
    DeviceSelectionScreen(
        navigateToDevice = {},
        navigateUp = {},
        devices = listOf(
            Device("Device 1"),
            Device("Device 2")),
        warningButton = WarningButton(
            imageVector = Icons.Filled.Error,
            text = "Error Message",
            onClick = {}
        )
    )
}