package com.example.articulocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.articulocompose.ui.theme.ArticuloComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArticuloComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    Greeting(
                        title = "Android",
                        modifier = Modifier.padding()
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(title: String, text3:String, text4: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.)
    Box (modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillHeight
        )
        GreetingText(
            title = title,
            text3 = text3,
            text4 = text4,
            modifier = Modifier.fillMaxSize().padding(8.dp)
        )
    }
}

@Composable
fun GreetingText (title: String, text3:String, text4: String, modifier: Modifier = Modifier) {
    Column(verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)
    ) { Text(
        text = title,
        fontSize = 96.sp,
        fontFamily = FontFamily.Cursive,
        lineHeight = 116.sp,
        textAlign = TextAlign.Center
    )
        Text(
            text = text3,
            fontSize = 34.sp,
            modifier = Modifier.padding(16.dp).align(alignment = Alignment.CenterHorizontally)
        )
        Text(
            text = text4,
            fontSize = 34.sp,
            modifier = Modifier.padding(16.dp).align(alignment = Alignment.CenterHorizontally)
        ) }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArticuloComposeTheme {
        Greeting("Android")
    }
}