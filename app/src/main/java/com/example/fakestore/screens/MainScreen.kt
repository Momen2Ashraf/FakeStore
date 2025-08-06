package com.example.fakestore.screens

import com.example.fakestore.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder
import com.example.fakestore.data.Product
import com.example.fakestore.ui.theme.lightGray
import com.example.fakestore.viewmodel.ProductsViewModel
import com.google.gson.Gson
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class MainScreen(val navController: NavController) {

    @Composable
    fun ProductsList(modifier: Modifier = Modifier, viewModel: ProductsViewModel) {
        val productList by viewModel.products
        println("Product count: ${productList.size}")

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            modifier = modifier.padding(4.dp, top = 16.dp)
        ) {
            items(productList) { product ->
                ProductView(product = product)

            }
        }
    }

    @Composable
    fun ProductView(product: Product) {
        Card(
            onClick = {
                val productJson = URLEncoder.encode(Gson().toJson(product), StandardCharsets.UTF_8.toString())
                navController.navigate("screen2/$productJson")
            },
            colors = CardDefaults.cardColors(lightGray),
            modifier = Modifier
                .padding(top = 4.dp, start = 4.dp)
                .wrapContentSize()
        ) {
            ConstraintLayout(
                Modifier
                    .padding(16.dp)
                    .width(160.dp)
                    .height(320.dp)
            ) {
                val (image, title, description, price) = createRefs()

                @OptIn(ExperimentalGlideComposeApi::class)
                GlideImage(
                    model = product.images[0],
                    contentDescription = product.title,
                    failure = placeholder(R.drawable.product),
                    modifier = Modifier
                        .background(Color.White)
                        .size(200.dp)
                        .constrainAs(image) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                )

                Text(
                    text = product.title,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .constrainAs(title) {
                            top.linkTo(image.bottom)
                            start.linkTo(image.start)
                        }
                )

                Text(
                    text = product.description,
                    fontSize = 12.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .constrainAs(description) {
                            top.linkTo(title.bottom)
                            start.linkTo(title.start)
                        }
                )

                Text(
                    text = "${product.price} $",
                    fontSize = 24.sp,
                    modifier = Modifier
                        .padding(8.dp)
                        .background(lightGray)
                        .padding(8.dp)
                        .constrainAs(price) {
                            bottom.linkTo(parent.bottom)
                            end.linkTo(parent.end)
                        }
                )
            }
        }
    }
}
