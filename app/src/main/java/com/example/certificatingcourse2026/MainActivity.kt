package com.example.certificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificatingcourse2026.ui.theme.CertificatingCourse2026Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CerificatingCourse(
                        name = "Alejandro Villaseñor Olguin",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CerificatingCourse(name: String, modifier: Modifier = Modifier) {

    Column() {
        Box(
            modifier = Modifier.fillMaxWidth()
        )
        {
            Image(
                painter =
                    painterResource(id = R.drawable.escudo1),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
                    .size(width = 50.dp, height = 50.dp),
                    alpha = 1.0f


                )
            Image(
                painter =
                    painterResource(id = R.drawable.escudo2),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(width = 50.dp, height = 50.dp),




            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Academia de arte",
            fontSize = 30.sp, // sp es para el tamaño de la letra
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "This certificate is presented to:",
            fontSize = 20.sp, // sp es para el tamaño de la letra
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

    }
    Column(

        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center


    ) {

        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.brush
                ),
                contentDescription = null,
                alpha = 0.4F,
                modifier = modifier
                    .fillMaxWidth()
            )




            Text(
                text = name,
                fontSize = 35.sp, // sp es para el tamaño de la letra
                fontWeight = FontWeight.Bold,
                modifier = modifier
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
        val number = 120
        val course = "Pintura y Composición Avanzada"


        Text(
            text = "has completed a $number hours course on",
            fontSize = 16.sp,
            modifier = modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = course,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))


        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "___________________", fontWeight = FontWeight.Bold)
                Text(text = "Director Académico")
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "___________________", fontWeight = FontWeight.Bold)
                Text(text = "Instructor Jefe")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CertificatingCourse2026Theme {
        CerificatingCourse("Alejandro VIllaseñor Olguin")
    }
}