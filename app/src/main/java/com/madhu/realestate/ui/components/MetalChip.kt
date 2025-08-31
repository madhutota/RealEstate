package com.madhu.realestate.ui.components

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.madhu.realestate.R

@Composable
fun MetalChip(icon: Int, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {

        Image(
            painter = painterResource(icon),
            contentDescription = text,
            modifier = Modifier.size(16.dp)
        )
        SpacerWidth(8.dp)
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = colorResource(R.color.grey)
        )

    }
}