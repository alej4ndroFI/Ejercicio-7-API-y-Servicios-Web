package com.alejandrofi.Galeria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.alejandrofi.Galeria.ui.GaleriaApp
import com.alejandrofi.Galeria.ui.theme.CatPhotoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            CatPhotoAppTheme {
                GaleriaApp()
            }
        }
    }
}