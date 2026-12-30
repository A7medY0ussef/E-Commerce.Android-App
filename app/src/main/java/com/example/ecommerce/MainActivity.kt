package com.example.ecommerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import com.example.ecommerce.core.theme.AppTheme
import com.example.ecommerce.core.theme.appTypo
import dagger.hilt.android.AndroidEntryPoint
import com.example.ecommerce.features.wishlisth.presentation.WishlistView

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = AppTheme.ColorScheme,
                typography = appTypo(),
                shapes = AppTheme.shapes
            ){
                WishlistView()
            }
        }
    }
}
