package com.alejandrofi.Galeria.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alejandrofi.Galeria.ui.screens.HomeScreen
import com.alejandrofi.Galeria.viewmodel.GaleriaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GaleriaApp(
    galeriaViewModel: GaleriaViewModel = viewModel()
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()


    val uiState by galeriaViewModel.uiState.collectAsState()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { GaleriaTopBar(scrollBehavior = scrollBehavior) }
    ) { paddingValues ->
        Surface(modifier = Modifier.fillMaxSize()) {

            HomeScreen(
                galeriaUiState = uiState,
                contentPadding = paddingValues
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GaleriaTopBar(scrollBehavior: TopAppBarScrollBehavior, modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Galería de Perros",
                style = MaterialTheme.typography.headlineMedium
            )
        },
        scrollBehavior = scrollBehavior,
        modifier = modifier
    )
}