package io.trid.league.data.model

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<out T>(val data: T) : UiState<T>()
    data class Failure(val throwable: Throwable) : UiState<Nothing>()
}

inline fun <T> UiState<T>.onLoading(block: () -> Unit): UiState<T> {
    if (this is UiState.Loading) block()
    return this
}

inline fun <T> UiState<T>.onSuccess(block: (T) -> Unit): UiState<T> {
    if (this is UiState.Success) block(data)
    return this
}

inline fun <T> UiState<T>.onFailure(block: (Throwable) -> Unit): UiState<T> {
    if (this is UiState.Failure) block(throwable)
    return this
}

fun <T> UiState<T>.isLoading(): Boolean {
    return this is UiState.Loading
}

fun <T> UiState<T>.isSuccess(): Boolean {
    return this is UiState.Success
}

fun <T> UiState<T>.isFailure(): Boolean {
    return this is UiState.Failure
}