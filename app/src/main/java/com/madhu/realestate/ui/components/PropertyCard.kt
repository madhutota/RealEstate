package com.madhu.realestate.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.madhu.realestate.R
import com.madhu.realestate.core.model.Property
import com.madhu.realestate.utils.rememberDrawableId
import com.madhu.realestate.utils.rememberMipmapId

@Composable
fun PropertyCard(property: Property) {

    var white = colorResource(R.color.white)
    var blue = colorResource(R.color.blue)
    var black = colorResource(R.color.black)
    var grey = colorResource(R.color.grey)


    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .wrapContentSize()
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(color = white)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(rememberDrawableId(property.pickPath)),
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(233.dp)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "$${property.price}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.white),
                modifier = Modifier
                    .padding(start = 28.dp, bottom = 28.dp)
                    .align(alignment = Alignment.BottomStart)
                    .clip(RoundedCornerShape(50.dp))
                    .background(blue)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )


        }
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .padding(horizontal = 16.dp)
        ) {
            SpacerHeight(8.dp)
            Text(
                text = property.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.black)
            )
            Text(
                text = property.address,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.grey)
            )
            SpacerHeight(8.dp)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetalChip(icon = R.mipmap.bed, text = "${property.bed} Bed")
                MetalChip(icon = R.mipmap.bath, text = "${property.bath} Bath")
                MetalChip(
                    icon = R.mipmap.garage,
                    text = if (property.isGarage) "Car garage" else "non-car Garage"
                )
                MetalChip(icon = R.mipmap.size, text = "${property.bed} m²")
            }
        }


    }

}

@Composable
@Preview
fun propertyCardPreview() {
    PropertyCard(Property())
}