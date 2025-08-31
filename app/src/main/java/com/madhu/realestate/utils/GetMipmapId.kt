package com.madhu.realestate.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext


@Composable
fun rememberMipmapId(name: String): Int {
    val context = LocalContext.current
    return remember(name) {
        context.resources.getIdentifier(name, "mipmap", context.packageName)

    }
}

@Composable
fun rememberDrawableId(name: String): Int {
    var context = LocalContext.current
    return remember(key1 = name) {
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }

}