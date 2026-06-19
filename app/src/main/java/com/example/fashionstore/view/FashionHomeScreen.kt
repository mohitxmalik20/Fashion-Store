package com.example.fashionstore.view

import android.R
import android.graphics.Paint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.text.font.FontFamily
import com.example.fashionstore.data.categoriesList
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import com.example.fashionstore.data.TopProduct
import com.example.fashionstore.data.itemsList
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.draw.shadow
import com.example.fashionstore.data.NewItem
import com.example.fashionstore.data.newinList

@Composable
fun FashionHomeScreen()
{
    Scaffold(
        bottomBar = { FashionBottomNavigationBar() }
    ) {
        innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            //Our top header row which has circular image,dropdown,cart icon
            HeaderRow()
            Spacer(modifier = Modifier.height(16.dp))
            // Search Bar
            FashionSearchBar()
            Spacer(modifier = Modifier.height(24.dp))
            // Banner
            GridBanner()
            Spacer(modifier = Modifier.height(10.dp))
            // Categories
            CategoriesHorizontalList()
            Spacer(modifier = Modifier.height(15.dp))
            //Top selling section
            TopSellingHorizontalList()
            Spacer(modifier = Modifier.height(24.dp))


            //new in section
            NewItemSection()
            //FashionBottomNavigationBar()
        }
    }
}

///////////////////
// ALL COMPOSABLE
///////////////////
@Composable
fun HeaderRow()
{
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        // the Circular Item
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.LightGray)
        )

        // Gender dropdown item

        var expanded by remember { mutableStateOf(false) }
        var selectedCategory by remember { mutableStateOf("Men") }
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .background(Color.LightGray)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = selectedCategory, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            //Spacer
            Icon(imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Selected Category",
                modifier = Modifier.size(15.dp)
                )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false }, // to close the menu if user tap outside
            modifier = Modifier.background(Color.White)
        ) {
            DropdownMenuItem(
                text = {Text("Men")},
                onClick = {
                    selectedCategory = "Men"
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {Text("Men")},
                onClick = {
                    selectedCategory = "Women"
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {Text("Men")},
                onClick = {
                    selectedCategory = "Kids"
                    expanded = false
                }
            )
        }

        // Cart button on header
        IconButton(
            onClick = {},
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFF6643CB)) // Matching the light purple/indigo accent color
        ) {
            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Color.White, modifier = Modifier.size(20.dp))
        }
    }
}

//This is search bar
@Composable
fun FashionSearchBar()
{
    OutlinedTextField(
        value = "",
        onValueChange = {},
        placeholder = { Text("Search", color = Color.Gray, fontSize = 15.sp)},
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null,tint = Color.Black)},
        shape = RoundedCornerShape(28.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
            .height(54.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color(0xFFF4F4F4),
            focusedContainerColor = Color(0xFFF4F4F4),
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Transparent
        )
    )
}

// Banner Area
@Composable
fun GridBanner()
{
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(140.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(2)})
        {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(15.dp))
                    .background(Color(0xFF9F7BFF))
                    .padding(16.dp),
                contentAlignment = Alignment.CenterStart
            )
            {
                Column(modifier = Modifier.height(90.dp).padding(horizontal = 60.dp),horizontalAlignment = Alignment.CenterHorizontally,verticalArrangement = Arrangement.Center) {
                    Text(text = "Big Sale", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, fontFamily = FontFamily.Cursive)
                    Text(text = "Up to 70% OFF", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}


@Composable
fun CategoriesHorizontalList()
{
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically)
     {
        Text(
            text = "Categories",
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Text(
            text = "See All",
            color = Color.DarkGray,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp).clickable {  /* future navigation */ }
        )
    }

    Spacer(modifier = Modifier.height(6.dp))
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(categoriesList){ item ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable{
                        // for navigation
                    }
                    .padding(4.dp)
            ) {
                // circular product icon
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF4F4F4)),
                    contentAlignment = Alignment.Center
                ){
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = item.item,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = item.item,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color =Color.DarkGray
                )

            }

        }
    }
}

// Top selling items area
@Composable
fun TopSellingHorizontalList()
{
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically)
    {
        Text(
            text = "Top Sellings",
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Text(
            text = "See All",
            color = Color.DarkGray,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp).clickable {  /* future navigation */ }
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(itemsList) { item ->
            ProductGridCard(product = item)
        }
    }
}

@Composable
fun ProductGridCard(product: TopProduct)
{
    Column(
        modifier = Modifier
            .width(165.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF4F4F4))
    )
    {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        {
            IconButton(
                onClick = { /*future Navigation*/},
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Fav",tint =Color.Black)

            }

            Text(text = "👕", fontSize = 54.sp, modifier = Modifier.align(Alignment.Center))
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text(
                text = product.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Rs.${product.price}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.Black)

                if (product.originalPrice != null) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Rs.${product.originalPrice}",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        textDecoration = TextDecoration.LineThrough
                    )
                }
            }
        }
    }
}

@Composable
fun FashionBottomNavigationBar() {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0xFFF4F4F4))
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Notifications, contentDescription = null) }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Person, contentDescription = null) }
        )
    }
}

/// NEW IN ITEM AREA
@Composable
fun NewItemSection() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        Text(
            text = "New In",
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Text(
            text = "See All",
            color = Color.DarkGray,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(horizontal = 20.dp).clickable {  /* future navigation */ }
        )
    }
    Spacer(modifier = Modifier.height(6.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        for (i in 0 until newinList.size step 2)
        {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    NewInCard(newin = newinList[i])

                }
                Spacer(modifier = Modifier.width(16.dp))
                if (i+1<newinList.size){
                Box(modifier = Modifier.weight(1f)) {
                        NewInCard(newin = newinList[i+1])
                    }
                }
                else{
                    Spacer(modifier=Modifier.weight(1f))
                }

            }
        }
        }
    }


@Composable
fun NewInCard(newin : NewItem)
{
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF4F4F4))
            .padding(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {

            // Placeholder for product image currently using icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFF9F7BFF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }
            IconButton(
                onClick = { /*future Navigation*/ },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(0.5.dp)
            ) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Fav", tint = Color.White)

            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = newin.title, fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis)
        Spacer(modifier = Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Rs.${newin.price}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))

        }

    }
}
