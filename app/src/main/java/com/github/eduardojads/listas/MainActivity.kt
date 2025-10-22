package com.github.eduardojads.listas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.eduardojads.listas.repository.getAllProducts
import com.github.eduardojads.listas.repository.getAllPublishers
import com.github.eduardojads.listas.repository.getBy
import com.github.eduardojads.listas.repository.getNameBy
import com.github.eduardojads.listas.ui.components.CardList
import com.github.eduardojads.listas.ui.components.PublisherCard
import com.github.eduardojads.listas.ui.components.SearchBar
import com.github.eduardojads.listas.ui.theme.ListasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {

    var searchTextState by remember { mutableStateOf("") }
    var publisherState by remember { mutableStateOf(getAllPublishers()) }
    var productsListState by remember { mutableStateOf(getAllProducts()) }

    Column(modifier = modifier.padding(16.dp))
    {
        Text(
            text = "Boardgames",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        SearchBar(
            label = "Nome do jogo",
            searchText = searchTextState,
            onSearchTextChange = {
                searchTextState = it
            },
            onSearch = {
                productsListState = getNameBy(it)

            },
            onClear = {
                searchTextState = ""
                productsListState = getAllProducts()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow (
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            items(publisherState) { publisher ->
                PublisherCard(publisher) {
                    productsListState = getBy(publisher)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn (modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)){
            items(productsListState) { product ->
                CardList(product)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GameScreenPreview(modifier: Modifier = Modifier) {
    GameScreen()
}


