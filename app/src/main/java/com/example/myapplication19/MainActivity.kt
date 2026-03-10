package com.example.myapplication19

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
//import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.remember
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp(){
    var showFullScreen by remember { mutableStateOf(false) }

    if (showFullScreen){
        DetailScreen(onBack = { showFullScreen = false})
    } else {
        MainScreen(onReadMore = { showFullScreen = true })
    }
}

@Composable
fun MainScreen(onReadMore: () -> Unit){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(
            modifier = Modifier
                .height(20.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.sample_photo),
            contentDescription = "Sample",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Spacer(
            modifier = Modifier
                .height(16.dp)
        )
        Text(
            text = "A breathtaking view of nature that inspires calm and wonder.",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier
                .height(16.dp)
        )

        Button(
            onClick = { onReadMore() },
            modifier = Modifier
                .height(50.dp)
                .width(150.dp)
        ){
            Text(
                text = "Read More",
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DetailScreen( onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.sample_photo),
            contentDescription = "Sample",
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Spacer(
            modifier = Modifier
                .height(16.dp)
        )

        Text(
            text = "Nature is a masterpiece of endless beauty and diversity. The gentle rustle of leaves, the soft ripple of a stream, and the majestic peaks of distant mountains combine to create a symphony of peace and serenity. Every sunrise brings a new palette of colors, casting golden light over meadows and forests. Birds sing melodious tunes, and the fragrance of wildflowers fills the air, creating a sense of harmony that soothes the mind and soul. Spending time in such surroundings allows one to reconnect with oneself, find inspiration, and experience the simple joys of life. Whether it's the quiet calm of a secluded forest or the vast openness of a sprawling landscape, nature offers a sanctuary from the chaos of daily life, reminding us to breathe deeply and appreciate the world around us. Each moment spent in this natural beauty encourages reflection, creativity, and gratitude.",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier
                .height(20.dp)
        )

        Button(
            onClick = { onBack()},
            modifier = Modifier
                .height(50.dp)
                .width(150.dp)

        ) {
            Text(
                text = "Back",
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}