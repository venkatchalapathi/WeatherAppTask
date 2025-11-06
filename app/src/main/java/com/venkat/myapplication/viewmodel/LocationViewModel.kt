package com.venkat.myapplication.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venkat.myapplication.model.LocationRepository
import com.venkat.myapplication.model.LocationResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


sealed class UiState{
    object Loading:UiState()
    data class Success(val data: LocationResponse):UiState()
    data class Error(val message:String):UiState()
}
class LocationViewModel: ViewModel() {
    val repository by lazy {
        LocationRepository()
    }

    private val _uistate = MutableStateFlow<UiState>(UiState.Loading)
    val uistate = _uistate.asStateFlow()

    init {
        getLocation()
    }

    private fun getLocation(){
        viewModelScope.launch {
            _uistate.value = UiState.Loading
            repository.getlocation().fold(
                onSuccess = {
                    Log.d("TAG", "getLocation: Success ${it}")
                    _uistate.value = UiState.Success(it)
                },
                onFailure = {
                    // Handle error
                    Log.d("TAG", "getLocation: ${it.message}")
                    _uistate.value = UiState.Error(it.message ?: "Unknown Error")
                }
            )
        }

    }
}