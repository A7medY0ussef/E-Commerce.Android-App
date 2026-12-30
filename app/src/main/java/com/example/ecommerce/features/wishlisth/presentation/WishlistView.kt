package com.example.ecommerce.features.wishlisth.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ecommerce.core.theme.AppColors
import com.example.ecommerce.features.categories.presentation.CategoriesView
import com.example.ecommerce.features.home.presentation.HomeView
import com.example.ecommerce.features.profile.presentation.ProfileView

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun WishlistView(viewModel: WishlistViewModel = hiltViewModel()) {
    var selectedTab by remember { mutableStateOf(2) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.message) {
        state.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.messageShown()
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        containerColor = AppColors.WHITE,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            if (selectedTab == 2) {
                WishlistHeader()
            }
        },
        bottomBar = {
            WishlistBottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { tab -> selectedTab = tab }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                0 -> HomeView()
                1 -> CategoriesView()
                2 -> {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center),
                            color = AppColors.MAIN
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(state.products, key = { it.id }) { product ->
                                WishlistItemCard(
                                    item = product,
                                    onRemove = { viewModel.remove(product.id) },
                                    onAddToCart = { viewModel.addToCart(product.id) }
                                )
                            }
                        }
                    }
                }
                3 -> ProfileView()
            }
        }
    }
}