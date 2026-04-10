package io.github.eduardomcb.glitchtext.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.eduardomcb.glitchtext.GlitchText

@Composable
@Preview
fun App() {
    MaterialTheme {
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0F0F0F))
                .verticalScroll(scrollState)
                .padding(vertical = 48.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(64.dp)
        ) {
            Text(
                text = "GlitchText Showcase",
                color = Color.Gray,
                fontSize = 20.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = 2.sp
            )

            ExampleCyberpunk()

            ExampleSubtleError()

            ExampleTerminal()

            ExampleExtremeCorruption()
        }
    }
}

@Composable
private fun ExampleCyberpunk() {
    var isGlitching by remember { mutableStateOf(true) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "1. Cyberpunk Controlável",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        GlitchText(
            text = "CYBERPUNK",
            isGlitching = isGlitching,
            style = MaterialTheme.typography.displayLarge.copy(
                fontWeight = FontWeight.Black,
                color = Color.White
            ),
            glitchAmplitude = 8.dp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { isGlitching = !isGlitching },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isGlitching) Color(0xFFE53935) else Color(0xFF00FFFF),
                contentColor = if (isGlitching) Color.White else Color.Black
            )
        ) {
            Text(
                text = if (isGlitching) "Desativar Falha" else "Ativar Falha",
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ExampleSubtleError() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "2. Alerta de Erro (Sutil)",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        GlitchText(
            text = "SYSTEM FAILURE",
            isGlitching = true,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF5555),
                letterSpacing = 4.sp
            ),
            color1 = Color.Red,
            color2 = Color.Yellow,
            glitchAmplitude = 3.dp
        )
    }
}

@Composable
private fun ExampleTerminal() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "3. Terminal Matrix",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        GlitchText(
            text = "> ROOT ACCESS DENIED_",
            isGlitching = true,
            style = MaterialTheme.typography.titleLarge.copy(
                fontFamily = FontFamily.Monospace,
                color = Color(0xFF00FF00)
            ),
            color1 = Color.White,
            color2 = Color(0xFF005500),
            glitchAmplitude = 5.dp
        )
    }
}

@Composable
private fun ExampleExtremeCorruption() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "4. Corrupção Extrema",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        GlitchText(
            text = "N0 S1GNAL",
            isGlitching = true,
            style = MaterialTheme.typography.displayMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = Color.DarkGray
            ),
            color1 = Color.Blue,
            color2 = Color.Red,
            glitchAmplitude = 20.dp
        )
    }
}