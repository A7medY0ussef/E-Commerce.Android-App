package com.example.ecommerce.features.wishlisth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.core.utils.Resource
import com.example.ecommerce.features.wishlisth.domain.Product
import com.example.ecommerce.features.wishlisth.domain.WishlistRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class WishlistUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val message: String? = null
)

@HiltViewModel
class WishlistViewModel @Inject constructor(
    private val repository: WishlistRepository
) : ViewModel() {

    private val _state = MutableStateFlow(WishlistUiState())
    val state = _state.asStateFlow()

    init {
        loadWishlist()
    }

    fun messageShown() {
        _state.update { it.copy(message = null) }
    }

    fun loadWishlist() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, message = null) }
            when (val result = repository.getWishlist()) {
                is Resource.Success -> _state.update {
                    it.copy(isLoading = false, products = result.data)
                }
                is Resource.Error -> _state.update {
                    it.copy(isLoading = false, message = result.message)
                }
            }
        }
    }

    fun remove(productId: String) {
        viewModelScope.launch {
            when (val result = repository.remove(productId)) {
                is Resource.Success -> _state.update { state ->
                    state.copy(products = state.products.filter { it.id != productId })
                }
                is Resource.Error -> _state.update { it.copy(message = result.message) }
            }
        }
    }

    fun addToCart(productId: String) {
        viewModelScope.launch {
            val text = when (val result = repository.addToCart(productId)) {
                is Resource.Success -> "Added to cart"
                is Resource.Error -> result.message
            }
            _state.update { it.copy(message = text) }
        }
    }
}