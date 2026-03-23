package com.alejandrofi.Galeria.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.alejandrofi.Galeria.R
import com.alejandrofi.Galeria.model.ImagenModel
import com.alejandrofi.Galeria.viewmodel.GaleriaUiState

@Composable
fun HomeScreen(
    galeriaUiState: GaleriaUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    when (galeriaUiState) {
        is GaleriaUiState.Loading -> LoadingScreen(modifier = modifier.padding(contentPadding).fillMaxSize())
        is GaleriaUiState.Success -> PhotosGridScreen(fotos = galeriaUiState.fotos, modifier = modifier.padding(contentPadding))
        is GaleriaUiState.Error -> ErrorScreen(modifier = modifier.padding(contentPadding).fillMaxSize())
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(contentAlignment = Alignment.Center, modifier = modifier) {

        Image(
            painter = painterResource(id = R.drawable.perro2),
            contentDescription = "Cargando",
            modifier = Modifier.size(200.dp)
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Box(contentAlignment = Alignment.Center, modifier = modifier) {

        Image(
            painter = painterResource(id = R.drawable.golden),
            contentDescription = "Error de conexión",
            modifier = Modifier.size(200.dp)
        )
    }
}

@Composable
fun PhotosGridScreen(fotos: List<ImagenModel>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(4.dp)
    ) {
        items(items = fotos, key = { foto -> foto.id }) { foto ->
            DogPhotoCard(foto = foto)
        }
    }
}

@Composable
fun DogPhotoCard(foto: ImagenModel, modifier: Modifier = Modifier) {
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(foto.imgUrl)
            .crossfade(true)
            .build(),
        contentDescription = "Foto de perro",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .padding(4.dp)
            .fillMaxWidth()
            .aspectRatio(1f)
    )
}