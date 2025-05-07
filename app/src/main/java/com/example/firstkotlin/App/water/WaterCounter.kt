package com.example.firstkotlin.App.water

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WaterCounter(modifier: Modifier = Modifier) {
    var count by rememberSaveable { mutableIntStateOf(0) }
    if (count > 0 ) {
        var showTask by remember { mutableStateOf(true) }
        if (showTask) {
//            WellnessTaskItem(
//                onClose = {count = 0},
//                taskName = "Have you taken your 15 minute walk today?",
//                modifier = modifier.padding(start = 8.dp)
//            )
            Text(
                text = "You've had $count glasses.",
                modifier = modifier.padding(8.dp)
            )

        }
    }
    Button(onClick = { count++ },
        modifier.padding(top = 8.dp),
        enabled = count < 5)
    {
        Text(
            text = "Add one",
            modifier = modifier.padding(4.dp)
        )
    }

    Button(onClick = { count = 0 },
        modifier.padding(top = 8.dp))
    {
        Text(
            text = "Recount",
            modifier = modifier.padding(4.dp)
        )
    }
}