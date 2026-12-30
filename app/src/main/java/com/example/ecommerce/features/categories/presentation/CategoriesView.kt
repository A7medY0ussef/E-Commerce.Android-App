package com.example.ecommerce.features.categories.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ecommerce.core.theme.AppColors
import com.example.ecommerce.core.theme.appTypo

@Composable
fun CategoriesView() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.WHITE)
            .statusBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Categories Screen",
            style = appTypo().headlineLarge,
            color = AppColors.TEXT
        )
    }
}
