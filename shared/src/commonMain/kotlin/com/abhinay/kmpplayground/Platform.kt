package com.abhinay.kmpplayground

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
