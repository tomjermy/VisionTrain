package com.example.visiontrain.ui.home.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdListView() {
    data class CarouselItem(
        val id: Int,
        val title: String,
        val description: String
    )

    val items = remember {
        listOf(
            CarouselItem(0, "广告1", "这是第一个广告"),
            CarouselItem(1, "广告2", "这是第二个广告"),
            CarouselItem(2, "广告3", "这是第三个广告"),
            CarouselItem(3, "广告4", "这是第四个广告"),
            CarouselItem(4, "广告5", "这是第五个广告"),
        )
    }

    // 简单的水平滚动列表实现
    androidx.compose.foundation.lazy.LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 16.dp, bottom = 16.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
    ) {
        items.forEach { item ->
            item {
                Card(
                    modifier = Modifier
                        .width(186.dp)
                        .height(205.dp)
                ) {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .height(205.dp),
                        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}