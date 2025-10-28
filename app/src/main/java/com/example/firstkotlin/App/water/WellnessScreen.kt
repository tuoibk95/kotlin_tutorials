package com.example.firstkotlin.App.water

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun WellnessScreen(
    modifier: Modifier = Modifier,
    wellnessViewModel: WellnessViewModel = viewModel()
) {
    StatefulCounter(modifier, wellnessViewModel.count, wellnessViewModel::incrementCount)
    WellnessTasksList(
        modifier,
        wellnessViewModel.tasks,
        { task, checked -> wellnessViewModel.changeTaskChecked(task, checked) },
        { task -> wellnessViewModel.removeWT(task) }
    )
}