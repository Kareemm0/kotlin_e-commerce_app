package com.example.kotline_commerceapplication.Presentation.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.kotline_commerceapplication.Core.Component.CustomAppButton
import com.example.kotline_commerceapplication.Core.Component.CustomAppImage
import com.example.kotline_commerceapplication.Core.Component.CustomBoxIcon
import com.example.kotline_commerceapplication.Core.Extensions.H
import com.example.kotline_commerceapplication.Core.Utils.AppColors
import com.example.kotline_commerceapplication.Presentation.ViewModel.ProductViewModel.ProductsUiStates
import com.example.kotline_commerceapplication.Presentation.ViewModel.ProductViewModel.ProductsViewModel
import com.example.kotline_commerceapplication.R

@Composable
fun ProductDetailsScreen(
    id: String
) {
    val viewModel: ProductsViewModel = hiltViewModel()
    val uiState by viewModel.productByIdState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.getProductById(id)
    }
    when (val state = uiState) {
        is ProductsUiStates.GetProductDetailsLoadingState -> CircularProgressIndicator(
            color = AppColors.primaryColor
        )

        is ProductsUiStates.GetProductDetailsFailureState -> Text("No Data Found")
        is ProductsUiStates.GetProductDetailsSuccessState -> Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(vertical = 40.dp, horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()
            ) {
                Box {}
                Text(
                    "Product Details",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,

                    )
                CustomBoxIcon(
                    icon = Icons.AutoMirrored.Outlined.ArrowForward,
                    contentDescription = "Favorite",
                    onClick = {},
                    iconColor = AppColors.black,

                    )

            }
            20.H
            CustomAppImage(
                image = state.product.coverPictureUrl,
                description = state.product.name,
                painter = painterResource(R.drawable.product),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        RoundedCornerShape(16)
                    ),
                contentScale = ContentScale.FillWidth

            )
            16.H

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    state.product.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.primaryColor
                )
                CustomBoxIcon(
                    icon = Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    onClick = {}
                )

            }
            16.H
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    state.product.price.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,

                    )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CustomBoxIcon(
                        icon = Icons.Outlined.Star,
                        contentDescription = "Favorite",
                        onClick = {},
                        iconColor = AppColors.star, backgroundColor = AppColors.transparent

                    )
                    Text(
                        state.product.rating.toString(),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,

                        )
                }
            }
            16.H
            Text(
                "Description: ", fontSize = 24.sp,
                fontWeight = FontWeight.Bold,

                )
            8.H
            Text(
                state.product.description,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.primaryColor
            )
            Spacer(modifier = Modifier.weight(1f))
            CustomAppButton(
                onClick = {},
                text = "Add To Cart",
                modifier = Modifier.fillMaxWidth()
            )

        }


        else -> {}
    }

}
