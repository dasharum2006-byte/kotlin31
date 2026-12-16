package com.example.module3task1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module3task1.ui.theme.Module3Task1Theme
import com.example.module3task1.ui.theme.Shapes

val cardList = listOf(
    Card(R.drawable.card_image_1, "Title 1", "Content 1"),
    Card(R.drawable.card_image_2, "Title 2", "Content 2"),
    Card(R.drawable.card_image_3, "Title 3", "Content 3"),
    Card(R.drawable.card_image_4, "Title 4", "Content 4"),
    Card(R.drawable.card_image_5, "Title 5", "Content 5"),
    Card(R.drawable.card_image_6, "Title 6", "Content 6"),
    Card(R.drawable.card_image_7, "Title 7", "Content 7"),
    Card(R.drawable.card_image_8, "Title 8", "Content 8")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module3Task1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ListSample(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = cardList) { item ->
            androidx.compose.material3.Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp, horizontal = 12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = item.imageResource),
                        contentDescription = item.title,
                        modifier = Modifier
                            .clip(Shapes.large)
                            .height(128.dp)
                            .width(128.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = item.content,
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Задание 1 — LazyColumn")
@Composable
fun ListSamplePreview() {
    Module3Task1Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            ListSample(modifier = Modifier.fillMaxSize())
        }
    }
}
