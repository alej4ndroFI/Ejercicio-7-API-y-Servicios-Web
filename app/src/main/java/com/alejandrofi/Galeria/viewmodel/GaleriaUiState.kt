package com.alejandrofi.Galeria.viewmodel

import com.alejandrofi.Galeria.model.ImagenModel

sealed interface GaleriaUiState {
    data class Success(val fotos: List<ImagenModel>) : GaleriaUiState
    object Error : GaleriaUiState
    object Loading : GaleriaUiState
}