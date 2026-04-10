package io.github.eduardomcb.glitchtext.sample

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform