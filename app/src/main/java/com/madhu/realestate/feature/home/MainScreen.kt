package com.madhu.realestate.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.madhu.realestate.R
import com.madhu.realestate.ui.components.CategoriesRow
import com.madhu.realestate.ui.components.HeaderSection
import com.madhu.realestate.ui.components.PropertyCard
import com.madhu.realestate.ui.components.SearchRow
import com.madhu.realestate.ui.components.SpacerHeight

@Composable
@Preview
fun MainScreen(modifier: Modifier = Modifier) {

    var items = remember { sampleProperties() }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(color = colorResource(R.color.lightGrey)),

        contentPadding = PaddingValues(bottom = 100.dp)

    ) {
        item { HeaderSection() }
        item { SpacerHeight(16.dp) }
        item { SearchRow() }
        item { SpacerHeight(16.dp) }
        item { CategoriesRow() }
        items(items) { property ->
            PropertyCard(property)
        }
        item { SpacerHeight(16.dp) }
    }

}