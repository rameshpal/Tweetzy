package com.pal.tweetzy.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pal.tweetzy.ui.theme.ButtonColor

@Preview
@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(1f),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Loading....",
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

@Composable
fun CheckBoxWithText(
    label: String,
    state: Boolean,
    onStateChange: (Boolean) -> Unit
) {
    // Checkbox with text on right side
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .clickable(
                role = Role.Checkbox,
                onClick = {
                    onStateChange(!state)
                }
            )
            .padding(35.dp, 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = state,
            onCheckedChange = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = label)
    }
}

@Composable
fun ButtonView(modifier: Modifier = Modifier, label: String, onClick:() -> Unit) {
    Button(
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonColor,
            contentColor = androidx.compose.ui.graphics.Color.White
        ),
        onClick = onClick,
        shape = RoundedCornerShape(40),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 5.dp,
            pressedElevation = 8.dp,
            disabledElevation = 0.dp
        ), modifier = modifier
    ) {
        Text(label)
    }


}

