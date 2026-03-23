package com.alejandrofi.Galeria.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alejandrofi.Galeria.network.DogApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class GaleriaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<GaleriaUiState>(GaleriaUiState.Loading)
    val uiState: StateFlow<GaleriaUiState> = _uiState.asStateFlow()

    init {
        obtenerImagenes()
    }

    private fun obtenerImagenes() {
        viewModelScope.launch {
            _uiState.value = GaleriaUiState.Loading
            try {
                val resultado = DogApi.retrofitService.getDogs()
                _uiState.value = GaleriaUiState.Success(resultado)
            } catch (e: IOException) {
                e.printStackTrace()
                _uiState.value = GaleriaUiState.Error
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = GaleriaUiState.Error
            }
        }
    }
}