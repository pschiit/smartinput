package com.pschiit.smartinput.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pschiit.smartinput.R


data class WarningButton(
    val imageVector: ImageVector,
    val text: String,
    val onClick: () -> Unit
)

@Composable
fun WarningButton(
    warningButton: WarningButton,
    modifier: Modifier = Modifier){
    TextButton(
        onClick = warningButton.onClick,
        modifier = modifier
            .clip(shape = RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.errorContainer),
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
        ){
            Icon(
                imageVector = warningButton.imageVector,
                contentDescription = stringResource(R.string.add_icon),
                tint = MaterialTheme.colorScheme.onError,
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(percent = 100))
                    .background(MaterialTheme.colorScheme.error.copy(0.5f))
                    .padding(16.dp)
            )
            Text(
                text = warningButton.text,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier
                    .padding(16.dp)
            )
        }
    }
}

@Preview
@Composable
fun WarningButtonPreview(){
    WarningButton(
        warningButton = WarningButton(
        imageVector = Icons.Filled.Error,
        text = "Error Message",
        onClick = {}
        )
    )
}