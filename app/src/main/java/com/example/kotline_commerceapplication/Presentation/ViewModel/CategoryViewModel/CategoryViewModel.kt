package com.example.kotline_commerceapplication.Presentation.ViewModel.CategoryViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotline_commerceapplication.Data.DataSource.CategoriesApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoriesApiService: CategoriesApiService
) : ViewModel() {


    private val _categoriesState = MutableStateFlow<CategoriesState>(
        CategoriesState.CategoriesLoadingState
    )
    var categoriesState = _categoriesState.asStateFlow()

    init {
        getCategories()
    }


    fun getCategories() {
        viewModelScope.launch {
            _categoriesState.value = CategoriesState.CategoriesLoadingState

            try {
                val response = categoriesApiService.getCategories()
                if (response.categories.isEmpty()) {
                    _categoriesState.value =
                        CategoriesState.CategoriesFailureState("Data Not Found")
                } else {
                    _categoriesState.value = CategoriesState.CategoriesSuccessState(response)
                }
            } catch (e: Exception) {
                _categoriesState.value = CategoriesState.CategoriesFailureState(e.toString())
            }
        }
    }
}