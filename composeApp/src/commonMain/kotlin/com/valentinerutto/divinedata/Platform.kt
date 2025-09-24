package com.valentinerutto.divinedata

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform