package com.madhu.realestate.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.madhu.realestate.R

@Composable
@Preview
fun HeaderSection() {
    Row(
        modifier = Modifier
            .padding(
                horizontal = 16.dp, vertical = 24.dp
            )
            .fillMaxWidth()
            .statusBarsPadding(), verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            contentDescription = "",
            painter = painterResource(id = R.mipmap.profile),
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)

        )
        Column(
            modifier = Modifier
                .padding(8.dp)
                .weight(1f)
        ) {

            Text(
                text = "Welcome",
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = colorResource(R.color.grey)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Sara Anderson",
                fontSize = 20.sp,
                fontWeight = FontWeight.Normal,
                color = colorResource(R.color.black)
            )

        }

        Image(
            painter = painterResource(R.mipmap.bell_icon),
            contentDescription = "",
            modifier = Modifier.size(48.dp)
        )


    }

}