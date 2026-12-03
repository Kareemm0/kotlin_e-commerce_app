package com.example.kotline_commerceapplication.Presentation.ViewModel.ProductViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotline_commerceapplication.Data.DataSource.ProductsApiService
import com.example.kotline_commerceapplication.Domain.Models.ProductItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val productsApiService: ProductsApiService
) : ViewModel() {
    var state by mutableStateOf<List<ProductItem>>(emptyList())
    var uiState by mutableStateOf<ProductsUiStates>(
        ProductsUiStates.Loading
    )
    private val _productByIdState = MutableStateFlow<ProductsUiStates>(
        ProductsUiStates.GetProductDetailsLoadingState
    )

    val productByIdState = _productByIdState.asStateFlow()


    init {
        getProducts()
    }

    fun getProducts() {
        viewModelScope.launch {
            uiState = ProductsUiStates.Loading
            try {
                val response = productsApiService.getProducts()
                state = response.items
                uiState = ProductsUiStates.Success(state)
                println("Products: ${response.items}")
            } catch (e: Exception) {
                e.printStackTrace()
                uiState = ProductsUiStates.Error
            }
        }
    }

    fun getProductById(id: String) {
        viewModelScope.launch {
            _productByIdState.value = ProductsUiStates.GetProductDetailsLoadingState
            try {
                val response = productsApiService.getProductById(id)
                _productByIdState.value = ProductsUiStates.GetProductDetailsSuccessState(response)
            } catch (e: Exception) {
                _productByIdState.value =
                    ProductsUiStates.GetProductDetailsFailureState(e.toString())
            }

        }
    }
}
