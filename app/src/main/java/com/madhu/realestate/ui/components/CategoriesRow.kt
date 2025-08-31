package com.madhu.realestate.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.madhu.realestate.R

@Composable
fun CategoriesRow(modifier: Modifier = Modifier) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CategoryItem(icon = R.mipmap.cat_1, "House", modifier = Modifier.weight(1f))
        CategoryItem(icon = R.mipmap.cat_2, "Apartment", modifier = Modifier.weight(1f))
        CategoryItem(icon = R.mipmap.cat_3, "Villa", modifier = Modifier.weight(1f))
        CategoryItem(icon = R.mipmap.cat_4, "Bangola", modifier = Modifier.weight(1f))
        CategoryItem(icon = R.mipmap.cat_5, "Empty Land", modifier = Modifier.weight(1f))

    }

}