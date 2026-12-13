package com.example.pw1.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun SubstationLevel2() {
    var busVoltageKv by remember { mutableIntStateOf(110) }
    var activeLoadMw by remember { mutableIntStateOf(24) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7F6))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Автоматизована підстанція 110/10 кВ",
            fontSize = 22.sp,
            color = Color(0xFF311B92)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Напруга: $busVoltageKv кВ", fontSize = 18.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "Навантаження: $activeLoadMw МВт", fontSize = 18.sp, color = Color.DarkGray)
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            busVoltageKv = Random.nextInt(106, 115)
            activeLoadMw = Random.nextInt(10, 50)
        }) {
            Text("Оновити телеметрію")
        }
    }
}