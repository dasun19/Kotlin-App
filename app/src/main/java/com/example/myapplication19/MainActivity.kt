package com.example.myapplication19

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication19.ui.theme.MyApplication19Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication19Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ButtonPart(
                        onClick = ()
                    )
                    TextPart(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    MyApplication19Theme {
//        Greeting("Android")
//    }
//}

@Composable
fun TextPart(modifier: Modifier = Modifier){
    Text(
        text = "Sample Text",
        modifier = modifier
    )
}


@Preview(showBackground = true)
@Composable
fun TextPartPreview() {
    MyApplication19Theme {
        TextPart()
    }
}

//@Composable
//fun ImagePart(modifier : Modifier = Modifier){
//    Image(
//        painter = painterResource(id = R.drawable.dog),
//        contentDescription = stringResource(id = R.string.dog_content_description)
//    )
//}

@Composable
fun ButtonPart (onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Text("Button")
    }
}

@Composable
fun Img() {
    TODO("Not yet implemented")
}