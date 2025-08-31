package com.madhu.realestate.feature.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.madhu.realestate.R
import com.madhu.realestate.ui.components.OptionRow
import com.madhu.realestate.ui.components.SpacerHeight
import com.madhu.realestate.ui.components.TopBar

@Composable
fun ProfileScreen(navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxSize()

            .background(color = colorResource(R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item {
            TopBar {
                navController.navigateUp()
            }
        }

        item {
            SpacerHeight(16.dp)
        }
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.mipmap.profile),
                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                        .height(220.dp)
                        .clip(RoundedCornerShape(30.dp))
                )

            }

        }
        item {
            SpacerHeight(16.dp)
        }

        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Sara Anderson",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.black)
                )
                SpacerHeight(4.dp)
                Text(
                    text = "+21212121212",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = colorResource(R.color.black)
                )
                SpacerHeight(4.dp)
                Text(
                    text = "saraanderson@gmail.com",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = colorResource(R.color.black)
                )

            }

        }
        item {
            SpacerHeight(24.dp)
        }
        item {
            OptionRow("Account Information")
        }
        item {
            OptionRow("Security")
        }
        item {
            OptionRow("Notifications")
        }
        item {
            OptionRow("Language")
        }
        item {
            OptionRow("Team & Conditions")
        }
        item {
            OptionRow("Privacy Policy")
        }
        item {
            SpacerHeight(8.dp)
        }

    }


}

@Composable
@Preview
fun previewProfile() {
    var navController = rememberNavController()
    ProfileScreen(navController)

}