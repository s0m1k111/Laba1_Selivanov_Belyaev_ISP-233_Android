package com.selbel.laba1_selivanov_belyaev_isp_233_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(
                modifier = Modifier
                    .background(color = Color.Red)
                    .padding(30.dp, 16.dp, 25.dp, 32.dp)
                    .border(
                        width = 2.dp,
                        color = Color.Blue,
                        shape = RoundedCornerShape(16.dp)
                    )
                    ,
                text = "Hello Nigga",
                fontWeight = FontWeight.Light,
                fontStyle = FontStyle.Italic,
                color = Color.Green,
                fontSize = 50.sp
            )
        }
        println("Hello Nigga")
    }
}
