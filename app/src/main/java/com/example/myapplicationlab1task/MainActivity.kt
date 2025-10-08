package com.example.myapplicationlab1task

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicationlab1task.ui.theme.MyApplicationlab1taskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationlab1taskTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Executing(modifier = Modifier.background(Color.LightGray))
                }
            }
        }
    }
}


@Composable
fun Header(title:String ,p:String ,modifier: Modifier=Modifier ){
    val img= painterResource(R.drawable.kotlinlogo)
    Column( modifier = modifier
        .fillMaxWidth()
        .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = img,
            null,
            modifier = modifier
                .width(200.dp)
                .height(200.dp)
        )
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(10.dp),
            fontSize = 25.sp,
            color=Color.Magenta
        )
        Text(
            text = p,
            color = Color.Blue,
            fontSize = 20.sp
        )
    }
}

@Composable
fun Calling(img: Painter,text:String, modifier: Modifier= Modifier){
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center ,) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = img,
                null,
                modifier = modifier
                    .width(40.dp)
                    .height(40.dp),
                tint= Color.Blue
            )
            Text(
                text = text,
                modifier = modifier.width(180.dp),
                fontSize = 18.sp,
                color = Color.Magenta
            )
        }
    }
}

@Composable
fun Executing(modifier: Modifier= Modifier){
    val phone = painterResource(R.drawable.baseline_phone_24)
    val mail = painterResource(R.drawable.baseline_mail_24)
    val share = painterResource(R.drawable.baseline_share_24)


    Box(modifier
        .fillMaxSize()
        .padding(12.dp),
        ) {
        Header("Malak Sobhy", "Android Developer", modifier = Modifier.align(Alignment.Center))

        Column(
            modifier = modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        )
        {
            Calling(phone, "01128554899")
            Calling(mail, "malaaaaak52@gmail.com")
            Calling(share, "@AndroidDev")

        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    MyApplicationlab1taskTheme {
//        Greeting("Android")
//    }
//}