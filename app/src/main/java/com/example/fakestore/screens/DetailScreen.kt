package com.example.fakestore.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import com.example.fakestore.R
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder
import com.example.fakestore.data.Product

class DetailScreen(navController: NavController) {
    var i = 0
    @Composable
    fun DetailView(modifier: Modifier,product: Product) {
        ConstraintLayout(
            Modifier.fillMaxSize()
        ) {
            val (image,img, title, counter ,descriptionHeader, description, btn,price) = createRefs()
            LazyRow(
                modifier = Modifier
                    .padding(top = 24.dp)
                    .fillMaxHeight(0.32f)
                    .constrainAs(image) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
            ) {
                items(product.images){
                    image ->
                    @OptIn(ExperimentalGlideComposeApi::class)
                    GlideImage(
                        model = image,
                        contentDescription = "Images",
                        failure = placeholder(R.drawable.product),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.constrainAs(img){}
                    )
                }
            }
            Text(
                text = product.title,
                fontSize = 32.sp,
                modifier = Modifier.padding(16.dp)
                    .constrainAs(title) {
                    top.linkTo(image.bottom)
                    start.linkTo(parent.start)
                }
            )
            Text(
                text = "${product.price} $",
                fontSize = 32.sp,
                modifier = Modifier
                    .constrainAs(price){
                        top.linkTo(title.bottom)
                        end.linkTo(parent.end)
                    }
            )
            Text(
                text = product.description
                ,fontSize = 16.sp,
                modifier = Modifier.padding(8.dp)
                    .constrainAs(description){
                        top.linkTo(price.bottom)
                        start.linkTo(title.start)
                    }
            )
            Button({},
                modifier = Modifier.padding(24.dp)
                    .height(50.dp)
                    .fillMaxWidth()
                    .constrainAs(btn){
                    bottom.linkTo(parent.bottom)
                }
            ) {
                Text(text = "Add to Cart")
            }
        }
    }
    @Composable
    fun TextCounter(index :Int,modifier: Modifier){
        Text(
            text = "${index + 1}/3",
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(end = 16.dp,top = 32.dp)
                .background(Color.Black)
        )
    }
    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun DetailViewPreview() {
        DetailView(Modifier,Product())
    }
}