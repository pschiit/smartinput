package com.pschiit.smartinput.deviceselection.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pschiit.smartinput.device.Device
import com.pschiit.smartinput.R

@Composable
fun DeviceList(
    navigateToDevice: (Device) -> Unit,
    devices : List<Device>,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
    ){
        items(devices){ device ->
            TextButton(
                onClick = { navigateToDevice(device) },
                modifier = Modifier.background(MaterialTheme.colorScheme.background)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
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

@Preview
@Composable
fun DeviceListPreview(){
    DeviceList(
        devices = listOf(
            Device("device 1"),
            Device("device 2")
        ),
        navigateToDevice = {}
    )
}