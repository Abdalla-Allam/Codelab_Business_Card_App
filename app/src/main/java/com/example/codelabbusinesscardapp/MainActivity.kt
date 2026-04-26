package com.example.codelabbusinesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.codelabbusinesscardapp.ui.theme.CodelabBusinessCardAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CodelabBusinessCardAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column() {
                        Modifier.padding(innerPadding)
                        Nameinfo()
                        Info()
                    }

                }
            }
        }
    }
}

@Composable
fun Nameinfo(){
    Modifier.padding(top = 50.dp)
    Column() {
        Image(
            painterResource(R.drawable.android_logo),
            contentDescription = null
        )
        Text("Aballa Allam",
            Modifier.padding(12.dp),
            fontSize = 16.sp,
        )
        Text("Android Developer",
            Modifier.padding(12.dp),
            fontSize = 10.sp
            )
    }
}

@Composable
fun Info(){
    Column(
        Modifier.SnapPosition.Center
    ) {
        Row(Modifier.padding(8.dp)) {
            Icon(
                painterResource(R.drawable.phone_24dp_000000),
                contentDescription = null,
                Modifier.padding(end = 8.dp),
            )
            Text("01200117316",)
        }
        Row(Modifier.padding(8.dp)) {
            Icon(
                painterResource(R.drawable.share_24dp_000000),
                contentDescription = null,
                Modifier.padding(end = 8.dp),
            )
            Text("@AndroidDev")
        }
        Row(Modifier.padding(8.dp)) {
            Icon(
                painterResource(R.drawable.mail_24dp_000000),
                contentDescription = null,
                Modifier.padding(end = 8.dp),
            )
            Text("abdalla.ahmedallam@gmail.com",)
        }
    }
}