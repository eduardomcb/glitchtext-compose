package io.github.eduardomcb.glitchtext.sample

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "glitchtext-compose",
    ) {
        App()
    }
}