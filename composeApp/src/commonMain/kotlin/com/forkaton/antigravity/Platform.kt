package com.forkaton.antigravity

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform