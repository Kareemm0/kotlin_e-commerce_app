package com.example.kotline_commerceapplication.Presentation.ViewModel.CategoryViewModel

import com.example.kotline_commerceapplication.Domain.Models.CategoriesResponse


sealed interface CategoriesState {

    data object CategoriesInitialState : CategoriesState

    data object CategoriesLoadingState : CategoriesState

    data class CategoriesSuccessState(val categories: CategoriesResponse) : CategoriesState

    data class CategoriesFailureState(val message: String) : CategoriesState
}
