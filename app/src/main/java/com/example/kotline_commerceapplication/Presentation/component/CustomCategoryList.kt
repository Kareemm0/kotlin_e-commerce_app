package com.example.kotline_commerceapplication.Presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.kotline_commerceapplication.Core.Component.CustomAppImage
import com.example.kotline_commerceapplication.Core.Utils.AppColors
import com.example.kotline_commerceapplication.Presentation.ViewModel.CategoryViewModel.CategoriesState
import com.example.kotline_commerceapplication.Presentation.ViewModel.CategoryViewModel.CategoryViewModel
import com.example.kotline_commerceapplication.R

@Composable
fun CustomCategoryList() {

    val categoriesViewModel: CategoryViewModel = hiltViewModel()
    val categoriesState by categoriesViewModel.categoriesState.collectAsState()
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    )
    {
        when (val state = categoriesState) {
            is CategoriesState.CategoriesLoadingState -> CircularProgressIndicator()
            is CategoriesState.CategoriesFailureState -> Text("No Data Found ")
            is CategoriesState.CategoriesSuccessState -> repeat(state.categories.categories.size) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                shape = CircleShape, color = AppColors.transparent
                            )
                            .clickable {

                            }
                    ) {
                        CustomAppImage(
                            image = state.categories.categories[it].coverPictureUrl,
                            description = "Category",
                            modifier = Modifier.clip(
                                shape = CircleShape
                            ),
                            painter = painterResource(R.drawable.category)
                        )
                    }
                    Text(
                        text = state.categories.categories[it].name,
                        fontSize = 16.sp,
                        color = AppColors.primaryColor
                    )
                }
            }

            else -> {}
        }


    }
}
