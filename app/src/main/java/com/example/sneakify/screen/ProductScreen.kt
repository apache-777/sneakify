package com.example.sneakify.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sneakify.Navigation.NavigationItem
import com.example.sneakify.R
import com.example.sneakify.model.Product
import com.example.sneakify.screen.components.ProductItem

@Composable
fun ProductScreen(navController: NavController) {
    val products = remember { getProductList() }

    Column(
        modifier = Modifier
            .safeContentPadding(), // Apply safe content padding to avoid system bars overlap
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Image at the top
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.weight(1.1f))
            Image(
                painter = painterResource(id = R.drawable.splash),
                contentDescription = "App Logo",
                modifier = Modifier.size(55.dp).align(alignment = Alignment.CenterVertically)
            )
            Spacer(modifier = Modifier.weight(0.8f))
            IconButton(onClick = { navController.navigate(NavigationItem.SHOPPING_CART) }) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Shopping Cart",
                    modifier = Modifier.size(34.dp)
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize()
        ) {
            items(products) { product ->
                ProductItem(product = product) {
                    navController.navigate("${NavigationItem.PRODUCT_DETAILS}/${product.id}")
                }
            }
        }
    }
}

fun getProductList(): List<Product> {
    return listOf(
        Product(
            id = "1",
            color = Color.Magenta,
            price = 12000,
            name = "Shoes Purple",
            discountPrice = 10000,
            rating = 4.7f,
            imageRes = R.drawable.s1,
            size = 8
        ),
        Product(
            id = "2",
            color = Color.Blue,
            price = 13000,
            name = "Shoes Blue",
            discountPrice = 11000,
            rating = 4.8f,
            imageRes = R.drawable.s2,
            size = 9
        ),
        Product(
            id = "3",
            color = Color.Green,
            price = 16000,
            name = "Shoes Green",
            discountPrice = 13000,
            rating = 4.7f,
            imageRes = R.drawable.s3,
            size = 9
        ),
        Product(
            id = "4",
            color = Color.Red,
            price = 13000,
            name = "Shoes Red",
            discountPrice = 9999,
            rating = 4.6f,
            imageRes = R.drawable.s4,
            size = 8
        ),
        Product(
            id = "5",
            color = Color.Yellow,
            price = 14000,
            name = "Shoes Yellow",
            discountPrice = 11999,
            rating = 4.2f,
            imageRes = R.drawable.s5,
            size = 9
        ),
        Product(
            id = "6",
            color = Color.White,
            price = 17999,
            name = "Shoes Off White",
            discountPrice = 15000,
            rating = 4.8f,
            imageRes = R.drawable.s6,
            size = 10
        ),
        Product(
            id = "7",
            color = Color.Blue,
            price = 19000,
            name = "Shoes Blue",
            discountPrice = 16000,
            rating = 4.6f,
            imageRes = R.drawable.s7,
            size = 9
        ),
        Product(
            id = "8",
            color = Color.Black,
            price = 17000,
            name = "Shoes Black",
            discountPrice = 15000,
            rating = 4.8f,
            imageRes = R.drawable.s8,
            size = 8
        ),
        Product(
            id = "9",
            color = Color.LightGray,
            price = 17000,
            name = "Shoes Light Gray",
            discountPrice = 13000,
            rating = 4.7f,
            imageRes = R.drawable.s9,
            size = 11
        ),
        Product(
            id = "10",
            color = Color.DarkGray,
            price = 16000,
            name = "Shoes Dark Gray",
            discountPrice = 14000,
            rating = 4.8f,
            imageRes = R.drawable.s10,
            size = 9
        ),
        Product(
            id = "11",
            color = Color.White,
            price = 13000,
            name = "Shoes White",
            discountPrice = 11000,
            rating = 4.4f,
            imageRes = R.drawable.s11,
            size = 8
        ),
        Product(
            id = "12",
            color = Color.White,
            price = 15000,
            name = "Shoes White",
            discountPrice = 12999,
            rating = 4.8f,
            imageRes = R.drawable.s12,
            size = 9
        ),
        Product(
            id = "13",
            color = Color.Black,
            price = 16000,
            name = "Shoes BlacknWhite",
            discountPrice = 13999,
            rating = 4.7f,
            imageRes = R.drawable.s13,
            size = 10
        ),
        Product(
            id = "14",
            color = Color.Red,
            price = 18000,
            name = "Sleepers Red",
            discountPrice = 16000,
            rating = 4.9f,
            imageRes = R.drawable.s14,
            size = 9
        )
    )
}
