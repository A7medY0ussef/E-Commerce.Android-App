package com.example.ecommerce.features.wishlisth.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ecommerce.R
import com.example.ecommerce.core.theme.AppColors
import com.example.ecommerce.core.theme.appTypo

@Composable
fun WishlistHeader() {
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.WHITE)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.img_route_logo),
            contentDescription = "Route Logo",
            tint = AppColors.MAIN,
            modifier = Modifier.height(24.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "what do you search for?",
                        style = appTypo().bodyMedium,
                        color = AppColors.DESCRIPTION
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = AppColors.MAIN
                    )
                },
                shape = androidx.compose.foundation.shape.RoundedCornerShape(25.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppColors.MAIN,
                    unfocusedBorderColor = AppColors.MAIN,
                    focusedContainerColor = AppColors.WHITE,
                    unfocusedContainerColor = AppColors.WHITE
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                singleLine = true
            )

            IconButton(
                onClick = { /* Navigate to Cart */ },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ShoppingCart,
                    contentDescription = "Shopping Cart",
                    tint = AppColors.MAIN,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
