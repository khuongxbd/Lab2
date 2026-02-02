package com.example.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCard()
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // TOP PART
        Column(
            modifier = Modifier
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Avatar
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )

            Text(
                text = "Nguyễn Xuân Khương",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "AI Student",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        // BOTTOM PART - CONTACT
        Column(
            modifier = Modifier
                .padding(bottom = 60.dp)
        ) {
            ContactRow("📞", "0347 185 246")
            ContactRow("🌐", "@KhuongXuanFB")
            ContactRow("✉️", "khuongnx.24ai@vku.udn.vn")
        }
    }
}

@Composable
fun ContactRow(icon: String, text: String) {
    Row(
        modifier = Modifier
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 18.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = text, fontSize = 16.sp)
    }
}
