package com.madhu.realestate.feature.splash


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.madhu.realestate.R

@Composable
fun SplashScreen(
    onStartClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(id = R.mipmap.splash),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().weight(1f),
            contentScale = ContentScale.Crop

        )

        Text(
            text = stringResource(R.string.title),
            fontSize = 40.sp,
            lineHeight = 50.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.black),
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal = 16.dp)
                .fillMaxWidth()


        )
        Text(
            text = stringResource(R.string.loreum),
            fontSize = 16.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.Normal,
            color = colorResource(R.color.black),
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal =16.dp)
                .fillMaxWidth()
        )

        Row(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    onStartClick()
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = colorResource(R.color.white),
                    containerColor = colorResource(R.color.blue)
                ),
                modifier = Modifier
                    .weight(1f).height(50.dp)

            ) {
                Text(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Normal,
                    color = colorResource(R.color.white),
                    text = stringResource(R.string.proceed)

                )

            }
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = painterResource(R.mipmap.google),
                contentDescription = "",
                modifier = Modifier.size(50.dp)

            )



        }
        Spacer(modifier = Modifier.height(24.dp))

    }
}