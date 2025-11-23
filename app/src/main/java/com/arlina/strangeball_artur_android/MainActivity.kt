package com.arlina.strangeball_artur_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BallGameWithBackground()
        }
    }
}

@Composable
fun BallGameWithBackground() {
    var screen by remember { mutableStateOf("menu") }
    var message by remember { mutableStateOf("") }
    var balls by remember { mutableStateOf(listOf(true, true, true)) }
    var correctBall by remember { mutableStateOf(Random.nextInt(0, 3)) }

    when(screen) {
        "menu" -> {
            Box(Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = R.drawable.my_background),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Угадай шарик!", fontSize = 28.sp, color = Color.White)
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = {
                            balls = listOf(true, true, true)
                            correctBall = Random.nextInt(0, 3)
                            message = ""
                            screen = "game"
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCE93D8))
                    ) { Text("Старт", color = Color.Black) }
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD1C4E9))
                    ) { Text("Выйти", color = Color.Black) }
                }
            }
        }
        "game" -> {
            Box(Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = R.drawable.my_background),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Выбери правильный шарик", fontSize = 22.sp, color = Color.White)
                    Spacer(Modifier.height(32.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        balls.forEachIndexed { index, isVisible ->
                            if(isVisible) {
                                Box(
                                    Modifier
                                        .size(80.dp)
                                        .background(Color.White, CircleShape) // шарики белые
                                        .clickable {
                                            if(index == correctBall) {
                                                balls = balls.toMutableList().also { it[index] = false }
                                                message = "Ты выиграл!"
                                            } else {
                                                balls = balls.toMutableList().also { it[index] = false }
                                                message = "Ты проиграл!"
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {}
                            } else {
                                Box(Modifier.size(80.dp)) {}
                            }
                        }
                    }
                    Spacer(Modifier.height(32.dp))
                    if(message.isNotEmpty()) {
                        Text(message, fontSize = 24.sp, color = Color.White)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = {
                                balls = listOf(true, true, true)
                                correctBall = Random.nextInt(0, 3)
                                message = ""
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCE93D8))
                        ) { Text("Играть снова", color = Color.Black) }
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { screen = "menu" },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD1C4E9))
                        ) { Text("В меню", color = Color.Black) }
                    }
                }
            }
        }
    }
}