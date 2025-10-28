package com.example.firstkotlin.App.user.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.cancellation.CancellationException

open class BaseViewModel : ViewModel() {

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun launch(
        context: CoroutineContext = Dispatchers.IO,
        start: CoroutineStart = CoroutineStart.DEFAULT,
        showError: Boolean = true,
        block: suspend CoroutineScope.() -> Unit
    ): Job = viewModelScope.launch(context, start) {
        runCatching {
            block()
        }.onFailure { throwable ->
            if (throwable !is CancellationException && showError) {
                handleException(throwable)
            }
        }
    }

    private suspend fun handleException(throwable: Throwable) {
        // Emit error event to UI, or log it
        _uiEvent.emit(UiEvent.ShowError(throwable.message ?: "Đã xảy ra lỗi"))
    }

    // Emit UI events (snackbar, toast, etc.)
    fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.emit(event)
        }
    }

    // UI Event sealed class
    sealed class UiEvent {
        data class ShowError(val message: String) : UiEvent()
        data class ShowToast(val message: String) : UiEvent()
        object NavigateBack : UiEvent()
    }
}
