package io.github.eduardomcb.glitchtext

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.random.Random

/**
 * Displays text with a digital glitch effect and chromatic aberration using Compose Canvas rendering.
 *
 * @param text The text to be displayed.
 * @param modifier The modifier to be applied to the container.
 * @param style The typographic style of the text (size, weight, font family).
 * @param isGlitching Controls whether the glitch animation is currently active.
 * @param glitchAmplitude Defines the maximum strength/distance of the text tearing and color shifting.
 * @param color1 The primary chromatic aberration color (usually Cyan).
 * @param color2 The secondary chromatic aberration color (usually Magenta).
 */
@Composable
fun GlitchText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    isGlitching: Boolean = true,
    glitchAmplitude: Dp = 6.dp,
    color1: Color = Color(0xFF00FFFF),
    color2: Color = Color(0xFFFF00FF),
) {
    val density = LocalDensity.current
    val maxShiftPx = with(density) { glitchAmplitude.toPx() }

    var shiftX by remember { mutableFloatStateOf(0f) }
    var sliceTopRatio by remember { mutableFloatStateOf(0f) }
    var sliceHeightRatio by remember { mutableFloatStateOf(0f) }
    var sliceShiftX by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(isGlitching) {
        if (!isGlitching) {
            shiftX = 0f
            sliceShiftX = 0f
            return@LaunchedEffect
        }

        while (isActive) {
            delay(Random.nextLong(800, 3000))

            val burstDuration = Random.nextLong(100, 450)
            var elapsed = 0L

            while (elapsed < burstDuration) {
                shiftX = Random.nextFloat() * maxShiftPx * (if (Random.nextBoolean()) 1 else -1)

                sliceTopRatio = Random.nextFloat()
                sliceHeightRatio = Random.nextFloat() * 0.3f
                sliceShiftX = Random.nextFloat() * maxShiftPx * 2f * (if (Random.nextBoolean()) 1 else -1)

                val stepDelay = Random.nextLong(30, 80)
                delay(stepDelay)
                elapsed += stepDelay
            }

            shiftX = 0f
            sliceShiftX = 0f
            sliceTopRatio = 0f
            sliceHeightRatio = 0f
        }
    }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        if (shiftX != 0f) {
            Text(
                text = text,
                style = style.copy(color = color1),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .graphicsLayer { translationX = -shiftX }
                    .glitchTearing(sliceTopRatio, sliceHeightRatio, sliceShiftX)
            )

            Text(
                text = text,
                style = style.copy(color = color2),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .graphicsLayer { translationX = shiftX }
                    .glitchTearing(sliceTopRatio, sliceHeightRatio, sliceShiftX)
            )
        }

        Text(
            text = text,
            style = style,
            textAlign = TextAlign.Center,
            modifier = Modifier.glitchTearing(sliceTopRatio, sliceHeightRatio, sliceShiftX)
        )
    }
}

private fun Modifier.glitchTearing(
    sliceTopRatio: Float,
    sliceHeightRatio: Float,
    sliceShiftX: Float
) = this.drawWithContent {
    if (sliceShiftX == 0f || sliceHeightRatio == 0f) {
        drawContent()
        return@drawWithContent
    }

    val topY = size.height * sliceTopRatio
    val bottomY = topY + (size.height * sliceHeightRatio)

    clipRect(top = 0f, bottom = topY) {
        this@drawWithContent.drawContent()
    }

    clipRect(top = bottomY, bottom = size.height) {
        this@drawWithContent.drawContent()
    }

    clipRect(top = topY, bottom = bottomY) {
        translate(left = sliceShiftX) {
            this@drawWithContent.drawContent()
        }
    }
}